package com.helfix.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Entity.class)
public abstract class EntityRemoveMixin {

    /**
     * Redirects the removal logic to the server thread so Cobblemon's async
     * callbacks cannot touch world state off-thread.
     */
    @Redirect(
        method = "remove",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/entity/Entity;setRemoved(Lnet/minecraft/entity/Entity$RemovalReason;)V"
        )
    )
    private void helfix$runRemoveOnMainThread(Entity entity, Entity.RemovalReason reason) {
        World world = entity.getWorld();
        if (world instanceof ServerWorld serverWorld) {
            MinecraftServer server = serverWorld.getServer();
            if (!server.isOnThread()) {
                server.executeSync(() -> entity.setRemoved(reason));
                return;
            }
        }
        entity.setRemoved(reason);
    }
}
