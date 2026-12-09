package com.swaphat.client.hudified.compatibility;

import com.swaphat.client.hudified.config.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import org.jspecify.annotations.NonNull;

public class ModmenuComp implements ModMenuApi {
    @Override
    public com.terraformersmc.modmenu.api.@NonNull ConfigScreenFactory<?> getModConfigScreenFactory() {
        return ConfigScreenFactory::create;
    }
}