# Ticket 购票练习修正版 逐文件功能与修改说明

先看学习说明，再按此索引定位源码。文件链接打开中文注释版本；行号是注释后的行号。

## app/build.gradle

[打开源码](../projects/Ticket_MVP/app/build.gradle)。共 78 行，其中 24 处中文功能说明。

这是构建支持配置。业务改题通常不需要升级插件或 SDK；namespace、applicationId、应用名和 Java 源码兼容级别分别核对。

## app/src/androidTest/java/com/example/Ticket/ExampleInstrumentedTest.java

[打开源码](../projects/Ticket_MVP/app/src/androidTest/java/com/example/Ticket/ExampleInstrumentedTest.java)。共 43 行，其中 12 处中文功能说明。

功能：验证本工程计算、页面、日期或存储行为的测试代码。

主要方法与阅读入口：
- [useAppContext](../projects/Ticket_MVP/app/src/androidTest/java/com/example/Ticket/ExampleInstrumentedTest.java#L36)：实现 当前组件 所需的 useAppContext 操作；调用方必须与其参数、返回类型保持一致。

改题时：先检查本文件接收与返回的类型，再搜索其类名和方法名的所有调用点；保留当前功能才保留相关接口和依赖。

## app/src/main/AndroidManifest.xml

[打开源码](../projects/Ticket_MVP/app/src/main/AndroidManifest.xml)。共 65 行，其中 8 处中文功能说明。

改题时：注册新增或改名的 Activity，入口保留 MAIN / LAUNCHER。删除页面或网络功能后核对注册与权限，主题名必须仍有定义。

## app/src/main/java/com/example/Ticket/SimpleTextWatcher.java

[打开源码](../projects/Ticket_MVP/app/src/main/java/com/example/Ticket/SimpleTextWatcher.java)。共 48 行，其中 12 处中文功能说明。

功能：将文字监听的三个回调简化为一个可实现的操作；当前 MVP 主要使用按钮计算，不必强行使用它。

主要方法与阅读入口：
- [beforeTextChanged](../projects/Ticket_MVP/app/src/main/java/com/example/Ticket/SimpleTextWatcher.java#L24)：实现 将文字监听的三个回调简化为一个可实现的操作；当前 MVP 主要使用按钮计算，不必强行使用它 所需的 beforeTextChanged 操作；调用方必须与其参数、返回类型保持一致。
- [onTextChanged](../projects/Ticket_MVP/app/src/main/java/com/example/Ticket/SimpleTextWatcher.java#L31)：实现 将文字监听的三个回调简化为一个可实现的操作；当前 MVP 主要使用按钮计算，不必强行使用它 所需的 onTextChanged 操作；调用方必须与其参数、返回类型保持一致。
- [afterTextChanged](../projects/Ticket_MVP/app/src/main/java/com/example/Ticket/SimpleTextWatcher.java#L42)：实现 将文字监听的三个回调简化为一个可实现的操作；当前 MVP 主要使用按钮计算，不必强行使用它 所需的 afterTextChanged 操作；调用方必须与其参数、返回类型保持一致。

改题时：先检查本文件接收与返回的类型，再搜索其类名和方法名的所有调用点；保留当前功能才保留相关接口和依赖。

## app/src/main/java/com/example/Ticket/TicketModel.java

[打开源码](../projects/Ticket_MVP/app/src/main/java/com/example/Ticket/TicketModel.java)。共 59 行，其中 20 处中文功能说明。

功能：用 int 表示两类票数，检查票数范围，并按票价和会员状态计算金额。

主要方法与阅读入口：
- [TicketModel](../projects/Ticket_MVP/app/src/main/java/com/example/Ticket/TicketModel.java#L17)：构造并初始化此对象，保存调用者传入的页面、上下文、资料或回调，使后续方法能够使用这些依赖。
- [parseValue](../projects/Ticket_MVP/app/src/main/java/com/example/Ticket/TicketModel.java#L21)：把票数文字转换为 int，非整数或超大数字抛出 NumberFormatException。
- [isValid](../projects/Ticket_MVP/app/src/main/java/com/example/Ticket/TicketModel.java#L32)：检查每类票数为 0～20、合计为 1～20。
- [isValidMember](../projects/Ticket_MVP/app/src/main/java/com/example/Ticket/TicketModel.java#L42)：确认会员状态为 Yes 或 No。
- [Total](../projects/Ticket_MVP/app/src/main/java/com/example/Ticket/TicketModel.java#L48)：计算成人票和儿童票合计；会员将总金额乘以 0.9，结果仍用 double 表示金额。

改题时：替换范围、公式和分类规则，检查多个字段之间的约束。返回类型变化后同时修改所有调用者；不要把“能够解析成数字”等同于“符合业务规则”。

## app/src/main/java/com/example/Ticket/TicketViewHints.java

[打开源码](../projects/Ticket_MVP/app/src/main/java/com/example/Ticket/TicketViewHints.java)。共 30 行，其中 9 处中文功能说明。

功能：保留旧工程的提示数据结构；当前购票流程没有调用此类，可作为清理旧功能的例子。

主要方法与阅读入口：
- [TicketViewHints](../projects/Ticket_MVP/app/src/main/java/com/example/Ticket/TicketViewHints.java#L21)：构造并初始化此对象，保存调用者传入的页面、上下文、资料或回调，使后续方法能够使用这些依赖。

改题时：先检查本文件接收与返回的类型，再搜索其类名和方法名的所有调用点；保留当前功能才保留相关接口和依赖。

## app/src/main/res/drawable/ic_launcher_background.xml

[打开源码](../projects/Ticket_MVP/app/src/main/res/drawable/ic_launcher_background.xml)。共 339 行，其中 34 处中文功能说明。

本文件主要定义外观、系统资源或菜单。保留样式时可以复用；改名称或删除时先搜索其他 XML 和 Java 的引用。图形宽高与路径属性不属于业务字段。

## app/src/main/res/drawable-v24/ic_launcher_foreground.xml

[打开源码](../projects/Ticket_MVP/app/src/main/res/drawable-v24/ic_launcher_foreground.xml)。共 62 行，其中 10 处中文功能说明。

本文件主要定义外观、系统资源或菜单。保留样式时可以复用；改名称或删除时先搜索其他 XML 和 Java 的引用。图形宽高与路径属性不属于业务字段。

## app/src/main/res/layout/activity_main.xml

[打开源码](../projects/Ticket_MVP/app/src/main/res/layout/activity_main.xml)。共 228 行，其中 17 处中文功能说明。

改题时：先找控件 ID，再看它的文字和输入类型，最后看约束目标。默认与横屏同名布局中的 Java 必需 ID 要相同。每个元素前已经列出属性用途，固定 Android 属性名不可全局替换。

## app/src/main/res/layout/activity_report.xml

[打开源码](../projects/Ticket_MVP/app/src/main/res/layout/activity_report.xml)。共 79 行，其中 9 处中文功能说明。

改题时：先找控件 ID，再看它的文字和输入类型，最后看约束目标。默认与横屏同名布局中的 Java 必需 ID 要相同。每个元素前已经列出属性用途，固定 Android 属性名不可全局替换。

## app/src/main/res/layout-land/activity_main.xml

[打开源码](../projects/Ticket_MVP/app/src/main/res/layout-land/activity_main.xml)。共 228 行，其中 17 处中文功能说明。

改题时：先找控件 ID，再看它的文字和输入类型，最后看约束目标。默认与横屏同名布局中的 Java 必需 ID 要相同。每个元素前已经列出属性用途，固定 Android 属性名不可全局替换。

## app/src/main/res/layout-land/activity_report.xml

[打开源码](../projects/Ticket_MVP/app/src/main/res/layout-land/activity_report.xml)。共 79 行，其中 9 处中文功能说明。

改题时：先找控件 ID，再看它的文字和输入类型，最后看约束目标。默认与横屏同名布局中的 Java 必需 ID 要相同。每个元素前已经列出属性用途，固定 Android 属性名不可全局替换。

## app/src/main/res/menu/menu_context.xml

[打开源码](../projects/Ticket_MVP/app/src/main/res/menu/menu_context.xml)。共 19 行，其中 3 处中文功能说明。

本文件主要定义外观、系统资源或菜单。保留样式时可以复用；改名称或删除时先搜索其他 XML 和 Java 的引用。图形宽高与路径属性不属于业务字段。

## app/src/main/res/menu/menu_options.xml

[打开源码](../projects/Ticket_MVP/app/src/main/res/menu/menu_options.xml)。共 25 行，其中 3 处中文功能说明。

本文件主要定义外观、系统资源或菜单。保留样式时可以复用；改名称或删除时先搜索其他 XML 和 Java 的引用。图形宽高与路径属性不属于业务字段。

## app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml

[打开源码](../projects/Ticket_MVP/app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml)。共 11 行，其中 3 处中文功能说明。

本文件主要定义外观、系统资源或菜单。保留样式时可以复用；改名称或删除时先搜索其他 XML 和 Java 的引用。图形宽高与路径属性不属于业务字段。

## app/src/main/res/mipmap-anydpi-v26/ic_launcher_round.xml

[打开源码](../projects/Ticket_MVP/app/src/main/res/mipmap-anydpi-v26/ic_launcher_round.xml)。共 11 行，其中 3 处中文功能说明。

本文件主要定义外观、系统资源或菜单。保留样式时可以复用；改名称或删除时先搜索其他 XML 和 Java 的引用。图形宽高与路径属性不属于业务字段。

## app/src/main/res/values/colors.xml

[打开源码](../projects/Ticket_MVP/app/src/main/res/values/colors.xml)。共 25 行，其中 8 处中文功能说明。

本文件主要定义外观、系统资源或菜单。保留样式时可以复用；改名称或删除时先搜索其他 XML 和 Java 的引用。图形宽高与路径属性不属于业务字段。

## app/src/main/res/values/strings.xml

[打开源码](../projects/Ticket_MVP/app/src/main/res/values/strings.xml)。共 77 行，其中 26 处中文功能说明。

改题时：修改文字内容与资源引用，默认与中文保持对应；%d、%s、%.2f 等占位格式与 Java 传入类型一致。只换 key 不会自动翻译旧文字。

## app/src/main/res/values/themes.xml

[打开源码](../projects/Ticket_MVP/app/src/main/res/values/themes.xml)。共 35 行，其中 9 处中文功能说明。

本文件主要定义外观、系统资源或菜单。保留样式时可以复用；改名称或删除时先搜索其他 XML 和 Java 的引用。图形宽高与路径属性不属于业务字段。

## app/src/main/res/values-night/themes.xml

[打开源码](../projects/Ticket_MVP/app/src/main/res/values-night/themes.xml)。共 35 行，其中 9 处中文功能说明。

本文件主要定义外观、系统资源或菜单。保留样式时可以复用；改名称或删除时先搜索其他 XML 和 Java 的引用。图形宽高与路径属性不属于业务字段。

## app/src/main/res/values-zh/strings.xml

[打开源码](../projects/Ticket_MVP/app/src/main/res/values-zh/strings.xml)。共 77 行，其中 26 处中文功能说明。

改题时：修改文字内容与资源引用，默认与中文保持对应；%d、%s、%.2f 等占位格式与 Java 传入类型一致。只换 key 不会自动翻译旧文字。

## app/src/main/res/xml/backup_rules.xml

[打开源码](../projects/Ticket_MVP/app/src/main/res/xml/backup_rules.xml)。共 14 行，其中 1 处中文功能说明。

本文件主要定义外观、系统资源或菜单。保留样式时可以复用；改名称或删除时先搜索其他 XML 和 Java 的引用。图形宽高与路径属性不属于业务字段。

## app/src/main/res/xml/data_extraction_rules.xml

[打开源码](../projects/Ticket_MVP/app/src/main/res/xml/data_extraction_rules.xml)。共 21 行，其中 2 处中文功能说明。

本文件主要定义外观、系统资源或菜单。保留样式时可以复用；改名称或删除时先搜索其他 XML 和 Java 的引用。图形宽高与路径属性不属于业务字段。

## app/src/mvp/java/com/example/Ticket/MainActivity.java

[打开源码](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainActivity.java)。共 333 行，其中 138 处中文功能说明。

功能：显示输入页面，绑定控件、读取文字、处理页面菜单、保存默认输入并执行页面跳转。

主要方法与阅读入口：
- [onCreate](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainActivity.java#L58)：创建页面时加载 XML、绑定控件和设置点击事件；数据库类中则建立数据表。
- [onCreateOptionsMenu](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainActivity.java#L90)：把选项菜单 XML 加载到右上角菜单。
- [onOptionsItemSelected](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainActivity.java#L100)：根据被选中的菜单 ID 调用说明、退出或历史入口。
- [onCreateContextMenu](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainActivity.java#L121)：为已注册的控件加载长按菜单。
- [onContextItemSelected](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainActivity.java#L131)：按长按菜单 ID 转发说明或清空操作。
- [getAdultText](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainActivity.java#L152)：读取 Adult 对应输入框中的文字并去除首尾空格。
- [getChildText](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainActivity.java#L160)：读取 Child 对应输入框中的文字并去除首尾空格。
- [isMemberSelected](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainActivity.java#L168)：检查会员单选组是否选中一项。
- [getSelectedMember](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainActivity.java#L176)：返回 Yes 或 No；未选择时返回空文字。
- [showEmptyWarning](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainActivity.java#L186)：提示必填输入不能为空。
- [showMemberWarning](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainActivity.java#L194)：提示用户明确选择会员或非会员。
- [showInvalidWarning](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainActivity.java#L202)：提示用户票数格式或范围不符合要求。
- [showAbout](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainActivity.java#L210)：显示应用说明弹窗，内容来自字符串资源。
- [showExit](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainActivity.java#L226)：结束当前输入页面。
- [setAdultText](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainActivity.java#L234)：将传入文字写回 Adult 对应输入框。
- [setChildText](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainActivity.java#L242)：将传入文字写回 Child 对应输入框。
- [selectYes](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainActivity.java#L250)：选中名称对应的单选按钮，恢复之前保存的选择。
- [selectNo](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainActivity.java#L258)：选中名称对应的单选按钮，恢复之前保存的选择。
- [clearSelection](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainActivity.java#L266)：取消会员单选组的选中项。
- [openReport](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainActivity.java#L274)：保存本阶段需要记住的输入，把字段放进 Intent，再打开结果页。
- [onStart](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainActivity.java#L292)：输入页开始可见时恢复默认输入；本版本的恢复标记决定是否重复恢复。
- [loadPreferences](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainActivity.java#L305)：从 SharedPreferences 读回上次保存的输入并填到页面。
- [savePreferences](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainActivity.java#L321)：把当前输入按键值写入 SharedPreferences，供下次进入页面恢复。

改题时：核对所有 findViewById 与两套布局；取值方法与 Contract 一致；发送参数和结果页读取一致；删除旧控件后同步删绑定、监听、保存恢复。

## app/src/mvp/java/com/example/Ticket/MainPresenter.java

[打开源码](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainPresenter.java)。共 111 行，其中 43 处中文功能说明。

功能：处理输入页操作，检查必填信息和业务条件，再决定提示错误或打开结果页。

主要方法与阅读入口：
- [MainPresenter](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainPresenter.java#L15)：构造并初始化此对象，保存调用者传入的页面、上下文、资料或回调，使后续方法能够使用这些依赖。
- [onReportClicked](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainPresenter.java#L23)：处理计算按钮；按本版本检查输入并决定提示或跳转。
- [onAboutClicked](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainPresenter.java#L71)：把说明操作交给页面的 showAbout 方法。
- [onExitClicked](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainPresenter.java#L79)：通知页面结束当前 Activity。
- [onContextWikiClicked](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainPresenter.java#L87)：沿用原作业实现，打开应用说明；不是发起网络百科查询。
- [onContextResetClicked](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainPresenter.java#L95)：清空两项票数和会员选择。
- [onLoad](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MainPresenter.java#L107)：实现 处理输入页操作，检查必填信息和业务条件，再决定提示错误或打开结果页 所需的 onLoad 操作；调用方必须与其参数、返回类型保持一致。

改题时：先检查本文件接收与返回的类型，再搜索其类名和方法名的所有调用点；保留当前功能才保留相关接口和依赖。

## app/src/mvp/java/com/example/Ticket/MvpMainContract.java

[打开源码](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MvpMainContract.java)。共 63 行，其中 25 处中文功能说明。

功能：声明输入页与输入处理器之间允许调用的方法，保证双方方法名称和参数一致。

主要方法与阅读入口：

修改本文件时，先列出改变的方法签名，再逐个更新实现类和调用者。接口只声明能力，不在这里绑定 EditText 或实现计算。

## app/src/mvp/java/com/example/Ticket/MvpReportContract.java

[打开源码](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/MvpReportContract.java)。共 24 行，其中 7 处中文功能说明。

功能：声明结果页能显示的数据及结果处理器接收的参数。

主要方法与阅读入口：

修改本文件时，先列出改变的方法签名，再逐个更新实现类和调用者。接口只声明能力，不在这里绑定 EditText 或实现计算。

## app/src/mvp/java/com/example/Ticket/ReportActivity.java

[打开源码](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/ReportActivity.java)。共 78 行，其中 32 处中文功能说明。

功能：接收输入页面传来的数据，并把本次计算结果显示到文字、图片等控件。

主要方法与阅读入口：
- [onCreate](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/ReportActivity.java#L26)：创建页面时加载 XML、绑定控件和设置点击事件；数据库类中则建立数据表。
- [showOutcome](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/ReportActivity.java#L50)：填入成人票、儿童票、会员明细与两位小数金额。
- [showInvalidInput](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/ReportActivity.java#L68)：接收到非法参数时显示错误或占位内容，不将其当成有效结果。

改题时：先核对收到的 key 和类型，再检查结果方法是否拿到足够字段；每个结果控件都需要填入实际数据。删除分类图片时删除相应绑定和资源映射调用。

## app/src/mvp/java/com/example/Ticket/ReportPresenter.java

[打开源码](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/ReportPresenter.java)。共 49 行，其中 18 处中文功能说明。

功能：处理结果页输入，调用业务模型计算，并通过 View 接口通知页面显示。

主要方法与阅读入口：
- [ReportPresenter](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/ReportPresenter.java#L15)：构造并初始化此对象，保存调用者传入的页面、上下文、资料或回调，使后续方法能够使用这些依赖。
- [onCreated](../projects/Ticket_MVP/app/src/mvp/java/com/example/Ticket/ReportPresenter.java#L23)：实现 处理结果页输入，调用业务模型计算，并通过 View 接口通知页面显示 所需的 onCreated 操作；调用方必须与其参数、返回类型保持一致。

改题时：先检查本文件接收与返回的类型，再搜索其类名和方法名的所有调用点；保留当前功能才保留相关接口和依赖。

## app/src/test/java/com/example/Ticket/ExampleUnitTest.java

[打开源码](../projects/Ticket_MVP/app/src/test/java/com/example/Ticket/ExampleUnitTest.java)。共 28 行，其中 6 处中文功能说明。

功能：验证本工程计算、页面、日期或存储行为的测试代码。

主要方法与阅读入口：
- [addition_isCorrect](../projects/Ticket_MVP/app/src/test/java/com/example/Ticket/ExampleUnitTest.java#L24)：实现 当前组件 所需的 addition_isCorrect 操作；调用方必须与其参数、返回类型保持一致。

改题时：先检查本文件接收与返回的类型，再搜索其类名和方法名的所有调用点；保留当前功能才保留相关接口和依赖。

## app/src/test/java/com/example/Ticket/TicketModelTest.java

[打开源码](../projects/Ticket_MVP/app/src/test/java/com/example/Ticket/TicketModelTest.java)。共 62 行，其中 23 处中文功能说明。

功能：验证本工程计算、页面、日期或存储行为的测试代码。

主要方法与阅读入口：
- [calculatesExpectedPrices](../projects/Ticket_MVP/app/src/test/java/com/example/Ticket/TicketModelTest.java#L17)：验证此场景的实际结果符合测试断言；修改业务时要同步检查预期值。
- [acceptsBoundaryCountsAndRejectsBadTotals](../projects/Ticket_MVP/app/src/test/java/com/example/Ticket/TicketModelTest.java#L29)：验证此场景的实际结果符合测试断言；修改业务时要同步检查预期值。
- [rejectsNonIntegerText](../projects/Ticket_MVP/app/src/test/java/com/example/Ticket/TicketModelTest.java#L43)：验证此场景的实际结果符合测试断言；修改业务时要同步检查预期值。
- [rejectsUnknownMember](../projects/Ticket_MVP/app/src/test/java/com/example/Ticket/TicketModelTest.java#L56)：验证此场景的实际结果符合测试断言；修改业务时要同步检查预期值。

改题时：先检查本文件接收与返回的类型，再搜索其类名和方法名的所有调用点；保留当前功能才保留相关接口和依赖。

## build.gradle

[打开源码](../projects/Ticket_MVP/build.gradle)。共 9 行，其中 3 处中文功能说明。

这是构建支持配置。业务改题通常不需要升级插件或 SDK；namespace、applicationId、应用名和 Java 源码兼容级别分别核对。

## gradle/wrapper/gradle-wrapper.properties

[打开源码](../projects/Ticket_MVP/gradle/wrapper/gradle-wrapper.properties)。共 6 行，其中 0 处中文功能说明。

这是构建支持配置。业务改题通常不需要升级插件或 SDK；namespace、applicationId、应用名和 Java 源码兼容级别分别核对。

## gradle.properties

[打开源码](../projects/Ticket_MVP/gradle.properties)。共 21 行，其中 0 处中文功能说明。

这是构建支持配置。业务改题通常不需要升级插件或 SDK；namespace、applicationId、应用名和 Java 源码兼容级别分别核对。

## settings.gradle

[打开源码](../projects/Ticket_MVP/settings.gradle)。共 26 行，其中 9 处中文功能说明。

这是构建支持配置。业务改题通常不需要升级插件或 SDK；namespace、applicationId、应用名和 Java 源码兼容级别分别核对。
