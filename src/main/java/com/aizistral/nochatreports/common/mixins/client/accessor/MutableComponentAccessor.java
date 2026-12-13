package com.aizistral.nochatreports.common.mixins.client.accessor;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

import net.minecraft.network.chat.ComponentContents;
import net.minecraft.network.chat.MutableComponent;


@Mixin(MutableComponent.class)
public interface MutableComponentAccessor {
    @Accessor("contents")
    @Mutable
    void nochatreports$setContents(ComponentContents contents);
}
