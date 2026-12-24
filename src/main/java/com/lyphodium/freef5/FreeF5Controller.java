package com.lyphodium.freef5;

import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ItemSteerable;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.happyghast.HappyGhast;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.phys.Vec2;

public final class FreeF5Controller {
	private static final float MOUSE_SCALE = 0.15F;
	private static final float DIRECTION_THRESHOLD = 0.38268343F; // cos(67.5 deg)
	private static final float BOAT_MAX_RELATIVE_YAW = 105.0F;
	private static final float BODY_TURN_SPEED = 0.45F;
	private static final int AIM_HOLD_TICKS = 15;
	private static final int MODE_EXIT_GRACE_TICKS = 6;

	private static boolean active;
	private static CameraType lastCameraType = CameraType.FIRST_PERSON;
	private static float cameraYaw;
	private static float cameraPitch;
	private static int aimHoldTicks;
	private static int waterExitGraceTicks;
	private static int elytraExitGraceTicks;
	private static boolean insideActionAim;

	// Zero-allocation scratch state for crosshair preview raycasting
	private static Entity previewEntity;
	private static float savedYRot;
	private static float savedYRotO;
	private static float savedXRot;
	private static float savedXRotO;

	private FreeF5Controller() {
	}

	public static float cameraYaw() {
		return cameraYaw;
	}

	public static float cameraPitch() {
		return cameraPitch;
	}

	public static CameraType cycleCameraType(CameraType current) {
		CameraType next = current.cycle();
		FreeF5Config cfg = FreeF5.config();
		if (cfg.enabled && cfg.skipFrontView && next == CameraType.THIRD_PERSON_FRONT) {
			next = next.cycle();
		}
		return next;
	}

	/**
	 * Immediately synchronizes free-camera state whenever {@link net.minecraft.client.Options#setCameraType}
	 * is called (including F5 presses), eliminating any single-frame camera snap or flash.
	 */
	public static void onPerspectiveChanged(CameraType nextType) {
		Minecraft mc = Minecraft.getInstance();
		if (mc == null || mc.player == null || mc.level == null) {
			resetState();
			lastCameraType = nextType != null ? nextType : CameraType.FIRST_PERSON;
			return;
		}
		syncPerspectiveState(mc, mc.player, nextType);
	}

	public static void onClientTick(Minecraft mc) {
		if (mc.player == null || mc.level == null) {
			resetState();
			waterExitGraceTicks = 0;
			elytraExitGraceTicks = 0;
			lastCameraType = mc.options != null ? mc.options.getCameraType() : CameraType.FIRST_PERSON;
			return;
		}

		updateModeGraceTimers(mc.player);

		while (FreeF5Keybinds.TOGGLE_FREE_CAMERA.consumeClick()) {
			FreeF5Config cfg = FreeF5.config();
			cfg.enabled = !cfg.enabled;
			cfg.save();
			if (!cfg.enabled) {
				resetState();
			}
			if (mc.gui != null && mc.gui.hud != null) {
				mc.gui.hud.setOverlayMessage(
						FreeF5Lang.text(cfg.enabled ? "message.freef5.enabled" : "message.freef5.disabled"),
						false
				);
			}
		}

		while (FreeF5Keybinds.ALIGN_CAMERA.consumeClick()) {
			if (shouldOverrideCamera(mc)) {
				alignCameraToPlayer(mc.player, mc.options.getCameraType());
			}
		}

		syncPerspectiveState(mc, mc.player, mc.options.getCameraType());
	}

	/**
	 * Authoritative frame-accurate guard checked directly by rendering and input hooks.
	 * Prevents stale flags from ever affecting first-person, water, elytra, or vanilla front view.
	 */
	public static boolean shouldOverrideCamera(Minecraft mc) {
		if (!active || mc == null || mc.player == null || mc.options == null) {
			return false;
		}
		return isEligible(mc, mc.player, mc.options.getCameraType(), FreeF5.config());
	}

	private static void syncPerspectiveState(Minecraft mc, LocalPlayer player, CameraType currentType) {
		FreeF5Config cfg = FreeF5.config();
		if (currentType == null) {
			resetState();
			lastCameraType = CameraType.FIRST_PERSON;
			return;
		}

		if (!isEligible(mc, player, currentType, cfg)) {
			if (active) {
				resetState();
			}
			lastCameraType = currentType;
			return;
		}

		if (!active || currentType != lastCameraType) {
			alignCameraToPlayer(player, currentType);
			active = true;
			aimHoldTicks = 0;
		}
		lastCameraType = currentType;
	}

	private static void updateModeGraceTimers(LocalPlayer player) {
		if (!player.isPassenger() && (player.isInWater() || player.isSwimming())) {
			waterExitGraceTicks = MODE_EXIT_GRACE_TICKS;
		} else if (waterExitGraceTicks > 0) {
			waterExitGraceTicks--;
		}
		if (player.isFallFlying()) {
			elytraExitGraceTicks = MODE_EXIT_GRACE_TICKS;
		} else if (elytraExitGraceTicks > 0) {
			elytraExitGraceTicks--;
		}
	}

