package com.lyphodium.freef5;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

public final class FreeF5Keybinds {
	public static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
			Identifier.fromNamespaceAndPath(FreeF5.MOD_ID, "main")
	);

	public static final KeyMapping TOGGLE_FREE_CAMERA = new KeyMapping(
			"key.freef5.toggle",
			InputConstants.Type.KEYBOARD,
			InputConstants.UNKNOWN.getValue(),
			CATEGORY
	);

	public static final KeyMapping ALIGN_CAMERA = new KeyMapping(
			"key.freef5.align",
			InputConstants.Type.KEYBOARD,
			InputConstants.UNKNOWN.getValue(),
			CATEGORY
	);

	private FreeF5Keybinds() {
	}

	public static KeyMapping[] all() {
		return new KeyMapping[]{TOGGLE_FREE_CAMERA, ALIGN_CAMERA};
	}
}
