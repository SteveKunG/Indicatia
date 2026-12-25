package com.stevekung.indicatia.mixin.renderer.special;

import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.stevekung.indicatia.EnchantedSkullRenderer;
import com.stevekung.indicatia.Indicatia;
import com.stevekung.indicatia.SkullSpecialRendererExtender;

import net.minecraft.client.model.object.skull.SkullModelBase;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.special.SkullSpecialRenderer;
import net.minecraft.resources.Identifier;

@Mixin(SkullSpecialRenderer.class)
class MixinSkullSpecialRenderer implements SkullSpecialRendererExtender
{
    @Unique
    private Identifier texture;

    @WrapOperation(method = "submit", at = @At(
            value = "INVOKE",
            target = "net/minecraft/client/renderer/blockentity/SkullBlockRenderer.submitSkull(FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/model/object/skull/SkullModelBase;Lnet/minecraft/client/renderer/rendertype/RenderType;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V"))
    private void indicatia$useCustomEnchantedSkullRenderer(float animationValue, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, SkullModelBase model, RenderType renderType, int outlineColor, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress, Operation<Void> operation, @Local(argsOnly = true) boolean hasFoil)
    {
        if (Indicatia.CONFIG.enableEnchantedRenderingOnSkulls && hasFoil && this.texture != null)
        {
            EnchantedSkullRenderer.submitSkull(animationValue, poseStack, submitNodeCollector, lightCoords, model, outlineColor, this.texture);
        }
        else
        {
            operation.call(animationValue, poseStack, submitNodeCollector, lightCoords, model, renderType, outlineColor, breakProgress);
        }
    }

    @Override
    public void indicatia$setTexture(Identifier texture)
    {
        this.texture = texture;
    }

    @Mixin(SkullSpecialRenderer.Unbaked.class)
    static class MixinSkullSpecialRenderer_Unbaked
    {
        @ModifyReturnValue(method = "bake", at = @At(value = "RETURN", ordinal = 1))
        private SkullSpecialRenderer indicatia$storeTexture(SkullSpecialRenderer renderer, @Local @Nullable Identifier textureOverride)
        {
            var thisRender = SkullSpecialRenderer.Unbaked.class.cast(this);
            ((SkullSpecialRendererExtender) renderer).indicatia$setTexture(textureOverride != null ? textureOverride : EnchantedSkullRenderer.getDefaultTexture(thisRender.kind()));
            return renderer;
        }
    }
}