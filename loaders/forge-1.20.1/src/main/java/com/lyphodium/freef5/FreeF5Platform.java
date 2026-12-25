package com.lyphodium.freef5;

import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.loading.FMLPaths;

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
