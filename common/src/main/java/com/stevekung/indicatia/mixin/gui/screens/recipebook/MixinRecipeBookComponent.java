package com.stevekung.indicatia.mixin.gui.screens.recipebook;

import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.stevekung.indicatia.Indicatia;

import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.client.input.MouseButtonEvent;

@Mixin(RecipeBookComponent.class)
class MixinRecipeBookComponent
{
    @Shadow
    EditBox searchBox;

    @Shadow
    String lastSearch;

    @Inject(method = "initVisuals", at = @At(value = "INVOKE", target = "net/minecraft/client/gui/components/EditBox.setValue(Ljava/lang/String;)V", shift = At.Shift.AFTER))
    private void indicatia$initStaticLastSearch(CallbackInfo info)
    {
        if (Indicatia.CONFIG.saveLastSearchInRecipeBook)
        {
            this.searchBox.setValue(Indicatia.lastSearchStatic);
            this.lastSearch = Indicatia.lastSearchStatic;
        }
    }

    @Inject(method = "checkSearchStringUpdate", at = @At(value = "FIELD", target = "net/minecraft/client/gui/screens/recipebook/RecipeBookComponent.lastSearch:Ljava/lang/String;", opcode = Opcodes.PUTFIELD))
    private void indicatia$staticLastSearchUpdate(CallbackInfo info, @Local(name = "searchText") String searchText)
    {
        if (Indicatia.CONFIG.saveLastSearchInRecipeBook)
        {
            Indicatia.lastSearchStatic = searchText;
        }
    }

    @ModifyExpressionValue(method = "mouseClicked", at = @At(value = "INVOKE", target = "net/minecraft/client/gui/components/AbstractContainerWidget.mouseClicked(Lnet/minecraft/client/input/MouseButtonEvent;Z)Z"))
    private boolean indicatia$unfocusOnEmptyAreaClicked(boolean original, MouseButtonEvent mouseButtonEvent, boolean doubleClicked)
    {
        var recipeBook = RecipeBookComponent.class.cast(this);

        // Right-clicking the search box is not handled by vanilla either, so keep it focused after clearing the text
        if (Indicatia.CONFIG.saveLastSearchInRecipeBook && !original && this.searchBox.isFocused() && recipeBook.isMouseOver(mouseButtonEvent.x(), mouseButtonEvent.y()) && !this.searchBox.isMouseOver(mouseButtonEvent.x(), mouseButtonEvent.y()))
        {
            recipeBook.setFocused(false);
        }
        return original;
    }
}