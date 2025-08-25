package com.dynamiclite.mixin;

import com.dynamiclite.client.core.ClientDynamicLightManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.light.LightingProvider;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
public class WorldRendererMixin {
    
    @Shadow @Final private MinecraftClient client;
    
    @Inject(method = "render", at = @At("HEAD"))
    private void onRender(CallbackInfo ci) {
        PlayerEntity player = client.player;
        if (player != null && client.world != null) {
            ClientDynamicLightManager manager = ClientDynamicLightManager.getInstance();
            manager.updatePlayerLight(player);
            
            // 强制更新渲染区域的光照
            BlockPos playerPos = player.getBlockPos();
            World world = client.world;
            LightingProvider lightingProvider = world.getChunkManager().getLightingProvider();
            
            // 更新玩家周围的光照
            for (int x = -8; x <= 8; x++) {
                for (int y = -8; y <= 8; y++) {
                    for (int z = -8; z <= 8; z++) {
                        BlockPos checkPos = playerPos.add(x, y, z);
                        int dynamicLight = manager.getDynamicLightLevel(checkPos);
                        if (dynamicLight > 0) {
                            lightingProvider.checkBlock(checkPos);
                        }
                    }
                }
            }
        }
    }
}