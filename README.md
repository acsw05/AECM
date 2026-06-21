# BasicApp

一个最小的 Android 示例应用（Kotlin + View），功能：
- 输入姓名
- 点击按钮显示 Toast 并跳转到第二个页面显示姓名
- 第二页有返回按钮

构建与运行：
1. 在 Android Studio 中打开该项目（或把文件复制到新建项目中）。
2. 使用 Android Studio Run（或在项目根目录运行）:
   ./gradlew assembleDebug
   安装到设备/模拟器：
   adb install -r app/build/outputs/apk/debug/app-debug.apk

注意：如果需要在命令行构建，请确保本机安装了 JDK 和 Android SDK，并设置 ANDROID_HOME/ANDROID_SDK_ROOT。
