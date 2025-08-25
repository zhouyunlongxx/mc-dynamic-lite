# Dynamic Lite v1.0.0 Release Notes

## 🎉 首次发布

Dynamic Lite 是一个轻量级动态光照 Mod，为 Minecraft 1.20.1 + Fabric 提供真实的手持光源照明效果。

### ✨ 核心功能

- **智能光源检测** - 自动识别手持的火把、萤石、灯笼等光源物品
- **实时动态光照** - 光照随玩家移动实时更新，提供沉浸式探险体验
- **高度可配置** - 支持自定义光源类型、光照等级和更新频率
- **性能优化** - 使用高效的隐形光源方块技术，对性能影响极小

### 🔧 技术规格

- **Minecraft版本**: 1.20.1
- **模组加载器**: Fabric Loader 0.14.0+
- **依赖项**: Fabric API 0.88.1+
- **运行环境**: 客户端 (无需服务器安装)

### 📋 支持的光源物品

| 物品 | 默认光照等级 |
|------|-------------|
| 火把 | 14 |
| 灯笼/魂灯笼 | 15 |
| 萤石 | 15 |
| 熔岩桶 | 15 |
| 烈焰棒 | 10 |
| 末地烛 | 14 |
| 荧光浆果 | 9 |
| 蛙明灯 | 15 |

### 🎮 使用方法

1. 下载并安装 Fabric Loader 和 Fabric API
2. 将 `dynamiclite-1.0.0.jar` 放入 `mods` 文件夹
3. 启动游戏，手持任意光源物品即可享受动态光照

### ⚙️ 配置文件

首次启动后，配置文件位于 `config/dynamiclite.json`：

```json
{
  "enabled": true,
  "maxLightRange": 15,
  "updateInterval": 50,
  "showDebugInfo": false,
  "lightSources": {
    "torchLightLevel": 14,
    "lanternLightLevel": 15,
    "glowstoneLightLevel": 15
  }
}
```

### 🔍 调试功能

设置 `showDebugInfo: true` 可在控制台查看详细的光照更新信息，便于故障排除。

### 🐛 已知问题

- 快速移动时光照更新可能有轻微延迟
- 在某些材质包下可能出现兼容性问题

### 📄 许可协议

本项目采用 MIT 许可协议开源。

---

**首次发布版本，欢迎反馈和建议！** 🌟