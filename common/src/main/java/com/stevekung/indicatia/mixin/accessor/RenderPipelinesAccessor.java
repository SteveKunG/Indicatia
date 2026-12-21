package com.stevekung.indicatia.mixin.accessor;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

import com.mojang.renderpearl.api.pipeline.RenderPipeline;

import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.oit.OitPipelineSet;

@Mixin(RenderPipelines.class)
public interface RenderPipelinesAccessor
{
    @Invoker
    static RenderPipeline callRegister(RenderPipeline pipeline)
    {
        throw new AssertionError("Implemented via mixin");
    }

    @Invoker("register")
    static OitPipelineSet indicatia$callRegisterOit(OitPipelineSet oitPipelineSet)
    {
        throw new AssertionError("Implemented via mixin");
    }

    @Accessor("OIT_ENTITY_SNIPPET")
    static RenderPipeline.Snippet indicatia$getOitEntitySnippet()
    {
        throw new AssertionError("Implemented via mixin");
    }

    @Accessor("ENTITY_SNIPPET")
    static RenderPipeline.Snippet indicatia$getEntitySnippet()
    {
        throw new AssertionError("Implemented via mixin");
    }
}