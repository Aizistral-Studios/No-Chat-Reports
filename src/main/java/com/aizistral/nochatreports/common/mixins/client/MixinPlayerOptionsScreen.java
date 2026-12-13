package com.aizistral.nochatreports.common.mixins.client;

import java.time.Duration;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.aizistral.nochatreports.common.config.NCRConfig;
import com.aizistral.nochatreports.common.core.ServerSafetyState;

import net.minecraft.client.gui.components.SpriteIconButton;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.social.PlayerOptionsScreen;
import net.minecraft.network.chat.Component;

@Mixin(PlayerOptionsScreen.class)
public class MixinPlayerOptionsScreen {
	private static final Component NCR_BUTTON_TOOLTIP = Component.translatable("gui.nochatreports.no_reporting");

	@Shadow @Final private SpriteIconButton reportButton;

	/**
	 * @reason Disable (or hide if configured respectively) chat report button on client.
	 * @author Aizistral
	 */

	@Inject(method = "<init>", at = @At("RETURN"))
	private void onConstructed(CallbackInfo info) {
		if (NCRConfig.getClient().alwaysHideReportButton()) {
			this.reportButton.active = false;
			this.reportButton.setVisible(false);
		} else if (ServerSafetyState.getCurrent().isSecure()) {
			this.reportButton.setTooltip(Tooltip.create(NCR_BUTTON_TOOLTIP));
			this.reportButton.setTooltipDelay(Duration.ofMillis(500L));
			this.reportButton.active = false;
		}
	}

}
