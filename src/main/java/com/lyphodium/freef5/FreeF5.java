package com.lyphodium.freef5;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class FreeF5 implements ClientModInitializer {
	public static final String MOD_ID = "freef5";
	public static final String MOD_NAME = "FreeF5";
	public static final String AUTHOR = "lyphodium";
	public static final String TEAM = "Ambar-Bochka Team";
	public static final String GITHUB_URL = "https://github.com/lyphodium";
	public static final String REPO_URL = "https://github.com/lyphodium/FreeF5";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_NAME);

	private static FreeF5Config config = new FreeF5Config();

	@Override
	public void onInitializeClient() {
		config = FreeF5Config.load();
		LOGGER.info("{} initialized by {} ({})", MOD_NAME, AUTHOR, TEAM);
	}

	public static FreeF5Config config() {
		return config;
	}
}