	private static boolean isEligible(Minecraft mc, LocalPlayer player, CameraType type, FreeF5Config cfg) {
		if (!cfg.enabled || type.isFirstPerson()) {
			return false;
		}
		if (type.isMirrored() && (cfg.skipFrontView || !cfg.freeFrontView)) {
			return false;
		}
		if (!player.isAlive() || player.isSleeping() || player.isSpectator()) {
			return false;
		}
		if (mc.getCameraEntity() != player) {
			return false;
		}
		if (player.isPassenger() && !cfg.supportVehicles) {
			return false;
		}
		if (!cfg.supportSwimming && !player.isPassenger()
				&& (player.isInWater() || player.isSwimming() || waterExitGraceTicks > 0)) {
			return false;
		}
		if (!cfg.supportElytra && (player.isFallFlying() || elytraExitGraceTicks > 0)) {
			return false;
		}
		return true;
	}

	private static void alignCameraToPlayer(LocalPlayer player, CameraType type) {
		if (type.isMirrored()) {
			cameraYaw = player.getYRot() + 180.0F;
			cameraPitch = -player.getXRot();
		} else {
			cameraYaw = player.getYRot();
			cameraPitch = player.getXRot();
		}
		cameraPitch = Math.clamp(cameraPitch, -90.0F, 90.0F);
	}

	private static void resetState() {
		endPreviewPick();
		active = false;
		aimHoldTicks = 0;
		insideActionAim = false;
	}

	public static boolean turnCamera(double yawDelta, double pitchDelta) {
		Minecraft mc = Minecraft.getInstance();
		if (!shouldOverrideCamera(mc)) {
			return false;
		}
		if (!Double.isFinite(yawDelta) || !Double.isFinite(pitchDelta)) {
			return true;
		}
		cameraYaw += (float) yawDelta * MOUSE_SCALE;
		cameraPitch = Math.clamp(cameraPitch + (float) pitchDelta * MOUSE_SCALE, -90.0F, 90.0F);

		if (aimHoldTicks > 0 && mc.gui.screen() == null) {
			snapPlayerToCamera(mc.player);
		}
		return true;
	}

	public static void beginPreviewPick(Minecraft mc) {
		endPreviewPick();
		if (insideActionAim || !shouldOverrideCamera(mc) || !FreeF5.config().aimOnInteract || aimHoldTicks > 0) {
			return;
		}
		Entity entity = mc.getCameraEntity();
		if (entity == null || entity != mc.player) {
			return;
		}
		previewEntity = entity;
		savedYRot = entity.getYRot();
		savedYRotO = entity.yRotO;
		savedXRot = entity.getXRot();
		savedXRotO = entity.xRotO;

		float targetYaw = clampBoatRelativeYaw(entity, cameraYaw);
		float yawDiff = Mth.wrapDegrees(targetYaw - savedYRot);
		float previewYaw = savedYRot + yawDiff;
		float previewPitch = Math.clamp(cameraPitch, -90.0F, 90.0F);

		entity.setYRot(previewYaw);
		entity.yRotO = previewYaw;
		entity.setXRot(previewPitch);
		entity.xRotO = previewPitch;
	}

	public static void endPreviewPick() {
		Entity entity = previewEntity;
		if (entity == null) {
			return;
		}
		previewEntity = null;
		entity.setYRot(savedYRot);
		entity.yRotO = savedYRotO;
		entity.setXRot(savedXRot);
		entity.xRotO = savedXRotO;
	}

	public static void beginAimForAction(Minecraft mc, Runnable pickAction) {
		if (insideActionAim || !shouldOverrideCamera(mc) || !FreeF5.config().aimOnInteract) {
			return;
		}
		LocalPlayer player = mc.player;
		if (player == null || mc.gui.screen() != null) {
			return;
		}

		snapPlayerToCamera(player);
		aimHoldTicks = Math.max(aimHoldTicks, AIM_HOLD_TICKS);

		insideActionAim = true;
		try {
			pickAction.run();
		} finally {
			insideActionAim = false;
		}
	}

