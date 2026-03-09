# Docker 构建 APK

## 前提条件
- 安装 Docker

## 构建步骤

### 1. 进入项目目录
```bash
cd CallendarAndroid-final
```

### 2. 使用 Docker 构建
```bash
docker build -t callendar-builder .
```

### 3. 提取 APK
```bash
docker create --name extract callendar-builder
docker cp extract:/app/Callendar-debug.apk ./Callendar-debug.apk
docker rm extract
```

### 4. 安装到手机
```bash
adb install Callendar-debug.apk
```

---

## 或者使用在线构建服务

### 使用 GitHub Actions
代码已推送到 GitHub，Actions 会自动构建：
https://github.com/rAULULUL/rrili/actions

### 使用 Bitrise (免费)
1. 注册 https://bitrise.io
2. 添加 GitHub 仓库
3. 自动构建 APK

### 使用 App Center (免费)
1. 注册 https://appcenter.ms
2. 连接 GitHub 仓库
3. 自动构建并分发 APK