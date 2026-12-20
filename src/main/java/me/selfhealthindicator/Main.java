package me.selfhealthindicator;

import me.selfhealthindicator.command.ModCommand;
import me.selfhealthindicator.config.ModConfig;
import me.selfhealthindicator.render.HealthHudRender;
import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.serializer.JanksonConfigSerializer;
import net.fabricmc.api.ClientModInitializer;

public class Main implements ClientModInitializer {
    private static ModConfig config;

    @Override
    public void onInitializeClient() {
        AutoConfig.register(ModConfig.class, JanksonConfigSerializer::new);
        config = AutoConfig.getConfigHolder(ModConfig.class).getConfig();
        new HealthHudRender(config);
        new ModCommand(config);
    }

    public static ModConfig getConfig() {
        return config;
    }
}
