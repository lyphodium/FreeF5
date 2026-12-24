package com.lyphodium.freef5.mixin;

import com.lyphodium.freef5.FreeF5Controller;
import net.minecraft.client.player.KeyboardInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardInput.class)
public abstract class KeyboardInputMixin {
	@Inject(method = "tick(ZF)V", at = @At("TAIL"))
	private void freef5$remapInput(boolean isMovingSlowly, float sneakFactor, CallbackInfo ci) {
		FreeF5Controller.applyMovementAndRotation((KeyboardInput) (Object) this, isMovingSlowly, sneakFactor);
	}
}
