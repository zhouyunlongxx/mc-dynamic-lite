package com.dynamiclite.util;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;

public class LightSourceDetector {
    
    /**
     * 检测玩家持有的物品是否为光源
     * @param player 玩家实体
     * @return 光照强度 (0-15)
     */
    public static int getPlayerLightLevel(PlayerEntity player) {
        int maxLight = 0;
        
        // 检查主手物品
        ItemStack mainHand = player.getMainHandStack();
        int mainHandLight = LightSourceRegistry.getItemLightLevel(mainHand);
        maxLight = Math.max(maxLight, mainHandLight);
        
        // 检查副手物品
        ItemStack offHand = player.getOffHandStack();
        int offHandLight = LightSourceRegistry.getItemLightLevel(offHand);
        maxLight = Math.max(maxLight, offHandLight);
        
        // 检查盔甲槽
        for (ItemStack armorStack : player.getArmorItems()) {
            int armorLight = LightSourceRegistry.getItemLightLevel(armorStack);
            maxLight = Math.max(maxLight, armorLight);
        }
        
        return maxLight;
    }
    
    /**
     * 获取玩家当前位置
     * @param player 玩家实体
     * @return 玩家脚下的方块位置
     */
    public static BlockPos getPlayerLightPos(PlayerEntity player) {
        return BlockPos.ofFloored(player.getX(), player.getY(), player.getZ());
    }
    
    /**
     * 检查是否需要更新光照
     * @param oldLightLevel 旧的光照等级
     * @param newLightLevel 新的光照等级
     * @param oldPos 旧位置
     * @param newPos 新位置
     * @return 是否需要更新
     */
    public static boolean shouldUpdateLight(int oldLightLevel, int newLightLevel, BlockPos oldPos, BlockPos newPos) {
        return oldLightLevel != newLightLevel || !oldPos.equals(newPos);
    }
}