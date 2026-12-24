package com.lyphodium.freef5.mixin;

import com.lyphodium.freef5.FreeF5Controller;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.world.phys.Vec2;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardInput.class)
public abstract class KeyboardInputMixin extends ClientInput {
	@Inject(method = "tick", at = @At("TAIL"))
	private void freef5$remapInput(CallbackInfo ci) {
		Vec2 updated = FreeF5Controller.applyMovementAndRotation((KeyboardInput) (Object) this);
		if (updated != null) {
			this.moveVector = updated;
		}
	}
}
