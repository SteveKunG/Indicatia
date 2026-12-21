package com.stevekung.indicatia.neoforge.mixin.gui;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.stevekung.indicatia.Indicatia;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;

@Mixin(Hud.class)
class MixinHud
{
    @Shadow
    @Final
    Minecraft minecraft;

    @Inject(method = "extractHotbar", remap = false, at = @At("TAIL"))
    private void indicatia$renderPhantomIndicator(GuiGraphicsExtractor graphics, CallbackInfo info)
    {
        Indicatia.renderPhantomIndicator(graphics, this.minecraft);
    }
}