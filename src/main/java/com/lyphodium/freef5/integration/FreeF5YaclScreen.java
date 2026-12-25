package com.lyphodium.freef5.integration;

import com.lyphodium.freef5.FreeF5;
import com.lyphodium.freef5.FreeF5Config;
import com.lyphodium.freef5.FreeF5Controller;
import com.lyphodium.freef5.FreeF5Lang;
import dev.isxander.yacl3.api.ConfigCategory;
import dev.isxander.yacl3.api.Option;
import dev.isxander.yacl3.api.OptionDescription;
import dev.isxander.yacl3.api.OptionEventListener;
import dev.isxander.yacl3.api.OptionGroup;
import dev.isxander.yacl3.api.YetAnotherConfigLib;
import dev.isxander.yacl3.api.controller.BooleanControllerBuilder;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.resources.Identifier;

/**
 * Clean, minimal YACL settings screen with animated vanilla preview demos for each option.
 * Loaded lazily only when YetAnotherConfigLib is present at runtime.
 */
public final class FreeF5YaclScreen {
	private FreeF5YaclScreen() {
	}

	private static OptionDescription desc(String tooltipKey, String previewName) {
		return OptionDescription.createBuilder()
				.text(FreeF5Lang.text(tooltipKey))
				.webpImage(Identifier.fromNamespaceAndPath(FreeF5.MOD_ID, "textures/gui/previews/" + previewName + ".webp"))
				.build();
	}

	public static Screen create(Screen parent) {
		FreeF5Config cfg = FreeF5.config();

		Option<Boolean> enabledOpt = Option.<Boolean>createBuilder()
				.name(FreeF5Lang.text("option.freef5.enabled"))
				.description(desc("option.freef5.enabled.tooltip", "enabled"))
				.binding(true, () -> cfg.enabled, val -> cfg.enabled = val)
				.controller(opt -> BooleanControllerBuilder.create(opt).coloured(true).onOffFormatter())
				.build();

		Option<Boolean> freeFrontOpt = Option.<Boolean>createBuilder()
				.name(FreeF5Lang.text("option.freef5.free_front_view"))
				.description(desc("option.freef5.free_front_view.tooltip", "free_front_view"))
				.binding(false, () -> cfg.freeFrontView, val -> cfg.freeFrontView = val)
				.available(!cfg.skipFrontView)
				.controller(opt -> BooleanControllerBuilder.create(opt).coloured(true).onOffFormatter())
				.build();

		Option<Boolean> skipFrontOpt = Option.<Boolean>createBuilder()
				.name(FreeF5Lang.text("option.freef5.skip_front_view"))
				.description(desc("option.freef5.skip_front_view.tooltip", "skip_front_view"))
				.binding(true, () -> cfg.skipFrontView, val -> cfg.skipFrontView = val)
				.addListener((opt, event) -> {
					if (event == OptionEventListener.Event.INITIAL || event == OptionEventListener.Event.STATE_CHANGE) {
						freeFrontOpt.setAvailable(!opt.pendingValue());
					}
				})
				.controller(opt -> BooleanControllerBuilder.create(opt).coloured(true).onOffFormatter())
				.build();

		Option<Boolean> aimOpt = Option.<Boolean>createBuilder()
				.name(FreeF5Lang.text("option.freef5.aim_on_interact"))
				.description(desc("option.freef5.aim_on_interact.tooltip", "aim_on_interact"))
				.binding(true, () -> cfg.aimOnInteract, val -> cfg.aimOnInteract = val)
				.controller(opt -> BooleanControllerBuilder.create(opt).coloured(true).onOffFormatter())
				.build();

		Option<Boolean> vehiclesOpt = Option.<Boolean>createBuilder()
				.name(FreeF5Lang.text("option.freef5.support_vehicles"))
				.description(desc("option.freef5.support_vehicles.tooltip", "support_vehicles"))
				.binding(true, () -> cfg.supportVehicles, val -> cfg.supportVehicles = val)
				.controller(opt -> BooleanControllerBuilder.create(opt).coloured(true).onOffFormatter())
				.build();

		Option<Boolean> swimmingOpt = Option.<Boolean>createBuilder()
				.name(FreeF5Lang.text("option.freef5.support_swimming"))
				.description(desc("option.freef5.support_swimming.tooltip", "support_swimming"))
				.binding(false, () -> cfg.supportSwimming, val -> cfg.supportSwimming = val)
				.controller(opt -> BooleanControllerBuilder.create(opt).coloured(true).onOffFormatter())
				.build();

		Option<Boolean> elytraOpt = Option.<Boolean>createBuilder()
				.name(FreeF5Lang.text("option.freef5.support_elytra"))
				.description(desc("option.freef5.support_elytra.tooltip", "support_elytra"))
				.binding(false, () -> cfg.supportElytra, val -> cfg.supportElytra = val)
				.controller(opt -> BooleanControllerBuilder.create(opt).coloured(true).onOffFormatter())
				.build();

		return YetAnotherConfigLib.createBuilder()
				.title(FreeF5Lang.text("screen.freef5.title"))
				.category(ConfigCategory.createBuilder()
						.name(FreeF5Lang.text("screen.freef5.category"))
						.group(OptionGroup.createBuilder()
								.name(FreeF5Lang.text("section.freef5.general"))
								.option(enabledOpt)
								.option(skipFrontOpt)
								.option(freeFrontOpt)
								.option(aimOpt)
								.build())
						.group(OptionGroup.createBuilder()
								.name(FreeF5Lang.text("section.freef5.modes"))
								.option(vehiclesOpt)
								.option(swimmingOpt)
								.option(elytraOpt)
								.build())
						.build())
				.save(() -> {
					cfg.save();
					Minecraft mc = Minecraft.getInstance();
					if (mc != null && mc.options != null) {
						FreeF5Controller.onPerspectiveChanged(mc.options.getCameraType());
					}
				})
				.build()
				.generateScreen(parent);
	}
}
