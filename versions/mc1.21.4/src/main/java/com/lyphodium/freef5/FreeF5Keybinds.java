package com.lyphodium.freef5;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;

public final class FreeF5Keybinds {
	public static final KeyMapping TOGGLE_FREE_CAMERA = new KeyMapping(
			"key.freef5.toggle",
			InputConstants.Type.KEYSYM,
			InputConstants.UNKNOWN.getValue(),
			"key.category.freef5.main"
	);

	public static final KeyMapping ALIGN_CAMERA = new KeyMapping(
			"key.freef5.align",
			InputConstants.Type.KEYSYM,
			InputConstants.UNKNOWN.getValue(),
			"key.category.freef5.main"
	);

	private FreeF5Keybinds() {
	}

	public static KeyMapping[] all() {
		return new KeyMapping[]{TOGGLE_FREE_CAMERA, ALIGN_CAMERA};
	}
}
