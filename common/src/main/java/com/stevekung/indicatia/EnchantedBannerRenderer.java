package com.stevekung.indicatia;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.model.object.banner.BannerFlagModel;
import net.minecraft.client.model.object.banner.BannerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.util.Unit;
import net.minecraft.world.level.block.entity.BannerPatternLayers;

public class EnchantedBannerRenderer
{
    public static void submitBannerGlint(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, int overlayCoords, BannerModel bannerModel, BannerFlagModel flagModel, float phase, BannerPatternLayers patterns, int outlineColor)
    {
        submitNodeCollector.order(1).submitModel(bannerModel, Unit.INSTANCE, poseStack, RenderTypes.patternedShieldGlint(), lightCoords, overlayCoords, -1, null, outlineColor);
        submitNodeCollector.order(patterns.layers().size() + 2).submitModel(flagModel, phase, poseStack, RenderTypes.patternedShieldGlint(), lightCoords, overlayCoords, -1, null, outlineColor);
    }
}