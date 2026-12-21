package com.stevekung.indicatia.mixin.gui.screens.recipebook;

import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.platform.InputConstants;
import com.stevekung.indicatia.Indicatia;
import com.stevekung.indicatia.utils.PlatformKeyInput;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;

@Mixin(RecipeBookComponent.class)
abstract class MixinRecipeBookComponent
{
    @Shadow
    EditBox searchBox;

    @Shadow
    String lastSearch;

    @SuppressWarnings("SameParameterValue")
    @Shadow
    abstract void updateCollections(boolean resetPageNumber, boolean filtering);

    @Shadow
    abstract boolean isFiltering();

    @Unique
    private static String lastSearchStatic = "";

    @Inject(method = "initVisuals", at = @At(value = "INVOKE", target = "net/minecraft/client/gui/components/EditBox.setValue(Ljava/lang/String;)V", shift = At.Shift.AFTER))
    private void indicatia$initStaticLastSearch(CallbackInfo info)
    {
        if (Indicatia.CONFIG.saveLastSearchInRecipeBook)
        {
            this.searchBox.setValue(lastSearchStatic);
            this.lastSearch = lastSearchStatic;
        }
    }

    @Inject(method = "checkSearchStringUpdate", at = @At(value = "FIELD", target = "net/minecraft/client/gui/screens/recipebook/RecipeBookComponent.lastSearch:Ljava/lang/String;", opcode = Opcodes.PUTFIELD))
    private void indicatia$staticLastSearchUpdate(CallbackInfo info, @Local String string)
    {
        if (Indicatia.CONFIG.saveLastSearchInRecipeBook)
        {
            lastSearchStatic = string;
        }
    }

    @ModifyExpressionValue(method = "mouseClicked", at = @At(value = "INVOKE", target = "net/minecraft/client/gui/components/EditBox.mouseClicked(Lnet/minecraft/client/input/MouseButtonEvent;Z)Z", ordinal = 0))
    private boolean indicatia$rightClickClearText(boolean original, MouseButtonEvent mouseButtonEvent, boolean doubleClicked)
    {
        var inBox = mouseButtonEvent.x() >= this.searchBox.getX() && mouseButtonEvent.x() < this.searchBox.getX() + this.searchBox.getWidth() && mouseButtonEvent.y() >= this.searchBox.getY() && mouseButtonEvent.y() < this.searchBox.getY() + this.searchBox.getHeight();

        if (Indicatia.CONFIG.saveLastSearchInRecipeBook && !this.searchBox.getValue().isEmpty() && inBox && mouseButtonEvent.button() == InputConstants.MOUSE_BUTTON_RIGHT)
        {
            this.searchBox.setValue("");
            this.lastSearch = "";
            lastSearchStatic = "";
            this.updateCollections(false, this.isFiltering());
        }
        return original;
    }

    @Inject(method = "mouseClicked", at = @At(value = "INVOKE", target = "net/minecraft/client/gui/screens/recipebook/RecipeBookComponent.tryPlaceRecipe(Lnet/minecraft/client/gui/screens/recipebook/RecipeCollection;Lnet/minecraft/world/item/crafting/display/RecipeDisplayId;Z)Z"))
    private void indicatia$unfocusOnRecipeSelected(MouseButtonEvent mouseButtonEvent, boolean doubleClicked, CallbackInfoReturnable<Boolean> info)
    {
        if (Indicatia.CONFIG.saveLastSearchInRecipeBook)
        {
            this.searchBox.setFocused(false);
        }
    }

    @SuppressWarnings("ConstantValue")
    @ModifyExpressionValue(method = "keyPressed", at = @At(value = "INVOKE", target = "net/minecraft/client/KeyMapping.matches(Lnet/minecraft/client/input/KeyEvent;)Z"))
    private boolean indicatia$addAltChatKey(boolean original, KeyEvent keyEvent)
    {
        return original || PlatformKeyInput.isAltChatMatches(keyEvent);
    }
}