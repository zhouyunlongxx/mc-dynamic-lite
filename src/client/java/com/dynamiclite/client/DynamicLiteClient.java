package com.dynamiclite.client;

import com.dynamiclite.client.core.ClientDynamicLightManager;
import com.dynamiclite.config.DynamicLiteConfig;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DynamicLiteClient implements ClientModInitializer {
    private static final Logger LOGGER = LoggerFactory.getLogger("dynamiclite-client");
    
    @Override
    public void onInitializeClient() {
        LOGGER.info("Dynamic Lite Client is initializing...");
        
        // 注册客户端tick事件
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            DynamicLiteConfig config = DynamicLiteConfig.getInstance();
            if (config.enabled && client.player != null && client.world != null) {
                ClientDynamicLightManager.getInstance().updatePlayerLight(client.player);
            }
        });
        
        // 注册连接事件
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> {
            // 玩家断开连接时清理光源数据
            ClientDynamicLightManager.getInstance().clear();
        });
        
        LOGGER.info("Dynamic Lite Client has been initialized successfully!");
    }
}