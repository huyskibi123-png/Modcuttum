package com.crimsonflow.blade.module;

import com.crimsonflow.blade.ModuleManager;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

public class SmartWebHelper {
    public static void tick() {
        if (!ModuleManager.hitbox.isSmartWeb()) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return;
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
                mc.gameMode.useItemOn(mc.player, net.minecraft.world.InteractionHand.MAIN_HAND, new net.minecraft.world.phys.BlockHitResult(Vec3.atCenterOf(placePos), net.minecraft.core.Direction.UP, placePos, false));
            }
        }
    }
}
