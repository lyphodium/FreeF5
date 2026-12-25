package com.lyphodium.freef5;

import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Path;

public final class FreeF5Platform {
	private FreeF5Platform() {
	}

	public static Path configDir() {
		return FabricLoader.getInstance().getConfigDir();
	}

	public static boolean isModLoaded(String modId) {
		return FabricLoader.getInstance().isModLoaded(modId);
	}
}
