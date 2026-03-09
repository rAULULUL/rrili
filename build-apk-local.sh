#!/bin/bash

# 这个脚本需要在本地运行，需要安装 Android SDK

echo "Building Callendar Android APK..."

# 检查环境
if ! command -v ./gradlew &> /dev/null; then
    echo "Error: gradlew not found"
    exit 1
fi

# 构建 Debug APK
echo "Building debug APK..."
./gradlew assembleDebug

if [ $? -eq 0 ]; then
    echo "✅ Build successful!"
    echo "APK location: app/build/outputs/apk/debug/app-debug.apk"
    
    # 复制到当前目录
    cp app/build/outputs/apk/debug/app-debug.apk ./Callendar-debug.apk
    echo "Copied to: ./Callendar-debug.apk"
else
    echo "❌ Build failed"
    exit 1
fi