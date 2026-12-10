package com.stevekung.indicatia.fabric.modmenu;

import com.stevekung.indicatia.config.IndicatiaConfig;
import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;

public class ModMenuIntegrationIN implements ModMenuApi
{
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory()
    {
        return parent -> IndicatiaConfig.build().generateScreen(parent);
    }
}