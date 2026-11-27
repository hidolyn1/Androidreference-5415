# 上传 GitHub 与使用参考资料

## 仓库结构

将包含根 README.md、docs、projects 和 .gitignore 的这一层作为仓库根目录。五个 projects 子目录是独立 Android 工程；阅读 GitHub 时先看根 README，实际运行时打开某一个工程目录。

## 上传前检查

此资料包已排除 build、.gradle、.idea、local.properties、APK、运行日志和真实 API 密钥。保留 gradlew、gradlew.bat、gradle/wrapper/gradle-wrapper.jar 及 wrapper properties，这些是别人构建项目需要的文件，不是应删的缓存。

A4、A5 的 AI 示例为空密钥并直接提示；不要为了让截图显示 AI 回答而把自己的密钥补回并提交。只添加 .gitignore 不能移除已经进入 Git 历史的秘密；如果自己以后误提交了真实凭据，需要撤销凭据并清理历史，而不只是删除当前文件。

## 使用 GitHub Desktop

打开 GitHub Desktop，选择 File → Add local repository。若提示尚无 Git 仓库，选择创建仓库，并将实际根目录设置为本资料所在目录，避免额外套一层导致 README 不在根目录。检查 Changes 列表，应主要是 README、docs、projects 中的源码和构建支持文件，不应出现 build 或本机 SDK 路径。

填写首次提交说明，例如“整理 Android 作业与中文功能注释”，Commit 后再选择 Publish repository。是否公开由自己选择。此处只准备资料，不会自动替你创建或发布远程仓库。

## 使用命令行

在仓库根目录运行：

```text
git init
git add .
git status
git commit -m "Add annotated Android reference projects"
```

先看 git status，确认忽略规则生效。再按自己的 GitHub 仓库地址添加 remote 并 push；没有具体账户和仓库地址时，不把示例地址当成真实目的地。

## 怎样维护

以后每修复一个问题，在对应学习说明中记录触发条件、修改位置和验证结果。不要把 AI 的网络学习功能混进 A2、A3，也不要把一个项目的 R 或 Model 类随意复制到另一个包。新增练习程序时使用新的 projects 子目录，保留已有阶段的用途。
