package com.crimsonflow.blade.module;

import com.crimsonflow.blade.ModuleManager;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

public class SmartWebHelper {
    public static void tick() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return;
        if (!ModuleManager.hitbox.isSmartWeb()) return;

        String currentItem = mc.player.getMainHandItem().getItem().toString().toLowerCase();
        if (currentItem.contains("sword") || currentItem.contains("axe")) {
            ModuleManager.hitbox.setLastWeaponSlot(mc.player.getInventory().getSelectedSlot());
        }

        if (ModuleManager.hitbox.isAutoSwapWeb() && !mc.player.getMainHandItem().is(Items.COBWEB)) {
            int webSlot = findWebSlot(mc);
            if (webSlot != -1) {
                mc.player.getInventory().setSelectedSlot(webSlot);
            } else {
                return;
            }
        }

        if (!mc.player.getMainHandItem().is(Items.COBWEB)) return;

        for (Player target : mc.level.players()) {
            if (target == mc.player) continue;
            double dist = mc.player.distanceTo(target);
            if (dist > 3.5) continue;

            int blocksUp = 1;
            if (target.getDeltaMovement().y > 0.25) {
                blocksUp = 3;
            } else if (target.getDeltaMovement().y > 0.1) {
                blocksUp = 2;
            }

            BlockPos placePos = BlockPos.containing(target.getX(), target.getY() + blocksUp, target.getZ());
            if (mc.level.isEmptyBlock(placePos)) {
                mc.gameMode.useItemOn(mc.player, net.minecraft.world.InteractionHand.MAIN_HAND,
                        new net.minecraft.world.phys.BlockHitResult(Vec3.atCenterOf(placePos), net.minecraft.core.Direction.UP, placePos, false));

                if (ModuleManager.hitbox.isAutoSwapWeb() && ModuleManager.hitbox.getLastWeaponSlot() != -1) {
                    mc.player.getInventory().setSelectedSlot(ModuleManager.hitbox.getLastWeaponSlot());
                }
            }
        }
    }

    private static int findWebSlot(Minecraft mc) {
        for (int i = 0; i < 9; i++) {
            if (mc.player.getInventory().getItem(i).is(Items.COBWEB)) {
                return i;
            }
        }
        return -1;
    }
}
