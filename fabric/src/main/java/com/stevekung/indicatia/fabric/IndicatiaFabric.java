package com.stevekung.indicatia.fabric;

import com.mojang.blaze3d.platform.InputConstants;
import com.stevekung.indicatia.Indicatia;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.InBedChatScreen;

public class IndicatiaFabric implements ClientModInitializer
{
    static
    {
        Indicatia.KEY_ALT_OPEN_CHAT = new KeyMapping("key.alt_open_chat", InputConstants.Type.KEYBOARD, InputConstants.KEY_NUMPADENTER, KeyMapping.Category.MULTIPLAYER);
    }

    @Override
    public void onInitializeClient()
    {
        KeyMappingHelper.registerKeyMapping(Indicatia.KEY_ALT_OPEN_CHAT);
        ScreenEvents.BEFORE_INIT.register((minecraft, screen, _, _) ->
        {
            if (Indicatia.CONFIG.phantomIndicator && screen instanceof InBedChatScreen)
            {
                ScreenEvents.remove(screen).register(_ -> Indicatia.requestStats(minecraft));
            }
        });
        ClientTickEvents.START_CLIENT_TICK.register(Indicatia::tickPhantomIndicator);
    }
}