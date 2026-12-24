package com.lyphodium.freef5.mixin;

import com.lyphodium.freef5.FreeF5Controller;
import com.lyphodium.freef5.FreeF5Keybinds;
import net.minecraft.client.CameraType;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Options;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Arrays;

@Mixin(Options.class)
public class OptionsMixin {
	@Mutable
	@Shadow
	@Final
	public KeyMapping[] keyMappings;

	@Inject(
			method = "<init>",
			at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Options;load()V")
	)
	private void freef5$registerKeybinds(CallbackInfo ci) {
		KeyMapping[] extra = FreeF5Keybinds.all();
		KeyMapping[] combined = Arrays.copyOf(this.keyMappings, this.keyMappings.length + extra.length);
		System.arraycopy(extra, 0, combined, this.keyMappings.length, extra.length);
		this.keyMappings = combined;
	}

	@Inject(method = "setCameraType", at = @At("TAIL"))
	private void freef5$onSetCameraType(CameraType cameraType, CallbackInfo ci) {
		FreeF5Controller.onPerspectiveChanged(cameraType);
	}
}
