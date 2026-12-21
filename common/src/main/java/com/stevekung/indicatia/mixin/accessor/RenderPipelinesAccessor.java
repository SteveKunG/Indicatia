package com.stevekung.indicatia.mixin.accessor;

import java.util.function.Consumer;

import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import com.mojang.blaze3d.pipeline.RenderPipeline;

import net.minecraft.client.renderer.oit.OitStage;
import net.minecraft.client.renderer.pipeline.RenderPipelines;

@Mixin(RenderPipelines.class)
public interface RenderPipelinesAccessor
{
    @Invoker("finishDynamicPipeline")
    static RenderPipeline indicatia$callFinishDynamicPipeline(RenderPipeline.Builder builder, String baseName, boolean supportsOit, @Nullable OitStage oitStage, @Nullable Consumer<RenderPipeline.Builder> nonOitSetup, @Nullable Consumer<RenderPipeline.Builder> oitSetup, @Nullable Consumer<RenderPipeline.Builder> oitAccumulateSetup, @Nullable Consumer<RenderPipeline.Builder> colorOutputSetup, @Nullable String locationPostfix)
    {
        throw new AssertionError("Implemented via mixin");
    }
}