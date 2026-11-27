/*
 * 中文阅读说明：声明结果页能显示的数据及结果处理器接收的参数。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.Ticket;

// 功能：约定小票页必须显示的三项明细、总金额和无效参数提示。
public interface MvpReportContract {
    // 功能：声明页面必须实现的取值和显示能力，Presenter 通过这些方法与 Activity 配合。
    interface View {
        // 功能：在接口中约定 showOutcome 能力：填入成人票、儿童票、会员明细与两位小数金额；具体实现写在对应类中。
        void showOutcome(int adult, int child, String member, double ticket);
        // 功能：在接口中约定 showInvalidInput 能力：接收到非法参数时显示错误或占位内容，不将其当成有效结果；具体实现写在对应类中。
        void showInvalidInput();
    }

    // 功能：声明页面可以交给处理器执行的用户操作入口。
    interface Presenter {
        // 功能：在接口中约定 onCreated 能力：实现 声明结果页能显示的数据及结果处理器接收的参数 所需的 onCreated 操作；调用方必须与其参数、返回类型保持一致；具体实现写在对应类中。
        void onCreated(String adultStr, String childStr, String member);
    }
}
