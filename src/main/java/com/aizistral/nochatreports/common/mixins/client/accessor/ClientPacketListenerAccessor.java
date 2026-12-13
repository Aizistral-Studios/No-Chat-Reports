package com.aizistral.nochatreports.common.mixins.client.accessor;

import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.chat.LocalChatSession;
import net.minecraft.world.entity.player.ProfileKeyPair;

@Mixin(ClientPacketListener.class)
public interface ClientPacketListenerAccessor {
	@Accessor("chatSession")
	@Nullable
	public LocalChatSession nochatreports$getChatSession();

	@Invoker("setKeyPair")
	public void nochatreports$setKeyPair(ProfileKeyPair keyPair);
}
