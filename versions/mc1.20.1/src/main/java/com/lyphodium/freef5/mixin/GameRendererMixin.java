package com.lyphodium.freef5.mixin;

import com.lyphodium.freef5.FreeF5Controller;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public class GameRendererMixin {
	@Inject(method = "pick(F)V", at = @At("HEAD"))
	private void freef5$beforePick(float partialTick, CallbackInfo ci) {
		FreeF5Controller.beginPreviewPick(Minecraft.getInstance());
	}

	@Inject(method = "pick(F)V", at = @At("RETURN"))
	private void freef5$afterPick(float partialTick, CallbackInfo ci) {
		FreeF5Controller.endPreviewPick();
	}
}
