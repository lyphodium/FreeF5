package com.lyphodium.freef5.integration;

import com.lyphodium.freef5.FreeF5;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class ModMenuHeadRenderer {
	private static final String HEAD_RESOURCE = "/assets/freef5/textures/gui/lyphodium_head.png";
	public static final Identifier HEAD_TEXTURE = Identifier.fromNamespaceAndPath(FreeF5.MOD_ID, "lyphodium_head");

	private static final int HEAD_SIZE = 10;
	private static final int RIGHT_PANE_OFFSET_X = 36;
	private static final int AUTHOR_ROW_Y = 70;

	private static boolean reflectionInit;
	private static boolean reflectionAvailable;
	private static Field rightPaneXField;
	private static Method getSelectedEntryMethod;
	private static Method getModMethod;
	private static Method getIdMethod;

	private static boolean headAttempted;
	private static boolean headReady;

	private ModMenuHeadRenderer() {
	}

	public static void renderAuthorHead(Object modsScreen, GuiGraphicsExtractor graphics, int mouseX, int mouseY) {
		if (!ensureReflection(modsScreen.getClass())) {
			return;
		}
		try {
			Object entry = getSelectedEntryMethod.invoke(modsScreen);
			if (entry == null) {
				return;
			}
			Object mod = getModMethod.invoke(entry);
			if (mod == null) {
				return;
			}
			String modId = (String) getIdMethod.invoke(mod);
			if (!FreeF5.MOD_ID.equals(modId)) {
				return;
			}
			if (!ensureHeadTexture()) {
				return;
			}

			int rightPaneX = rightPaneXField.getInt(modsScreen);
			Font font = Minecraft.getInstance().font;
			String authorLine = I18n.get("modmenu.authorPrefix", FreeF5.AUTHOR);
			int headX = rightPaneX + RIGHT_PANE_OFFSET_X + font.width(authorLine) + 4;
			int headY = AUTHOR_ROW_Y - 1;

			graphics.blit(
					RenderPipelines.GUI_TEXTURED,
					HEAD_TEXTURE,
					headX,
					headY,
					0.0F,
					0.0F,
					HEAD_SIZE,
					HEAD_SIZE,
					HEAD_SIZE,
					HEAD_SIZE,
					-1
			);

			if (mouseX >= headX && mouseX < headX + HEAD_SIZE && mouseY >= headY && mouseY < headY + HEAD_SIZE) {
				graphics.setTooltipForNextFrame(
						Component.literal(FreeF5.AUTHOR + " • " + FreeF5.TEAM),
						mouseX,
						mouseY
				);
			}
		} catch (Throwable t) {
			FreeF5.LOGGER.warn("Disabling Mod Menu author avatar after error", t);
			reflectionAvailable = false;
		}
	}

	public static boolean ensureHeadTexture() {
		if (!headAttempted) {
			headAttempted = true;
			try (InputStream stream = ModMenuHeadRenderer.class.getResourceAsStream(HEAD_RESOURCE)) {
				if (stream == null) {
					FreeF5.LOGGER.warn("Missing author avatar resource {}", HEAD_RESOURCE);
					return false;
				}
				NativeImage image = NativeImage.read(stream);
				DynamicTexture texture = new DynamicTexture(HEAD_TEXTURE::toString, image);
				Minecraft.getInstance().getTextureManager().register(HEAD_TEXTURE, texture);
				headReady = true;
			} catch (IOException | RuntimeException e) {
				FreeF5.LOGGER.warn("Failed to register author avatar texture", e);
				headReady = false;
			}
		}
		return headReady;
	}

	private static boolean ensureReflection(Class<?> screenClass) {
		if (reflectionInit) {
			return reflectionAvailable;
		}
		reflectionInit = true;
		try {
			rightPaneXField = screenClass.getDeclaredField("rightPaneX");
			rightPaneXField.setAccessible(true);
			getSelectedEntryMethod = screenClass.getMethod("getSelectedEntry");
			Class<?> entryClass = Class.forName("com.terraformersmc.modmenu.gui.widget.entries.ModListEntry");
			getModMethod = entryClass.getMethod("getMod");
			Class<?> modClass = Class.forName("com.terraformersmc.modmenu.util.mod.Mod");
			getIdMethod = modClass.getMethod("getId");
			reflectionAvailable = true;
		} catch (Throwable t) {
			FreeF5.LOGGER.warn("Mod Menu layout changed; author avatar disabled", t);
			reflectionAvailable = false;
		}
		return reflectionAvailable;
	}
}