	public static Vec2 applyMovementAndRotation(KeyboardInput input) {
		Minecraft mc = Minecraft.getInstance();
		if (!shouldOverrideCamera(mc) || mc.gui.screen() != null) {
			return null;
		}
		LocalPlayer player = mc.player;
		FreeF5Config cfg = FreeF5.config();

		if (player.isUsingItem() && cfg.aimOnInteract) {
			aimHoldTicks = Math.max(aimHoldTicks, 2);
		}

		Entity vehicle = player.getControlledVehicle();
		boolean inBoat = vehicle instanceof AbstractBoat;
		boolean passivePassenger = player.isPassenger() && !(vehicle instanceof LivingEntity);

		if (aimHoldTicks > 0) {
			snapPlayerToCamera(player);
			aimHoldTicks--;
			return null;
		}

		if (inBoat || passivePassenger) {
			return null;
		}

		Input keys = input.keyPresses;
		float rawForward = (keys.forward() ? 1.0F : 0.0F) - (keys.backward() ? 1.0F : 0.0F);
		float rawLeft = (keys.left() ? 1.0F : 0.0F) - (keys.right() ? 1.0F : 0.0F);
		if (rawForward == 0.0F && rawLeft == 0.0F) {
			return null;
		}

		if (player.isFallFlying()) {
			float offsetDeg = (float) Math.toDegrees(Math.atan2(-rawLeft, rawForward));
			rotateYawToward(player, cameraYaw + offsetDeg * 0.45F, BODY_TURN_SPEED * 0.85F);
			if (rawForward > 0.0F) {
				rotatePitchToward(player, cameraPitch, BODY_TURN_SPEED * 0.75F);
			}
			return null;
		}

		// 8-directional camera-relative target yaw (+Z=0, -X=90, -Z=180, +X=-90)
		float offsetDeg = (float) Math.toDegrees(Math.atan2(-rawLeft, rawForward));
		float targetYaw = cameraYaw + offsetDeg;
		rotateYawToward(player, targetYaw, BODY_TURN_SPEED);

		if (player.isSwimming() && cfg.supportSwimming) {
			rotatePitchToward(player, rawForward > 0.0F ? cameraPitch : 0.0F, BODY_TURN_SPEED);
		} else if (vehicle instanceof HappyGhast) {
			rotatePitchToward(player, rawForward > 0.0F ? cameraPitch : 0.0F, BODY_TURN_SPEED * 0.8F);
		}

		if (vehicle instanceof ItemSteerable) {
			return null;
		}

		float relRad = (float) Math.toRadians(Mth.wrapDegrees(targetYaw - player.getYRot()));
		float localFwd = Mth.cos(relRad);
		float localLeft = -Mth.sin(relRad);

		boolean newFwd = localFwd > DIRECTION_THRESHOLD;
		boolean newBack = localFwd < -DIRECTION_THRESHOLD;
		boolean newLeft = localLeft > DIRECTION_THRESHOLD;
		boolean newRight = localLeft < -DIRECTION_THRESHOLD;

		input.keyPresses = new Input(
				newFwd,
				newBack,
				newLeft,
				newRight,
				keys.jump(),
				keys.shift(),
				keys.sprint()
		);
		float moveX = (newLeft ? 1.0F : 0.0F) - (newRight ? 1.0F : 0.0F);
		float moveY = (newFwd ? 1.0F : 0.0F) - (newBack ? 1.0F : 0.0F);
		return new Vec2(moveX, moveY).normalized();
	}

	private static float clampBoatRelativeYaw(Entity entity, float yaw) {
		Entity vehicle = entity.getVehicle();
		if (vehicle instanceof AbstractBoat boat) {
			float boatYaw = boat.getYRot();
			return boatYaw + Math.clamp(Mth.wrapDegrees(yaw - boatYaw), -BOAT_MAX_RELATIVE_YAW, BOAT_MAX_RELATIVE_YAW);
		}
		return yaw;
	}

	private static void snapPlayerToCamera(LocalPlayer player) {
		float targetYaw = clampBoatRelativeYaw(player, cameraYaw);
		float yawDiff = Mth.wrapDegrees(targetYaw - player.getYRot());
		player.setYRot(player.getYRot() + yawDiff);
		player.setXRot(Math.clamp(cameraPitch, -90.0F, 90.0F));
		player.setYHeadRot(player.getYRot());
	}

	private static void rotateYawToward(LocalPlayer player, float targetYaw, float speed) {
		float current = player.getYRot();
		float diff = Mth.wrapDegrees(targetYaw - current);
		if (Math.abs(diff) < 0.01F) {
			return;
		}
		player.setYRot(current + computeTurnStep(diff, speed));
	}

	private static void rotatePitchToward(LocalPlayer player, float targetPitch, float speed) {
		float current = player.getXRot();
		float diff = Math.clamp(targetPitch, -90.0F, 90.0F) - current;
		if (Math.abs(diff) < 0.01F) {
			return;
		}
		player.setXRot(Math.clamp(current + computeTurnStep(diff, speed), -90.0F, 90.0F));
	}

	private static float computeTurnStep(float diff, float speed) {
		float absDiff = Math.abs(diff);
		float expStep = absDiff * speed;
		float minStep = Math.min(absDiff, 18.0F * speed + 6.0F);
		float mag = Math.min(absDiff, Math.max(expStep, minStep));
		return Math.copySign(mag, diff);
	}
}
