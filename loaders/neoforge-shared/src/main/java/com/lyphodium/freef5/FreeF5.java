package com.lyphodium.freef5;

import com.lyphodium.freef5.integration.FreeF5YaclScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(value = FreeF5.MOD_ID, dist = Dist.CLIENT)
public final class FreeF5 {
	public static final String MOD_ID = "freef5";
	public static final String MOD_NAME = "FreeF5";
	public static final String AUTHOR = "lyphodium";
	public static final String TEAM = "Ambar-Bochka Team";
	public static final String GITHUB_URL = "https://github.com/lyphodium";
	public static final String REPO_URL = "https://github.com/lyphodium/FreeF5";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_NAME);

	private static final String YACL_MOD_ID = "yet_another_config_lib_v3";
	private static FreeF5Config config = new FreeF5Config();

	public FreeF5(ModContainer container) {
		config = FreeF5Config.load();
		if (FreeF5Platform.isModLoaded(YACL_MOD_ID)) {
			container.registerExtensionPoint(
					IConfigScreenFactory.class,
					(minecraft, parent) -> FreeF5YaclScreen.create(parent)
			);
		}
		LOGGER.info("{} initialized by {} ({})", MOD_NAME, AUTHOR, TEAM);
	}

	public static FreeF5Config config() {
		return config;
	}
}
