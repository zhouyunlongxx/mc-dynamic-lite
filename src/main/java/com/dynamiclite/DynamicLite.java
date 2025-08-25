package com.dynamiclite;

import com.dynamiclite.config.DynamicLiteConfig;
import com.dynamiclite.core.DynamicLightManager;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DynamicLite implements ModInitializer {
    public static final String MOD_ID = "dynamiclite";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    
    @Override
    public void onInitialize() {
        LOGGER.info("Dynamic Lite is initializing...");
        
        // 加载配置
        DynamicLiteConfig config = DynamicLiteConfig.getInstance();
        LOGGER.info("Loaded configuration with {} enabled", config.enabled ? "dynamic lighting" : "dynamic lighting disabled");
        
        // 初始化动态光源管理器
        DynamicLightManager.getInstance();
        
        LOGGER.info("Dynamic Lite has been initialized successfully!");
    }
}