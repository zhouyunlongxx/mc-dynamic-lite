#!/bin/bash

# Dynamic Lite 发布自动化脚本

set -e

echo "🚀 Dynamic Lite 发布脚本启动"

# 配置信息
MOD_NAME="Dynamic Lite"
VERSION="1.0.0"
MC_VERSION="1.20.1"
FABRIC_VERSION="0.14.0"

# 颜色输出
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# 检查Java环境
echo "📋 检查开发环境..."
if ! command -v java &> /dev/null; then
    echo -e "${RED}❌ Java未找到，请安装Java 17+${NC}"
    exit 1
fi

JAVA_VERSION=$(java -version 2>&1 | head -n 1 | cut -d'"' -f2 | cut -d'.' -f1)
if [ "$JAVA_VERSION" -lt 17 ]; then
    echo -e "${RED}❌ Java版本过低，需要Java 17+${NC}"
    exit 1
fi

echo -e "${GREEN}✅ Java环境检查通过${NC}"

# 清理构建
echo "🧹 清理之前的构建..."
./gradlew clean

# 运行测试（如果有）
echo "🧪 运行测试..."
# ./gradlew test

# 构建项目
echo "🔨 构建项目..."
./gradlew build

if [ $? -eq 0 ]; then
    echo -e "${GREEN}✅ 构建成功${NC}"
else
    echo -e "${RED}❌ 构建失败${NC}"
    exit 1
fi

# 检查构建文件
BUILD_DIR="build/libs"
JAR_FILE="$BUILD_DIR/dynamiclite-$VERSION.jar"
SOURCES_JAR="$BUILD_DIR/dynamiclite-$VERSION-sources.jar"

if [ ! -f "$JAR_FILE" ]; then
    echo -e "${RED}❌ 主jar文件未找到: $JAR_FILE${NC}"
    exit 1
fi

if [ ! -f "$SOURCES_JAR" ]; then
    echo -e "${YELLOW}⚠️  源码jar文件未找到: $SOURCES_JAR${NC}"
fi

echo -e "${GREEN}✅ 构建文件检查完成${NC}"

# 创建发布目录
RELEASE_DIR="release/v$VERSION"
mkdir -p "$RELEASE_DIR"

# 复制文件到发布目录
echo "📦 准备发布文件..."
cp "$JAR_FILE" "$RELEASE_DIR/"
if [ -f "$SOURCES_JAR" ]; then
    cp "$SOURCES_JAR" "$RELEASE_DIR/"
fi

# 复制文档
cp README.md "$RELEASE_DIR/"
cp INSTALL.md "$RELEASE_DIR/"
cp RELEASE.md "$RELEASE_DIR/"
cp RELEASE_CHECKLIST.md "$RELEASE_DIR/"

# 生成文件校验和
echo "🔐 生成文件校验和..."
cd "$RELEASE_DIR"
sha256sum *.jar > checksums.sha256
cd - > /dev/null

# 显示文件信息
echo "📊 发布包信息:"
echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
ls -la "$RELEASE_DIR"
echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"

# 显示校验和
echo "🔍 文件校验和:"
cat "$RELEASE_DIR/checksums.sha256"

# 压缩发布包
echo "📁 创建发布压缩包..."
RELEASE_ZIP="dynamic-lite-v$VERSION-release.zip"
cd release
zip -r "$RELEASE_ZIP" "v$VERSION/"
cd - > /dev/null

echo -e "${GREEN}✅ 发布包准备完成: release/$RELEASE_ZIP${NC}"

# 显示发布信息
echo ""
echo "🎉 Dynamic Lite v$VERSION 发布包已准备就绪!"
echo ""
echo "📋 发布信息:"
echo "   模组名称: $MOD_NAME"
echo "   版本: $VERSION"
echo "   Minecraft版本: $MC_VERSION"
echo "   Fabric版本: $FABRIC_VERSION+"
echo ""
echo "📁 发布文件:"
echo "   主文件: $JAR_FILE"
echo "   源码: $SOURCES_JAR"
echo "   压缩包: release/$RELEASE_ZIP"
echo ""
echo "📋 下一步:"
echo "   1. 检查 release/v$VERSION/ 中的所有文件"
echo "   2. 阅读 RELEASE_CHECKLIST.md"
echo "   3. 上传到发布平台 (Modrinth, CurseForge)"
echo "   4. 在GitHub创建Release"
echo ""
echo -e "${YELLOW}⚠️  请在发布前仔细测试所有功能!${NC}"

echo "🎊 脚本执行完成!"