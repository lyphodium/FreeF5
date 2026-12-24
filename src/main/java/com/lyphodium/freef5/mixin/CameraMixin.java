package com.lyphodium.freef5.mixin;

import com.lyphodium.freef5.FreeF5Controller;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Camera.class)
public abstract class CameraMixin {
	@Redirect(
			method = "alignWithEntity",
			at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;setRotation(FF)V")
	)
	private void freef5$overrideCameraRotation(Camera camera, float yaw, float pitch) {
		if (FreeF5Controller.shouldOverrideCamera(Minecraft.getInstance())) {
			((CameraAccessor) camera).freef5$invokeSetRotation(
					FreeF5Controller.cameraYaw(),
					FreeF5Controller.cameraPitch()
			);
			return;
		}
		((CameraAccessor) camera).freef5$invokeSetRotation(yaw, pitch);
	}
}
