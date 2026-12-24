package com.lyphodium.freef5.mixin;

import com.lyphodium.freef5.FreeF5Controller;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public abstract class MinecraftMixin {
	@Shadow
	@Final
	public GameRenderer gameRenderer;

	@Inject(method = "tick", at = @At("HEAD"))
	private void freef5$onTick(CallbackInfo ci) {
		FreeF5Controller.onClientTick((Minecraft) (Object) this);
	}

	@Redirect(
			method = "handleKeybinds",
			at = @At(value = "INVOKE", target = "Lnet/minecraft/client/CameraType;cycle()Lnet/minecraft/client/CameraType;")
	)
	private CameraType freef5$cycleCameraType(CameraType current) {
		return FreeF5Controller.cycleCameraType(current);
	}

	@Inject(method = "startAttack", at = @At("HEAD"))
	private void freef5$beforeStartAttack(CallbackInfoReturnable<Boolean> cir) {
		FreeF5Controller.beginAimForAction((Minecraft) (Object) this, () -> this.gameRenderer.pick(1.0F));
	}

	@Inject(method = "startUseItem", at = @At("HEAD"))
	private void freef5$beforeStartUseItem(CallbackInfo ci) {
		FreeF5Controller.beginAimForAction((Minecraft) (Object) this, () -> this.gameRenderer.pick(1.0F));
	}

	@Inject(method = "pickBlock", at = @At("HEAD"))
	private void freef5$beforePickBlock(CallbackInfo ci) {
		FreeF5Controller.beginAimForAction((Minecraft) (Object) this, () -> this.gameRenderer.pick(1.0F));
	}

	@Inject(method = "continueAttack", at = @At("HEAD"))
	private void freef5$beforeContinueAttack(boolean leftClick, CallbackInfo ci) {
		if (leftClick) {
			FreeF5Controller.beginAimForAction((Minecraft) (Object) this, () -> this.gameRenderer.pick(1.0F));
		}
	}
}
