# Dynamic Lite 安装指南

## 📋 系统要求

- **Minecraft**: 1.20.1
- **Java**: 17 或更高版本
- **模组加载器**: Fabric Loader 0.14.0+
- **必需依赖**: Fabric API 0.88.1+

## 🚀 安装步骤

### 1. 安装 Fabric Loader

如果你还没有安装 Fabric：

1. 访问 [Fabric官网](https://fabricmc.net/use/)
2. 下载 Fabric Installer
3. 运行安装程序，选择 Minecraft 1.20.1
4. 点击"Install"安装

### 2. 下载依赖项

1. 访问 [Fabric API](https://modrinth.com/mod/fabric-api) 或 [CurseForge](https://curseforge.com/minecraft/mc-mods/fabric-api)
2. 下载适用于 Minecraft 1.20.1 的 Fabric API

### 3. 安装 Dynamic Lite

1. 下载 `dynamiclite-1.0.0.jar` 文件
2. 找到你的 Minecraft 安装目录：
   - **Windows**: `%APPDATA%\.minecraft`
   - **macOS**: `~/Library/Application Support/minecraft`
   - **Linux**: `~/.minecraft`
3. 将 `dynamiclite-1.0.0.jar` 和 Fabric API jar 文件放入 `mods` 文件夹

### 4. 启动游戏

1. 打开 Minecraft Launcher
2. 选择 Fabric 配置文件
3. 启动游戏
4. 手持火把等光源物品测试功能

## ⚙️ 配置

### 配置文件位置
启动游戏后，配置文件会自动创建在：
```
.minecraft/config/dynamiclite.json
```

### 基础配置示例
```json
{
  "enabled": true,
  "maxLightRange": 15,
  "updateInterval": 50,
  "showDebugInfo": false,
  "lightSources": {
    "enableTorches": true,
    "enableLanterns": true,
    "enableGlowstone": true,
    "torchLightLevel": 14,
    "lanternLightLevel": 15,
    "glowstoneLightLevel": 15
  }
}
```

## 🔧 故障排除

### 常见问题

**Q: Mod 没有加载？**
A: 检查是否安装了正确版本的 Fabric API 和 Fabric Loader

**Q: 光照效果不明显？**
A: 确保在较暗的环境中测试，并检查配置文件中的光照等级设置

**Q: 游戏崩溃？**
A: 检查 crash-reports 文件夹，确认是否与其他 Mod 冲突

### 调试模式

如需诊断问题：
1. 打开配置文件 `config/dynamiclite.json`
2. 设置 `"showDebugInfo": true`
3. 重启游戏
4. 查看控制台输出的调试信息

## 🤝 获取帮助

- **GitHub Issues**: 报告bug和功能请求
- **Discord**: 加入社区讨论
- **Wiki**: 查看详细文档

## 🔄 更新

当有新版本发布时：
1. 备份配置文件（可选）
2. 删除旧版本的 jar 文件
3. 下载并安装新版本
4. 启动游戏测试

---

**享受你的动态光照体验！** ✨