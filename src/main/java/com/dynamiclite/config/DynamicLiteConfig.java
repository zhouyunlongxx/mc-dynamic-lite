package com.dynamiclite.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class DynamicLiteConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("dynamiclite.json");
    private static DynamicLiteConfig instance;
    
    // 配置选项
    public boolean enabled = true;
    public int maxLightRange = 15;
    public int updateInterval = 50; // 毫秒
    public int maxUpdatesPerTick = 10;
    public boolean enablePerformanceMode = false;
    public boolean showDebugInfo = false;
    
    // 光源配置
    public LightSourceConfig lightSources = new LightSourceConfig();
    
    public static DynamicLiteConfig getInstance() {
        if (instance == null) {
            instance = load();
        }
        return instance;
    }
    
    public static DynamicLiteConfig load() {
        if (Files.exists(CONFIG_PATH)) {
            try {
                String json = Files.readString(CONFIG_PATH);
                DynamicLiteConfig config = GSON.fromJson(json, DynamicLiteConfig.class);
                if (config != null) {
                    return config;
                }
            } catch (IOException | JsonSyntaxException e) {
                System.err.println("Failed to load DynamicLite config: " + e.getMessage());
            }
        }
        
        // 如果加载失败或文件不存在，创建默认配置
        DynamicLiteConfig defaultConfig = new DynamicLiteConfig();
        defaultConfig.save();
        return defaultConfig;
    }
    
    public void save() {
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            String json = GSON.toJson(this);
            Files.writeString(CONFIG_PATH, json, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            System.err.println("Failed to save DynamicLite config: " + e.getMessage());
        }
    }
    
    public static class LightSourceConfig {
        public boolean enableTorches = true;
        public boolean enableLanterns = true;
        public boolean enableGlowstone = true;
        public boolean enableLavaBucket = true;
        public boolean enableFireCharge = true;
        public boolean enableBlazeRod = true;
        public boolean enableGlowBerries = true;
        public boolean enableFroglights = true;
        public boolean enableEndRod = true;
        public boolean enableCustomItems = true;
        
        // 自定义光源强度调节
        public int torchLightLevel = 14;
        public int lanternLightLevel = 15;
        public int glowstoneLightLevel = 15;
        public int lavaBucketLightLevel = 15;
    }
}