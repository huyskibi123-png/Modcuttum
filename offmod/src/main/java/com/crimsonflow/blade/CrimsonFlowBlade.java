package com.crimsonflow.blade;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CrimsonFlowBlade implements ClientModInitializer {
    public static final String MOD_ID = "crimsonflowblade";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        ModuleManager.init();
        LOGGER.info("CrimsonFlowBlade loaded");

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;
            while (client.options.keyAttack.consumeClick() && client.player.isShiftKeyDown()) {
                ModuleManager.hitbox.toggle();
            }
        });
    }
}
