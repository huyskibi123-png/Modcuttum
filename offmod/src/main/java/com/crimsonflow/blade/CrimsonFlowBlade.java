package com.crimsonflow.blade;

import com.crimsonflow.blade.gui.MenuScreen;
import com.crimsonflow.blade.module.SmartWebHelper;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CrimsonFlowBlade implements ClientModInitializer {
    public static final String MOD_ID = "crimsonflowblade";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    private boolean menuOpen = false;

    @Override
    public void onInitializeClient() {
        ModuleManager.init();
        LOGGER.info("OpsevanCrimsonFlowBlade loaded");

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;

            // Lấy handle của cửa sổ game
            long windowHandle = client.getWindow().getWindow();

            // Nhấn phím R để mở Menu
            if (InputConstants.isKeyDown(windowHandle, GLFW.GLFW_KEY_R)) {
                if (!menuOpen) {
                    client.setScreen(new MenuScreen());
                    menuOpen = true;
                }
            } else {
                menuOpen = false;
            }

            // Chạy logic Smart Web
            SmartWebHelper.tick();
        });
    }
}
