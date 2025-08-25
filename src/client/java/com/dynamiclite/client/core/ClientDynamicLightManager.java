package com.dynamiclite.client.core;

import com.dynamiclite.config.DynamicLiteConfig;
import com.dynamiclite.core.DynamicLightManager;
import com.dynamiclite.util.LightSourceDetector;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.light.LightingProvider;
import it.unimi.dsi.fastutil.longs.Long2IntMap;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;

public class ClientDynamicLightManager {
    private static final ClientDynamicLightManager INSTANCE = new ClientDynamicLightManager();
    private final DynamicLightManager coreManager = DynamicLightManager.getInstance();
    
    // 客户端专用的光源缓存
    private final Long2IntMap clientDynamicLights = new Long2IntOpenHashMap();
    // 记录我们放置的隐形光源方块位置
    private final LongSet placedLightBlocks = new LongOpenHashSet();
    
    private BlockPos lastPlayerPos = null;
    private int lastLightLevel = 0;
    
    public static ClientDynamicLightManager getInstance() {
        return INSTANCE;
    }
    
    /**
     * 获取指定位置的动态光源等级（客户端专用）
     */
    public int getDynamicLightLevel(BlockPos pos) {
        return clientDynamicLights.get(pos.asLong());
    }
    
    /**
     * 客户端专用的玩家光源更新方法
     */
    public void updatePlayerLight(PlayerEntity player) {
        if (player == null) {
            return;
        }
        
        DynamicLiteConfig config = DynamicLiteConfig.getInstance();
        if (!config.enabled) {
            return;
        }
        
        MinecraftClient client = MinecraftClient.getInstance();
        World world = client.world;
        
        if (world == null || !world.isClient) {
            return;
        }
        
        // 获取玩家当前光源信息
        int lightLevel = LightSourceDetector.getPlayerLightLevel(player);
        BlockPos currentPos = LightSourceDetector.getPlayerLightPos(player);
        
        // 如果位置或光照等级有变化
        if (!currentPos.equals(lastPlayerPos) || lightLevel != lastLightLevel) {
            // 清理之前的光源
            clearPreviousLights(world);
            
            // 设置新的光源
            if (lightLevel > 0) {
                placeDynamicLights(world, currentPos, lightLevel);
            }
            
            lastPlayerPos = currentPos;
            lastLightLevel = lightLevel;
        }
        
        // 调用核心管理器的更新逻辑
        coreManager.updatePlayerLight(player);
    }
    
    /**
     * 清理之前放置的动态光源
     */
    private void clearPreviousLights(World world) {
        for (long pos : placedLightBlocks) {
            BlockPos blockPos = BlockPos.fromLong(pos);
            // 只有当该位置确实是我们放置的隐形光源时才移除
            if (world.getBlockState(blockPos).getBlock() == Blocks.LIGHT) {
                world.setBlockState(blockPos, Blocks.AIR.getDefaultState());
                world.getChunkManager().getLightingProvider().checkBlock(blockPos);
            }
        }
        placedLightBlocks.clear();
        clientDynamicLights.clear();
    }
    
    /**
     * 在指定位置放置动态光源
     */
    private void placeDynamicLights(World world, BlockPos centerPos, int lightLevel) {
        LightingProvider lightingProvider = world.getChunkManager().getLightingProvider();
        
        // 在玩家位置放置一个隐形光源方块
        if (world.getBlockState(centerPos).isAir()) {
            // 使用Minecraft的隐形光源方块
            world.setBlockState(centerPos, Blocks.LIGHT.getDefaultState());
            placedLightBlocks.add(centerPos.asLong());
            clientDynamicLights.put(centerPos.asLong(), lightLevel);
            lightingProvider.checkBlock(centerPos);
        }
        
        // 在周围也放置一些光源以确保光照传播
        for (int x = -1; x <= 1; x++) {
            for (int z = -1; z <= 1; z++) {
                if (x == 0 && z == 0) continue; // 跳过中心位置
                
                BlockPos lightPos = centerPos.add(x, 0, z);
                if (world.getBlockState(lightPos).isAir()) {
                    world.setBlockState(lightPos, Blocks.LIGHT.getDefaultState());
                    placedLightBlocks.add(lightPos.asLong());
                    clientDynamicLights.put(lightPos.asLong(), Math.max(0, lightLevel - 2));
                    lightingProvider.checkBlock(lightPos);
                }
            }
        }
    }
    
    /**
     * 处理客户端光照更新
     */
    public void processLightUpdates() {
        MinecraftClient client = MinecraftClient.getInstance();
        World world = client.world;
        
        if (world == null) {
            return;
        }
        
        coreManager.processLightUpdates();
    }
    
    /**
     * 清理客户端光源数据
     */
    public void removePlayer(PlayerEntity player) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world != null) {
            clearPreviousLights(client.world);
        }
        coreManager.removePlayer(player);
    }
    
    /**
     * 清理所有光源数据
     */
    public void clear() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world != null) {
            clearPreviousLights(client.world);
        }
        lastPlayerPos = null;
        lastLightLevel = 0;
        coreManager.clear();
    }
}