package com.crimsonflow.blade.gui;

import com.crimsonflow.blade.ModuleManager;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class MenuScreen extends Screen {
    public MenuScreen() {
        super(Component.literal("OpsevanCrimsonFlowBlade"));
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
                }).bounds(cx - 120, cy - 40, 240, 20).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("Only Weapon: " + (ModuleManager.hitbox.isOnlyWeapon() ? "ON" : "OFF")),
                btn -> {
                    ModuleManager.hitbox.toggleOnlyWeapon();
                    btn.setMessage(Component.literal("Only Weapon: " + (ModuleManager.hitbox.isOnlyWeapon() ? "ON" : "OFF")));
                }).bounds(cx - 120, cy - 15, 240, 20).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("Smart Web: " + (ModuleManager.hitbox.isSmartWeb() ? "ON" : "OFF")),
                btn -> {
                    ModuleManager.hitbox.toggleSmartWeb();
                    btn.setMessage(Component.literal("Smart Web: " + (ModuleManager.hitbox.isSmartWeb() ? "ON" : "OFF")));
                }).bounds(cx - 120, cy + 10, 240, 20).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("Scale -"),
                btn -> ModuleManager.hitbox.setScale(ModuleManager.hitbox.getScale() - 0.5)
        ).bounds(cx - 120, cy + 35, 115, 20).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("Scale +"),
                btn -> ModuleManager.hitbox.setScale(ModuleManager.hitbox.getScale() + 0.5)
        ).bounds(cx + 5, cy + 35, 115, 20).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("Close"),
                btn -> this.onClose()
        ).bounds(cx - 120, cy + 60, 240, 20).build());
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        guiGraphics.fill(0, 0, this.width, this.height, 0x55000000);
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        guiGraphics.drawCenteredString(this.font, "§d§lOpsevanCrimsonFlowBlade", this.width / 2, 20, 0xFFFFFF);
        guiGraphics.drawCenteredString(this.font, "§fScale: §d" + ModuleManager.hitbox.getScale(), this.width / 2, this.height / 2 + 90, 0xFFFFFF);
    }
}
package com.crimsonflow.blade.gui;

import com.crimsonflow.blade.ModuleManager;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class MenuScreen extends Screen {
    public MenuScreen() {
        super(Component.literal("OpsevanCrimsonFlowBlade"));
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
                }).bounds(cx - 120, cy - 65, 240, 20).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("Only Weapon: " + (ModuleManager.hitbox.isOnlyWeapon() ? "ON" : "OFF")),
                btn -> {
                    ModuleManager.hitbox.toggleOnlyWeapon();
                    btn.setMessage(Component.literal("Only Weapon: " + (ModuleManager.hitbox.isOnlyWeapon() ? "ON" : "OFF")));
                }).bounds(cx - 120, cy - 40, 240, 20).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("Smart Web: " + (ModuleManager.hitbox.isSmartWeb() ? "ON" : "OFF")),
                btn -> {
                    ModuleManager.hitbox.toggleSmartWeb();
                    btn.setMessage(Component.literal("Smart Web: " + (ModuleManager.hitbox.isSmartWeb() ? "ON" : "OFF")));
                }).bounds(cx - 120, cy - 15, 240, 20).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("Auto Swap Web: " + (ModuleManager.hitbox.isAutoSwapWeb() ? "ON" : "OFF")),
                btn -> {
                    ModuleManager.hitbox.toggleAutoSwapWeb();
                    btn.setMessage(Component.literal("Auto Swap Web: " + (ModuleManager.hitbox.isAutoSwapWeb() ? "ON" : "OFF")));
                }).bounds(cx - 120, cy + 10, 240, 20).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("Scale -"),
                btn -> ModuleManager.hitbox.setScale(ModuleManager.hitbox.getScale() - 0.5)
        ).bounds(cx - 120, cy + 35, 115, 20).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("Scale +"),
                btn -> ModuleManager.hitbox.setScale(ModuleManager.hitbox.getScale() + 0.5)
        ).bounds(cx + 5, cy + 35, 115, 20).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("Close"),
                btn -> this.onClose()
        ).bounds(cx - 120, cy + 60, 240, 20).build());
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        guiGraphics.fill(0, 0, this.width, this.height, 0x55000000);
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        guiGraphics.drawCenteredString(this.font, "§d§lOpsevanCrimsonFlowBlade", this.width / 2, 20, 0xFFFFFF);
        guiGraphics.drawCenteredString(this.font, "§fScale: §d" + ModuleManager.hitbox.getScale(), this.width / 2, this.height / 2 + 90, 0xFFFFFF);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
