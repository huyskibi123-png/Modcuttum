package com.crimsonflow.blade.mixin;

import com.crimsonflow.blade.ModuleManager;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class EntityHitboxMixin {
    @Inject(method = "getBoundingBox", at = @At("RETURN"), cancellable = true)
    private void cfExpandHitbox(CallbackInfoReturnable<AABB> cir) {
        if (ModuleManager.hitbox == null || !ModuleManager.hitbox.isEnabled()) return;
        Entity self = (Entity)(Object)this;
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || self == mc.player) return;
        if (!(self instanceof Player)) return;

        double dist = mc.player.distanceTo(self);
        if (dist > ModuleManager.hitbox.getMaxDist()) return;

        double scale = ModuleManager.hitbox.getScale();
        AABB original = cir.getReturnValue();
        if (original == null) return;

        double dx = (original.maxX - original.minX) * scale;
        double dz = (original.maxZ - original.minZ) * scale;
        double dy = (original.maxY - original.minY) * scale;
        AABB expanded = new AABB(
            original.getCenter().x - dx / 2, original.minY, original.getCenter().z - dz / 2,
            original.getCenter().x + dx / 2, original.minY + dy, original.getCenter().z + dz / 2
        );
        cir.setReturnValue(expanded);
    }
}
