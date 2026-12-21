package com.stevekung.indicatia;

import com.mojang.renderpearl.api.pipeline.*;
import com.stevekung.indicatia.mixin.accessor.RenderPipelinesAccessor;

import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.oit.OitPipelineSet;

public class ModRenderPipelines
{
    /**
     * Same as {@link RenderPipelines#ENTITY_TRANSLUCENT} with glint applied in the same pass.
     * The entity shader outputs the lit texture together with the glint, so this must replace the base model instead of being blended on top of it.
     * Uses a custom fragment shader because the vanilla one makes translucent pixels opaque depending on the glint strength.
     */
    public static final RenderPipeline SKULL_GLINT = RenderPipelinesAccessor.callRegister(
            RenderPipeline.builder(RenderPipelinesAccessor.indicatia$getEntitySnippet(), RenderPipelines.GLINT_SNIPPET)
                    .withLocation("pipeline/skull_glint")
                    .withFragmentShader(Indicatia.id("core/skull_glint"))
                    .withShaderDefine("ALPHA_CUTOUT", 0.1F)
                    .withShaderDefine("PER_FACE_LIGHTING")
                    .withBindGroupLayout(BindGroupLayouts.SAMPLER1)
                    .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
                    .withCull(false)
                    .build());

    /**
     * Same as {@link RenderPipelines#OIT_ENTITY} with glint, used when Improved Transparency is enabled.
     */
    public static final OitPipelineSet OIT_SKULL_GLINT = RenderPipelinesAccessor.indicatia$callRegisterOit(
            OitPipelineSet.builder("skull_glint", RenderPipeline.builder(RenderPipelinesAccessor.indicatia$getOitEntitySnippet()).withCull(false))
                    .withAccumulateModifier(accumulate -> accumulate.withSnippet(RenderPipelines.GLINT_SNIPPET)
                            .withShaderDefine("PER_FACE_LIGHTING")
                            .withBindGroupLayout(BindGroupLayouts.GLOBALS)
                            .withBindGroupLayout(BindGroupLayouts.SAMPLER1)
                            .withBindGroupLayout(BindGroupLayouts.SAMPLER2))
                    .build());
}