/*
 * 中文阅读说明：保留旧工程的提示数据结构；当前购票流程没有调用此类，可作为清理旧功能的例子。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.Ticket;


// 功能：保留旧工程的提示数据结构；当前购票流程没有调用此类，可作为清理旧功能的例子。
public final class TicketViewHints {

    // 功能：声明或准备 stringRes，供本组件后续读取、显示或计算使用。
    public final int stringRes;
    // 功能：声明或准备 drawableRes，供本组件后续读取、显示或计算使用。
    public final int drawableRes;
    // 功能：声明或准备 isWarning，供本组件后续读取、显示或计算使用。
    public final boolean isWarning;

    // 功能：构造并初始化此对象，保存调用者传入的页面、上下文、资料或回调，使后续方法能够使用这些依赖。
    private TicketViewHints(int stringRes, int drawableRes, boolean isWarning) {
        // 功能：更新 stringRes，使后续操作使用这里确定的新值。
        this.stringRes = stringRes;
        // 功能：更新 drawableRes，使后续操作使用这里确定的新值。
        this.drawableRes = drawableRes;
        // 功能：更新 isWarning，使后续操作使用这里确定的新值。
        this.isWarning = isWarning;
    }

}
