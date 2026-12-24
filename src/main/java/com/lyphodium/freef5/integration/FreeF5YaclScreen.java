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

/**
 * Clean, minimal YACL settings screen with only meaningful toggles.
 * Loaded lazily only when YetAnotherConfigLib is present at runtime.
 */
public final class FreeF5YaclScreen {
	private FreeF5YaclScreen() {
	}

	public static Screen create(Screen parent) {
		FreeF5Config cfg = FreeF5.config();

		Option<Boolean> enabledOpt = Option.<Boolean>createBuilder()
				.name(FreeF5Lang.text("option.freef5.enabled"))
				.description(OptionDescription.of(FreeF5Lang.text("option.freef5.enabled.tooltip")))
				.binding(true, () -> cfg.enabled, val -> cfg.enabled = val)
				.controller(opt -> BooleanControllerBuilder.create(opt).coloured(true).onOffFormatter())
				.build();

		Option<Boolean> freeFrontOpt = Option.<Boolean>createBuilder()
				.name(FreeF5Lang.text("option.freef5.free_front_view"))
				.description(OptionDescription.of(FreeF5Lang.text("option.freef5.free_front_view.tooltip")))
				.binding(false, () -> cfg.freeFrontView, val -> cfg.freeFrontView = val)
				.available(!cfg.skipFrontView)
				.controller(opt -> BooleanControllerBuilder.create(opt).coloured(true).onOffFormatter())
				.build();

		Option<Boolean> skipFrontOpt = Option.<Boolean>createBuilder()
				.name(FreeF5Lang.text("option.freef5.skip_front_view"))
				.description(OptionDescription.of(FreeF5Lang.text("option.freef5.skip_front_view.tooltip")))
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
				.description(OptionDescription.of(FreeF5Lang.text("option.freef5.aim_on_interact.tooltip")))
				.binding(true, () -> cfg.aimOnInteract, val -> cfg.aimOnInteract = val)
				.controller(opt -> BooleanControllerBuilder.create(opt).coloured(true).onOffFormatter())
				.build();

		Option<Boolean> vehiclesOpt = Option.<Boolean>createBuilder()
				.name(FreeF5Lang.text("option.freef5.support_vehicles"))
				.description(OptionDescription.of(FreeF5Lang.text("option.freef5.support_vehicles.tooltip")))
				.binding(true, () -> cfg.supportVehicles, val -> cfg.supportVehicles = val)
				.controller(opt -> BooleanControllerBuilder.create(opt).coloured(true).onOffFormatter())
				.build();

		Option<Boolean> swimmingOpt = Option.<Boolean>createBuilder()
				.name(FreeF5Lang.text("option.freef5.support_swimming"))
				.description(OptionDescription.of(FreeF5Lang.text("option.freef5.support_swimming.tooltip")))
				.binding(false, () -> cfg.supportSwimming, val -> cfg.supportSwimming = val)
				.controller(opt -> BooleanControllerBuilder.create(opt).coloured(true).onOffFormatter())
				.build();

		Option<Boolean> elytraOpt = Option.<Boolean>createBuilder()
				.name(FreeF5Lang.text("option.freef5.support_elytra"))
				.description(OptionDescription.of(FreeF5Lang.text("option.freef5.support_elytra.tooltip")))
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
