package com.stevekung.indicatia;

import org.jspecify.annotations.Nullable;

import com.mojang.blaze3d.vertex.PoseStack;
import com.stevekung.indicatia.mixin.accessor.SkullBlockRendererAccessor;

import net.minecraft.client.model.object.skull.SkullModelBase;
import net.minecraft.client.renderer.PlayerSkinRenderCache;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.SkullBlock;

public class EnchantedSkullRenderer
{
    public static void submitPlayerHead(PlayerSkinRenderCache.@Nullable RenderInfo argument, float animationValue, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, SkullModelBase model, RenderType renderType, int outlineColor, boolean hasFoil)
    {
        var texture = argument != null ? argument.playerSkin().body().texturePath() : DefaultPlayerSkin.getDefaultTexture();
        submit(animationValue, poseStack, submitNodeCollector, lightCoords, model, renderType, outlineColor, hasFoil, texture);
    }

    public static void submitSkull(float animationValue, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, SkullModelBase model, RenderType renderType, int outlineColor, boolean hasFoil, SkullBlock.Type type)
    {
        submit(animationValue, poseStack, submitNodeCollector, lightCoords, model, renderType, outlineColor, hasFoil, SkullBlockRendererAccessor.indicatia$getSkinByType().get(type));
    }

    private static void submit(float animationValue, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, SkullModelBase model, RenderType renderType, int outlineColor, boolean hasFoil, Identifier texture)
    {
        var modelState = new SkullModelBase.State();
        modelState.animationPos = animationValue;
        // The glint render type already includes the lit texture, so it replaces the base model instead of being rendered on top of it
        submitNodeCollector.submitModel(model, modelState, poseStack, hasFoil ? ModRenderTypes.skullGlint(texture) : renderType, lightCoords, OverlayTexture.NO_OVERLAY, outlineColor);
    }
}