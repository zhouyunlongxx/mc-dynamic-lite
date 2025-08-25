package com.dynamiclite.core;

import com.dynamiclite.config.DynamicLiteConfig;
import com.dynamiclite.util.LightSourceDetector;
import it.unimi.dsi.fastutil.longs.Long2IntMap;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class DynamicLightManager {
    private static final DynamicLightManager INSTANCE = new DynamicLightManager();
    
    // 存储动态光源位置和光照等级
    private final Long2IntMap dynamicLights = new Long2IntOpenHashMap();
    
    // 存储玩家的光源信息
    private final Map<PlayerEntity, PlayerLightData> playerLights = new ConcurrentHashMap<>();
    
    // 性能优化：限制更新频率
    private long lastUpdateTime = 0;
    private long updateInterval = 50; // 可配置的更新间隔
    
    // 性能优化：批量更新队列
    private final Map<Long, Integer> pendingUpdates = new ConcurrentHashMap<>();
    private int maxUpdatesPerTick = 10; // 可配置的每tick最大更新数
    
    public static DynamicLightManager getInstance() {
        return INSTANCE;
    }
    
    /**
     * 更新玩家的动态光源
     */
    public void updatePlayerLight(PlayerEntity player) {
        if (player == null) {
            return;
        }
        
        DynamicLiteConfig config = DynamicLiteConfig.getInstance();
        if (!config.enabled) {
            return;
        }
        
        // 更新配置值
        this.updateInterval = config.updateInterval;
        this.maxUpdatesPerTick = config.maxUpdatesPerTick;
        
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastUpdateTime < updateInterval) {
            return;
        }
        lastUpdateTime = currentTime;
        
        PlayerLightData oldData = playerLights.get(player);
        int newLightLevel = LightSourceDetector.getPlayerLightLevel(player);
        BlockPos newPos = LightSourceDetector.getPlayerLightPos(player);
        
        if (oldData == null) {
            oldData = new PlayerLightData(0, newPos);
        }
        
        if (LightSourceDetector.shouldUpdateLight(oldData.lightLevel, newLightLevel, oldData.position, newPos)) {
            // 移除旧位置的光源
            if (oldData.lightLevel > 0) {
                removeDynamicLight(oldData.position);
            }
            
            // 添加新位置的光源
            if (newLightLevel > 0) {
                addDynamicLight(newPos, newLightLevel);
            }
            
            // 更新玩家数据
            playerLights.put(player, new PlayerLightData(newLightLevel, newPos));
        }
    }
    
    /**
     * 添加动态光源
     */
    public void addDynamicLight(BlockPos pos, int lightLevel) {
        if (lightLevel <= 0) return;
        
        long posKey = pos.asLong();
        int oldLevel = dynamicLights.get(posKey);
        
        if (oldLevel != lightLevel) {
            dynamicLights.put(posKey, lightLevel);
            scheduleLightUpdate(pos, lightLevel);
        }
    }
    
    /**
     * 移除动态光源
     */
    public void removeDynamicLight(BlockPos pos) {
        long posKey = pos.asLong();
        if (dynamicLights.containsKey(posKey)) {
            dynamicLights.remove(posKey);
            scheduleLightUpdate(pos, 0);
        }
    }
    
    /**
     * 获取指定位置的动态光源等级
     */
    public int getDynamicLightLevel(BlockPos pos) {
        return dynamicLights.get(pos.asLong());
    }
    
    /**
     * 检查位置是否有动态光源
     */
    public boolean hasDynamicLight(BlockPos pos) {
        return dynamicLights.containsKey(pos.asLong());
    }
    
    /**
     * 安排光照更新（批量处理以提高性能）
     */
    private void scheduleLightUpdate(BlockPos pos, int lightLevel) {
        pendingUpdates.put(pos.asLong(), lightLevel);
    }
    
    /**
     * 处理所有待处理的光照更新
     */
    public void processLightUpdates() {
        if (pendingUpdates.isEmpty()) {
            return;
        }
        
        // 简化的处理逻辑，实际的光照更新需要在客户端进行
        Iterator<Map.Entry<Long, Integer>> iterator = pendingUpdates.entrySet().iterator();
        int processedCount = 0;
        
        while (iterator.hasNext() && processedCount < maxUpdatesPerTick) {
            Map.Entry<Long, Integer> entry = iterator.next();
            BlockPos pos = BlockPos.fromLong(entry.getKey());
            
            // 这里可以添加更多的光照更新逻辑
            // 实际的Minecraft光照更新需要在客户端环境中进行
            
            iterator.remove();
            processedCount++;
        }
    }
    
    /**
     * 清理玩家的光源数据
     */
    public void removePlayer(PlayerEntity player) {
        PlayerLightData data = playerLights.remove(player);
        if (data != null && data.lightLevel > 0) {
            removeDynamicLight(data.position);
        }
    }
    
    /**
     * 清理所有动态光源
     */
    public void clear() {
        dynamicLights.clear();
        playerLights.clear();
        pendingUpdates.clear();
    }
    
    /**
     * 玩家光源数据类
     */
    private static class PlayerLightData {
        final int lightLevel;
        final BlockPos position;
        
        PlayerLightData(int lightLevel, BlockPos position) {
            this.lightLevel = lightLevel;
            this.position = position.toImmutable();
        }
    }
}