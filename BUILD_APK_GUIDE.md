# 构建 APK 指南

## 方法一：使用 Android Studio（推荐）

### 步骤 1：下载项目
```bash
# 解压项目
tar -xzvf CallendarAndroid.tar.gz
cd CallendarAndroid
```

### 步骤 2：配置 Supabase
编辑 `app/src/main/java/com/example/callendar/data/SupabaseClient.kt`：
```kotlin
private const val SUPABASE_URL = "https://你的项目.supabase.co"
private const val SUPABASE_KEY = "你的anon-key"
```

### 步骤 3：Android Studio 打开
1. 打开 Android Studio
2. 选择 "Open an existing Android Studio project"
3. 选择 `CallendarAndroid` 文件夹
4. 等待 Gradle 同步完成

### 步骤 4：构建 APK
1. 菜单栏选择 `Build` → `Build Bundle(s) / APK(s)` → `Build APK(s)`
2. 等待构建完成
3. 右下角会显示 "Build Analyzer"，点击 `locate` 找到 APK 文件

### 步骤 5：安装到手机
**方式 A - ADB：**
```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

**方式 B - 直接传输：**
1. 将 APK 文件发送到手机
2. 在手机上点击安装（需要允许未知来源）

---

## 方法二：使用命令行（需要配置环境）

### 前提条件
1. 安装 JDK 17
2. 安装 Android SDK
3. 配置环境变量

### 构建步骤
```bash
# 1. 进入项目
cd CallendarAndroid

# 2. 运行构建脚本
./build-apk.sh

# 3. 安装到手机
adb install app/build/outputs/apk/debug/app-debug.apk
```

---

## 方法三：使用 GitHub Actions（自动构建）

### 步骤 1：创建 GitHub 仓库
1. 在 GitHub 创建新仓库
2. 上传项目代码

### 步骤 2：配置 Secrets
在仓库 Settings → Secrets and variables → Actions 中添加：
- `SIGNING_KEY`: Base64 编码的签名密钥（可选）

### 步骤 3：触发构建
1. 推送代码到 main 分支
2. 进入 Actions 标签页
3. 下载构建好的 APK

---

## 常见问题

### Q: Gradle 同步失败？
A: 检查网络连接，确保可以访问 Maven 仓库

### Q: 编译错误？
A: 确保使用 JDK 17，检查 Kotlin 插件版本

### Q: 安装失败？
A: 手机需要开启 "允许安装未知来源应用"

### Q: Supabase 连接失败？
A: 检查 URL 和 Key 是否正确，确保网络可以访问 Supabase

---

## 需要帮助？

如果遇到问题，请检查：
1. Android Studio 版本是否最新
2. SDK 是否完整安装
3. 网络连接是否正常
4. Supabase 配置是否正确