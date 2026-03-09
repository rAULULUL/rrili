#!/bin/bash

# Build APK Script for Callendar Android

echo "🚀 Building Callendar Android APK..."

# Check if Android SDK is installed
if [ -z "$ANDROID_SDK_ROOT" ] && [ -z "$ANDROID_HOME" ]; then
    echo "❌ Android SDK not found!"
    echo "Please install Android Studio and set ANDROID_SDK_ROOT environment variable"
    exit 1
fi

# Make gradlew executable
chmod +x gradlew

# Clean previous builds
echo "🧹 Cleaning previous builds..."
./gradlew clean

# Build debug APK
echo "🔨 Building Debug APK..."
./gradlew assembleDebug

# Check if build succeeded
if [ $? -eq 0 ]; then
    echo "✅ Build successful!"
    echo ""
    echo "📱 APK Location:"
    find app/build/outputs/apk/debug -name "*.apk" -exec ls -lh {} \;
    echo ""
    echo "🎉 You can now install the APK on your Android device:"
    echo "adb install app/build/outputs/apk/debug/app-debug.apk"
else
    echo "❌ Build failed!"
    exit 1
fi