package com.dynamiclite.mixin;

import com.dynamiclite.client.core.ClientDynamicLightManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientWorld.class)
public class ClientWorldMixin {
    
    @Inject(method = "tick", at = @At("HEAD"))
    private void onTick(CallbackInfo ci) {
        // 每tick处理光照更新
        ClientDynamicLightManager.getInstance().processLightUpdates();
    }
    
    @Inject(method = "removeEntity", at = @At("HEAD"))
    private void onRemoveEntity(int entityId, net.minecraft.entity.Entity.RemovalReason removalReason, CallbackInfo ci) {
        ClientWorld world = (ClientWorld) (Object) this;
        net.minecraft.entity.Entity entity = world.getEntityById(entityId);
        
        // 当玩家离开时清理其光源数据
        if (entity instanceof PlayerEntity player) {
            ClientDynamicLightManager.getInstance().removePlayer(player);
        }
    }
}