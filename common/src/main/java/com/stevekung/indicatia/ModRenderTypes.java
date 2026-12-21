package com.stevekung.indicatia;

import java.util.function.Function;

import com.stevekung.indicatia.mixin.accessor.RenderTypeAccessor;

import net.minecraft.client.renderer.feature.ItemFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.TextureTransform;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;

public class ModRenderTypes
{
    private static final Function<Identifier, RenderType> SKULL_GLINT = Util.memoize(texture ->
    {
        var state = RenderSetup.builder(ModRenderPipelines.SKULL_GLINT)
                          .setOitPipelines(ModRenderPipelines.OIT_SKULL_GLINT)
                          .withTexture("Sampler0", texture)
                          .withTexture("GlintSampler", ItemFeatureRenderer.ENCHANTED_GLINT_ITEM)
                          .setTextureTransform(TextureTransform.ENTITY_GLINT_TEXTURING)
                          .useLightmap()
                          .useOverlay()
                          .affectsCrumbling()
                          .sortOnUpload()
                          .setOutline(RenderSetup.OutlineProperty.AFFECTS_OUTLINE)
                          .createRenderSetup();
        return RenderTypeAccessor.callCreate("skull_glint", state);
    });

    public static RenderType skullGlint(Identifier texture)
    {
        return SKULL_GLINT.apply(texture);
    }
}