package com.lyphodium.freef5.mixin;

import com.lyphodium.freef5.FreeF5Controller;
import com.lyphodium.freef5.integration.ModMenuHeadRenderer;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
public class MouseHandlerMixin {
	@Redirect(
			method = "turnPlayer",
			at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;turn(DD)V")
	)
	private void freef5$redirectTurn(LocalPlayer player, double yawDelta, double pitchDelta) {
		if (!FreeF5Controller.turnCamera(yawDelta, pitchDelta)) {
			player.turn(yawDelta, pitchDelta);
		}
	}

	@Inject(method = "onPress", at = @At("HEAD"), cancellable = true)
	private void freef5$onPress(long window, int button, int action, int mods, CallbackInfo ci) {
		if (action == 1 && button == 0 && ModMenuHeadRenderer.handleAuthorClick()) {
			ci.cancel();
		}
	}
}
