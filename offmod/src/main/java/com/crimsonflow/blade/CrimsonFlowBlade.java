package com.crimsonflow.blade;

import com.crimsonflow.blade.gui.MenuScreen;
import com.crimsonflow.blade.module.SmartWebHelper;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CrimsonFlowBlade implements ClientModInitializer {
    public static final String MOD_ID = "crimsonflowblade";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static KeyMapping menuKey;

    @Override
    public void onInitializeClient() {
        ModuleManager.init();
        LOGGER.info("OpsevanCrimsonFlowBlade loaded");

        Identifier categoryId = Identifier.fromNamespaceAndPath(MOD_ID, "menu");

        menuKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.crimsonflowblade.menu",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_R,
                new KeyMapping.Category(categoryId)
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (menuKey.consumeClick()) {
                if (client.screen == null) {
                    client.setScreen(new MenuScreen());
                }
            }
            SmartWebHelper.tick();
        });
    }
}
