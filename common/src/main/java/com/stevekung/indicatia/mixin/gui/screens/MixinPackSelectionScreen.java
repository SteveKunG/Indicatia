package com.stevekung.indicatia.mixin.gui.screens;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.stevekung.indicatia.Indicatia;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.packs.PackSelectionScreen;

@Mixin(PackSelectionScreen.class)
class MixinPackSelectionScreen extends Screen
{
    @Unique
    private ImageButton indicatia$reloadButton;

    MixinPackSelectionScreen()
    {
        super(null);
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void indicatia$addReloadButton(CallbackInfo info)
    {
        this.indicatia$reloadButton = Indicatia.canAddReloadButton(this) ? this.addRenderableWidget(Indicatia.getReloadResourcesButton(this, this.minecraft)) : null;
    }

    // This screen keeps its widgets on resize instead of rebuilding them, so the existing button has to be moved
    @Inject(method = "repositionElements", at = @At("TAIL"))
    private void indicatia$repositionReloadButton(CallbackInfo info)
    {
        if (this.indicatia$reloadButton != null)
        {
            Indicatia.repositionReloadResourcesButton(this.indicatia$reloadButton, this);
        }
    }
}