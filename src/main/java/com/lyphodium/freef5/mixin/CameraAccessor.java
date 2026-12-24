package com.lyphodium.freef5.mixin;

import net.minecraft.client.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Camera.class)
public interface CameraAccessor {
	@Invoker("setRotation")
	void freef5$invokeSetRotation(float yaw, float pitch);
}
