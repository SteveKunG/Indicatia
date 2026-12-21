package com.stevekung.indicatia;

import org.jspecify.annotations.Nullable;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.stevekung.indicatia.mixin.accessor.RenderPipelinesAccessor;

import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.oit.OitStage;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.client.renderer.pipeline.variant.EntityRenderPipelineVariant;

public class ModRenderPipelines
{
    /**
     * Same as {@link RenderPipelines#entity} using {@link EntityRenderPipelineVariant#TRANSLUCENT} with glint applied in the same pass.
     * The entity shader outputs the lit texture together with the glint, so this must replace the base model instead of being blended on top of it.
     *
     * @param oitStage the stage to render when Improved Transparency is enabled, otherwise null
     */
    public static RenderPipeline skullGlint(@Nullable OitStage oitStage)
    {
        return RenderPipelines.dynamicPipeline(oitStage, "indicatia_skull_glint", ModRenderPipelines::createSkullGlint);
    }

    private static RenderPipeline createSkullGlint(@Nullable OitStage oitStage)
    {
        var builder = RenderPipeline.builder(RenderPipelines.GLOBALS_SNIPPET)
                .withBindGroupLayout(BindGroupLayouts.PROJECTION)
                .withBindGroupLayout(BindGroupLayouts.DYNAMIC_TRANSFORMS)
                .withBindGroupLayout(BindGroupLayouts.FOG)
                .withBindGroupLayout(BindGroupLayouts.LIGHTING)
                .withBindGroupLayout(BindGroupLayouts.SAMPLER0)
                .withVertexShader("core/entity")
                .withFragmentShader("core/entity")
                .withVertexBinding(0, DefaultVertexFormat.ENTITY)
                .withPrimitiveTopology(PrimitiveTopology.QUADS)
                .withShaderDefine("ALPHA_CUTOUT", 0.1F)
                .withShaderDefine("PER_FACE_LIGHTING")
                .withCull(false);

        return RenderPipelinesAccessor.indicatia$callFinishDynamicPipeline(builder, "skull_glint", true, oitStage,
                // Uses a custom fragment shader because the vanilla one makes translucent pixels opaque depending on the glint strength
                nonOit -> nonOit.withFragmentShader(Indicatia.id("core/skull_glint"))
                        .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
                        .withDepthStencilState(DepthStencilState.DEFAULT),
                null,
                null,
                // Glint is only added to the stages that output color, so the alpha-only OIT stages keep the alpha of the texture
                colorOutput -> colorOutput.withSnippet(RenderPipelines.GLINT_SNIPPET)
                        .withBindGroupLayout(BindGroupLayouts.SAMPLER1)
                        .withBindGroupLayout(BindGroupLayouts.SAMPLER2),
                null);
    }
}