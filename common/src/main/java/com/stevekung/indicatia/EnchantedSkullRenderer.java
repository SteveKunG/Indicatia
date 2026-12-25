package com.stevekung.indicatia;

import org.jspecify.annotations.Nullable;

import com.mojang.blaze3d.vertex.PoseStack;
import com.stevekung.indicatia.mixin.accessor.SkullBlockRendererAccessor;

import net.minecraft.client.model.object.skull.SkullModelBase;
import net.minecraft.client.renderer.PlayerSkinRenderCache;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.SkullBlock;

public class EnchantedSkullRenderer
{
    public static void submitPlayerHead(PlayerSkinRenderCache.@Nullable RenderInfo argument, float animationValue, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, SkullModelBase model, int outlineColor)
    {
        var texture = argument != null ? argument.playerSkin().body().texturePath() : DefaultPlayerSkin.getDefaultTexture();
        submitSkull(animationValue, poseStack, submitNodeCollector, lightCoords, model, outlineColor, texture);
    }

    public static void submitSkull(float animationValue, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, SkullModelBase model, int outlineColor, Identifier texture)
    {
        var modelState = new SkullModelBase.State();
        modelState.animationPos = animationValue;
        submitNodeCollector.submitModel(model, modelState, poseStack, ModRenderTypes.skullGlint(texture), lightCoords, OverlayTexture.NO_OVERLAY, outlineColor);
    }

    public static Identifier getDefaultTexture(SkullBlock.Type type)
    {
        return SkullBlockRendererAccessor.indicatia$getSkinByType().get(type);
    }
}