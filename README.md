# Dynamic Lite - Minecraft 动态光源模组

**客户端专用模组** - 一个轻量级的动态光源模组，为Minecraft 1.20版本设计，基于Fabric框架。

> **重要说明**：此模组仅需在客户端安装，服务端无需安装。可在任何类型的服务器上使用。

## 🌟 功能特性

### 🔥 动态光源
- 玩家手持发光物品时能够照亮周围区域
- 光照随玩家移动实时更新
- 支持主手和副手光源

### ⚡ 性能优化
- 采用多种优化策略，确保流畅的游戏体验
- 客户端渲染，不影响服务器性能
- 智能缓存和批量更新机制

### ⚙️ 高度可配置
- 支持自定义光源物品和光照强度
- 可调节更新频率和性能参数
- 完整的配置文件支持

### 🌐 广泛兼容性
- **客户端专用**：只需在你的客户端安装
- **服务器兼容**：可在任何服务器上使用
  - ✅ 纯净 Vanilla 服务器
  - ✅ Fabric/Forge 服务器  
  - ✅ 插件服务器
- **模组兼容**：与其他模组兼容性良好

## 支持的光源物品

- 火把 (Torch) - 光照等级14
- 灯笼 (Lantern) - 光照等级15
- 荧石 (Glowstone) - 光照等级15
- 岩浆桶 (Lava Bucket) - 光照等级15
- 火焰弹 (Fire Charge) - 光照等级10
- 烈焰棒 (Blaze Rod) - 光照等级10
- 发光浆果 (Glow Berries) - 光照等级10
- 蛙明灯 (Froglights) - 光照等级15
- 末地烛 (End Rod) - 光照等级14
- 以及更多...

## 安装要求

- Minecraft 1.20.1
- Fabric Loader 0.14.0 或更高版本
- Fabric API 0.88.1 或更高版本
- Java 17 或更高版本

## 安装方法

1. 安装 [Fabric Loader](https://fabricmc.net/use/installer/)
2. 下载 [Fabric API](https://modrinth.com/mod/fabric-api)
3. 下载 Dynamic Lite 模组文件
4. 将模组文件放入 `.minecraft/mods` 文件夹
5. 启动游戏

## 配置选项

模组会在 `.minecraft/config/dynamiclite.json` 生成配置文件，支持以下选项：

```json
{
  "enabled": true,                    // 启用/禁用模组
  "maxLightRange": 15,               // 最大光照范围
  "updateInterval": 50,              // 更新间隔(毫秒)
  "maxUpdatesPerTick": 10,           // 每tick最大更新数
  "enablePerformanceMode": false,     // 性能模式
  "showDebugInfo": false,            // 显示调试信息
  "lightSources": {
    "enableTorches": true,           // 启用火把
    "enableLanterns": true,          // 启用灯笼
    "torchLightLevel": 14,          // 火把光照等级
    "lanternLightLevel": 15         // 灯笼光照等级
    // ... 更多配置选项
  }
}
```

## 性能优化特性

- **更新频率限制**: 避免过于频繁的光照计算
- **批量处理**: 将多个光照更新打包处理
- **区块加载检查**: 只处理已加载区块的光照
- **缓存系统**: 减少重复计算
- **可配置参数**: 根据硬件性能调整更新策略

## 构建项目

```bash
# 克隆项目
git clone https://github.com/dynamiclite/dynamiclite.git
cd dynamiclite

# 构建模组
./gradlew build

# 运行客户端测试
./gradlew runClient
```

## 兼容性

- ✅ 单人游戏
- ✅ 多人游戏
- ✅ 其他光照模组
- ✅ 性能优化模组 (如 Sodium, Lithium)

## 许可证

本项目采用 MIT 许可证，详情请见 LICENSE 文件。

## 贡献

欢迎提交问题报告和拉取请求！请确保：

1. 代码符合项目风格
2. 包含适当的注释
3. 通过所有测试
4. 更新相关文档

## 联系方式

- GitHub Issues: 报告问题和建议
- 讨论区: 交流使用心得

## 更新日志

### v1.0.0
- 初始版本发布
- 支持基础动态光源功能
- 包含性能优化
- 提供配置文件支持