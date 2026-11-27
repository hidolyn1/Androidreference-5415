# 第五阶段 SQLite 历史与折线图

本目录是一个可以独立用 Android Studio 打开的工程。先读[版本说明](../../docs/A5_学习说明.md)，再结合源码里的中文注释阅读。

## 如何打开

选择 Android Studio 的 Open，打开本目录，而不是外层的 projects 或整个资料仓库。等待同步完成。在 Build Variants 中选择 mvpDebug；A3 残留的 mvvm / mvi 变体配置不是本目录的练习入口。

Gradle JDK 使用本机已安装且与本工程匹配的 JDK。机房指定 ms-17 时在设置中选择 ms-17。源码里的 VERSION_1_8 仍表示 Java 源码兼容级别，不必跟着改为 17。

## 文件入口

- 输入布局：app/src/main/res/layout/activity_main.xml。
- 结果布局：app/src/main/res/layout/activity_report.xml。
- MVP Java：app/src/mvp/java/com/example/bmi；共享模型：app/src/main/java/com/example/bmi。
- [全部文件与方法索引](../../docs/A5_逐文件说明.md)。

## 构建

```powershell
.\gradlew.bat :app:assembleMvpDebug
```

不用修改、上传 local.properties。它是每台电脑自己的 SDK 位置文件，由 Android Studio 创建。不要提交 build、.gradle 或 APK 缓存。

## 版本边界

本目录用于理解该阶段的原作业实现。除中文说明和移除密钥外，保留原阶段业务逻辑；已知限制列在学习说明，不把旧实现误称为全部满足新题的标准答案。
