package com.crimsonflow.blade.gui;

import com.crimsonflow.blade.ModuleManager;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class MenuScreen extends Screen {
    public MenuScreen() {
        super(Component.literal("CrimsonFlowBlade Menu"));
    }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int cy = this.height / 2;

        this.addRenderableWidget(Button.builder(
                Component.literal("Hitbox: " + (ModuleManager.hitbox.isEnabled() ? "ON" : "OFF")),
                btn -> {
                    ModuleManager.hitbox.toggle();
                    btn.setMessage(Component.literal("Hitbox: " + (ModuleManager.hitbox.isEnabled() ? "ON" : "OFF")));
                }).bounds(cx - 100, cy - 40, 200, 20).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("Scale -"),
                btn -> ModuleManager.hitbox.setScale(ModuleManager.hitbox.getScale() - 0.5)
        ).bounds(cx - 100, cy - 10, 95, 20).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("Scale +"),
                btn -> ModuleManager.hitbox.setScale(ModuleManager.hitbox.getScale() + 0.5)
        ).bounds(cx + 5, cy - 10, 95, 20).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("Close"),
                btn -> this.onClose()
        ).bounds(cx - 100, cy + 20, 200, 20).build());
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        guiGraphics.drawCenteredString(this.font, "Scale: " + ModuleManager.hitbox.getScale(), this.width / 2, this.height / 2 + 50, 0xFFFFFF);
    }
}
