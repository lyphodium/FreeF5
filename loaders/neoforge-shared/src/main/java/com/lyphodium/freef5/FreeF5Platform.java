package com.lyphodium.freef5;

import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLPaths;

import java.nio.file.Path;

public final class FreeF5Platform {
	private FreeF5Platform() {
	}

	public static Path configDir() {
		return FMLPaths.CONFIGDIR.get();
	}

	public static boolean isModLoaded(String modId) {
		return ModList.get().isLoaded(modId);
	}
}
