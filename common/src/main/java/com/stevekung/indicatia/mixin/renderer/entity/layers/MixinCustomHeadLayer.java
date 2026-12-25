package com.stevekung.indicatia.mixin.renderer.entity.layers;

import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.stevekung.indicatia.EnchantedSkullRenderer;

import net.minecraft.client.model.object.skull.SkullModelBase;
import net.minecraft.client.renderer.PlayerSkinRenderCache;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.CustomHeadLayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.level.block.SkullBlock;

@Mixin(CustomHeadLayer.class)
class MixinCustomHeadLayer
{
    @Shadow
    @Final
    PlayerSkinRenderCache playerSkinRenderCache;

    @WrapOperation(method = "submit", at = @At(
            value = "INVOKE",
            target = "net/minecraft/client/renderer/blockentity/SkullBlockRenderer.submitSkull(FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/model/object/skull/SkullModelBase;Lnet/minecraft/client/renderer/rendertype/RenderType;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V"))
    private void indicatia$useCustomEnchantedSkullRenderer(float animationValue, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, SkullModelBase model, RenderType renderType, int outlineColor, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress, Operation<Void> operation, @Local(argsOnly = true) LivingEntityRenderState livingEntityRenderState)
    {
        if (!livingEntityRenderState.indicatia$hasFoil())
        {
            operation.call(animationValue, poseStack, submitNodeCollector, lightCoords, model, renderType, outlineColor, breakProgress);
        }
        else if (livingEntityRenderState.wornHeadType == SkullBlock.Types.PLAYER && livingEntityRenderState.wornHeadProfile != null)
        {
            EnchantedSkullRenderer.submitPlayerHead(this.playerSkinRenderCache.getOrDefault(livingEntityRenderState.wornHeadProfile), animationValue, poseStack, submitNodeCollector, lightCoords, model, outlineColor);
        }
        else
        {
            EnchantedSkullRenderer.submitSkull(animationValue, poseStack, submitNodeCollector, lightCoords, model, outlineColor, EnchantedSkullRenderer.getDefaultTexture(livingEntityRenderState.wornHeadType));
        }
    }
}