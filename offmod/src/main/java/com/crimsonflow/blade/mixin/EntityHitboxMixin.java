package com.crimsonflow.blade.mixin;
import com.crimsonflow.blade.ModuleManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
@Mixin(Entity.class)
public abstract class EntityHitboxMixin {
    @Inject(method = "getBoundingBox", at = @At("RETURN"), cancellable = true)
    private void cfExpandHitbox(CallbackInfoReturnable<Box> cir) {
        if (ModuleManager.hitbox == null || !ModuleManager.hitbox.isEnabled()) return;
        Entity self = (Entity)(Object)this;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || self == mc.player) return;
        if (!(self instanceof PlayerEntity)) return;
        double dist = mc.player.distanceTo(self);
        if (dist > ModuleManager.hitbox.getMaxDist()) return;
        double scale = ModuleManager.hitbox.getScale();
        Box original = cir.getReturnValue();
        if (original == null) return;
        double dx = original.getLengthX() * scale;
        double dz = original.getLengthZ() * scale;
        double dy = original.getLengthY() * scale;
        Box expanded = new Box(original.getCenter().x - dx / 2, original.minY, original.getCenter().z - dz / 2, original.getCenter().x + dx / 2, original.minY + dy, original.getCenter().z + dz / 2);
        cir.setReturnValue(expanded);
    }
}
