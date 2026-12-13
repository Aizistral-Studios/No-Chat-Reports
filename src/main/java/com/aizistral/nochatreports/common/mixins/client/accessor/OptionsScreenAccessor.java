package com.aizistral.nochatreports.common.mixins.client.accessor;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.network.chat.Component;

@Mixin(OptionsScreen.class)
public interface OptionsScreenAccessor {
	@Accessor("TELEMETRY")
	public static Component getTelemetry() {
		throw new AssertionError("Untransformed @Accessor");
	}
}
