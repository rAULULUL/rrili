# 使用 Android 构建环境的 Docker 镜像构建 APK

FROM mingc/android-build-box:latest

WORKDIR /app

# 复制项目文件
COPY . .

# 构建 Debug APK
RUN ./gradlew assembleDebug

# 输出 APK
RUN cp app/build/outputs/apk/debug/app-debug.apk /app/Callendar-debug.apk