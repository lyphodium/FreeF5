package com.lyphodium.freef5;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class FreeF5Config {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static final String FILE_NAME = "freef5.json";

	public boolean enabled = true;
	public boolean skipFrontView = true;
	public boolean freeFrontView = false;
	public boolean aimOnInteract = true;
	public boolean supportVehicles = true;
	public boolean supportSwimming = false;
	public boolean supportElytra = false;

	public static Path path() {
		return FabricLoader.getInstance().getConfigDir().resolve(FILE_NAME);
	}

	public static FreeF5Config load() {
		Path file = path();
		if (!Files.exists(file)) {
			FreeF5Config fresh = new FreeF5Config();
			fresh.save();
			return fresh;
		}
		try (Reader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
			FreeF5Config loaded = GSON.fromJson(reader, FreeF5Config.class);
			return loaded != null ? loaded : new FreeF5Config();
		} catch (IOException | JsonParseException e) {
			FreeF5.LOGGER.warn("Failed to read {}, using defaults", file, e);
			return new FreeF5Config();
		}
	}

	public void save() {
		Path file = path();
		try {
			Files.createDirectories(file.getParent());
			try (Writer writer = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
				GSON.toJson(this, writer);
			}
		} catch (IOException e) {
			FreeF5.LOGGER.warn("Failed to save {}", file, e);
		}
	}
}
