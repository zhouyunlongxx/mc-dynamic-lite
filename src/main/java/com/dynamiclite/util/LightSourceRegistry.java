package com.dynamiclite.util;

import com.dynamiclite.config.DynamicLiteConfig;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.block.Blocks;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;

public class LightSourceRegistry {
    private static final Object2IntMap<Item> ITEM_LIGHT_VALUES = new Object2IntOpenHashMap<>();
    private static final Object2IntMap<Block> BLOCK_LIGHT_VALUES = new Object2IntOpenHashMap<>();
    
    static {
        // 初始化光源物品
        registerItemLightSource(Items.TORCH, 14);
        registerItemLightSource(Items.SOUL_TORCH, 10);
        registerItemLightSource(Items.LANTERN, 15);
        registerItemLightSource(Items.SOUL_LANTERN, 10);
        registerItemLightSource(Items.CAMPFIRE, 15);
        registerItemLightSource(Items.SOUL_CAMPFIRE, 10);
        registerItemLightSource(Items.GLOWSTONE, 15);
        registerItemLightSource(Items.GLOWSTONE_DUST, 8);
        registerItemLightSource(Items.JACK_O_LANTERN, 15);
        registerItemLightSource(Items.REDSTONE_TORCH, 7);
        registerItemLightSource(Items.LAVA_BUCKET, 15);
        registerItemLightSource(Items.FIRE_CHARGE, 10);
        registerItemLightSource(Items.BLAZE_ROD, 10);
        registerItemLightSource(Items.BLAZE_POWDER, 7);
        registerItemLightSource(Items.MAGMA_CREAM, 8);
        registerItemLightSource(Items.SHROOMLIGHT, 15);
        registerItemLightSource(Items.GLOW_INK_SAC, 8);
        registerItemLightSource(Items.GLOW_BERRIES, 10);
        registerItemLightSource(Items.OCHRE_FROGLIGHT, 15);
        registerItemLightSource(Items.VERDANT_FROGLIGHT, 15);
        registerItemLightSource(Items.PEARLESCENT_FROGLIGHT, 15);
        registerItemLightSource(Items.END_ROD, 14);
        
        // 初始化光源方块
        registerBlockLightSource(Blocks.TORCH, 14);
        registerBlockLightSource(Blocks.WALL_TORCH, 14);
        registerBlockLightSource(Blocks.SOUL_TORCH, 10);
        registerBlockLightSource(Blocks.SOUL_WALL_TORCH, 10);
        registerBlockLightSource(Blocks.LANTERN, 15);
        registerBlockLightSource(Blocks.SOUL_LANTERN, 10);
        registerBlockLightSource(Blocks.CAMPFIRE, 15);
        registerBlockLightSource(Blocks.SOUL_CAMPFIRE, 10);
        registerBlockLightSource(Blocks.GLOWSTONE, 15);
        registerBlockLightSource(Blocks.JACK_O_LANTERN, 15);
        registerBlockLightSource(Blocks.REDSTONE_TORCH, 7);
        registerBlockLightSource(Blocks.REDSTONE_WALL_TORCH, 7);
        registerBlockLightSource(Blocks.LAVA, 15);
        registerBlockLightSource(Blocks.FIRE, 15);
        registerBlockLightSource(Blocks.SOUL_FIRE, 10);
        registerBlockLightSource(Blocks.SHROOMLIGHT, 15);
        registerBlockLightSource(Blocks.OCHRE_FROGLIGHT, 15);
        registerBlockLightSource(Blocks.VERDANT_FROGLIGHT, 15);
        registerBlockLightSource(Blocks.PEARLESCENT_FROGLIGHT, 15);
        registerBlockLightSource(Blocks.END_ROD, 14);
        registerBlockLightSource(Blocks.MAGMA_BLOCK, 3);
        registerBlockLightSource(Blocks.CAVE_VINES, 14);
        registerBlockLightSource(Blocks.CAVE_VINES_PLANT, 14);
    }
    
    public static void registerItemLightSource(Item item, int lightLevel) {
        ITEM_LIGHT_VALUES.put(item, Math.max(0, Math.min(15, lightLevel)));
    }
    
    public static void registerBlockLightSource(Block block, int lightLevel) {
        BLOCK_LIGHT_VALUES.put(block, Math.max(0, Math.min(15, lightLevel)));
    }
    
    public static int getItemLightLevel(ItemStack stack) {
        if (stack.isEmpty()) {
            return 0;
        }
        
        DynamicLiteConfig config = DynamicLiteConfig.getInstance();
        DynamicLiteConfig.LightSourceConfig lightConfig = config.lightSources;
        
        // 检查配置是否启用该物品类型
        Item item = stack.getItem();
        if ((item == Items.TORCH && !lightConfig.enableTorches) ||
            (item == Items.LANTERN && !lightConfig.enableLanterns) ||
            (item == Items.GLOWSTONE && !lightConfig.enableGlowstone) ||
            (item == Items.LAVA_BUCKET && !lightConfig.enableLavaBucket) ||
            (item == Items.FIRE_CHARGE && !lightConfig.enableFireCharge) ||
            (item == Items.BLAZE_ROD && !lightConfig.enableBlazeRod) ||
            (item == Items.GLOW_BERRIES && !lightConfig.enableGlowBerries) ||
            ((item == Items.OCHRE_FROGLIGHT || item == Items.VERDANT_FROGLIGHT || item == Items.PEARLESCENT_FROGLIGHT) && !lightConfig.enableFroglights) ||
            (item == Items.END_ROD && !lightConfig.enableEndRod)) {
            return 0;
        }
        
        // 使用配置中的自定义光照等级
        if (item == Items.TORCH && lightConfig.torchLightLevel != 14) {
            return lightConfig.torchLightLevel;
        }
        if (item == Items.LANTERN && lightConfig.lanternLightLevel != 15) {
            return lightConfig.lanternLightLevel;
        }
        if (item == Items.GLOWSTONE && lightConfig.glowstoneLightLevel != 15) {
            return lightConfig.glowstoneLightLevel;
        }
        if (item == Items.LAVA_BUCKET && lightConfig.lavaBucketLightLevel != 15) {
            return lightConfig.lavaBucketLightLevel;
        }
        
        return ITEM_LIGHT_VALUES.getInt(item);
    }
    
    public static int getBlockLightLevel(Block block) {
        return BLOCK_LIGHT_VALUES.getInt(block);
    }
    
    public static boolean isLightSource(ItemStack stack) {
        return getItemLightLevel(stack) > 0;
    }
    
    public static boolean isLightSource(Block block) {
        return getBlockLightLevel(block) > 0;
    }
}