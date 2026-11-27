# Ticket MVP 修复内容与修改方法

## 业务规则与数据类型

成人每张 45 元，儿童每张 25 元；会员总价九折。成人、儿童票数必须是 0～20 的整数，合计 1～20。票数变量与模型参数使用 int；金额使用 double，再通过格式资源显示两位小数。会员继续使用 Yes / No 文字，不能进行数字解析。

## int 解析为什么配合 try catch

TicketModel.parseValue 返回 int。它先用 [0-9]+ 检查至少一个十进制数字，再调用 Integer.parseInt；因此 1.0、1.5、负号、字母和科学记数形式都会被拒绝。int 不能为 null，因此非法文字通过 NumberFormatException 表示失败。MainPresenter 在 try 中解析 int adult、int child，再调用 isValid；catch 提示输入错误并 return。ReportPresenter 对 Intent 参数再检查一次，阻止缺失或错误参数产生空白结果页。模型与两个调用者必须一起改，不能把返回类型改成 int 后仍写 return null。

## 修复字符串判断

会员应按内容比较：Yes.equals(member)。member == Yes 只是在判断是否同一个对象，同样的 Yes 文字从 Intent 或新对象传来时可能比较失败。ReportPresenter 直接保留 memberStr，不能使用 parseValue("Yes")，否则它根本不是票数。

## 把校验放在跳转前

MainPresenter 先读票数文字，检查空输入，再解析整数、检查两项及合计范围，最后检查会员选中状态；只有通过全部检查才调用 openReport。这样非法输入留在输入页，不会先跳到结果页才显示不出金额。

## Contract 到结果显示

MvpMainContract 增加 showInvalidWarning，由 MainActivity 实现。MvpReportContract 的 showOutcome 同时接收成人票数、儿童票数、会员文字和金额。ReportPresenter 提供这些值，ReportActivity 分别填 adultTV、childTV、memberTV、totalTV。只改变接口声明而不改实现和调用，会产生方法签名不匹配。

## XML 修复

全局替换破坏的 android:adult、android:viewportAdult、android:layout_child 已恢复为系统的 height、viewportHeight、layout_weight，随后两套输入布局统一成可滚动的 ConstraintLayout，不再需要旧横屏图片布局的 weight。Android 固定属性不能改成业务名称。

成人、儿童输入都使用 number 键盘，不是 numberDecimal。Java 仍然检查格式，键盘类型不是业务验证。横竖屏提供相同的输入与结果 ID；删除了旧年龄控件和 BMI 分类提示。结果页使用可滚动布局，在较矮的横屏也能查看明细。

## 菜单和默认输入

保留原来的说明与退出菜单。原 BMI 图片已移除，长按菜单注册到计算按钮；长按可显示说明或清空。清空处理现在同时清两项票数和会员选择，而不只是取消单选。原 SharedPreferences 功能仍保留：成功进入小票前保存资料，重新进入应用时恢复；旋转页面时优先使用系统恢复的当前输入。

## 中文与英文

两份 strings 使用相同 key，内容均改为购票业务。report_adult_value / report_child_value 的 %1$d 用来放整数；report_member_value 的 %1$s 用来放文字；report_total_value 的 %1$.2f 用来放两位小数金额。占位格式与 Java 传入类型必须匹配。

## 自测表

| 成人 | 儿童 | 会员 | 预期 |
| --- | --- | --- | --- |
| 2 | 1 | 否 | 115.00 |
| 2 | 1 | 是 | 103.50 |
| 0 | 2 | 是 | 45.00 |
| 20 | 0 | 否 | 900.00 |
| 0 | 0 | 任意 | 输入页提示错误，不跳转 |
| 12 | 9 | 任意 | 合计超限，提示错误 |
| 1.5 | 1 | 任意 | 不是整数，提示错误 |

TicketModelTest 用已知价格与边界验证这些行为。它不依赖网络或数据库。


## 实际运行截图

以下为本轮修改后程序在模拟器运行的截图，不是界面设计示意图。

![输入成人 2 张 儿童 1 张 会员](images/ticket-main.png)

![完整购票小票](images/ticket-receipt.png)

![横屏购票小票](images/ticket-receipt-land.png)
