/*
 * 中文阅读说明：声明输入页与输入处理器之间允许调用的方法，保证双方方法名称和参数一致。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.Ticket;

// 功能：约定输入页面能提供的数据、提示和跳转，以及处理器支持的操作。
public interface MvpMainContract {
    // 功能：声明页面必须实现的取值和显示能力，Presenter 通过这些方法与 Activity 配合。
    interface View {
        // 功能：提供两项票数与会员选择，供 Presenter 检查。
        String getAdultText();
        // 功能：在接口中约定 getChildText 能力：读取 Child 对应输入框中的文字并去除首尾空格；具体实现写在对应类中。
        String getChildText();
        // 功能：在接口中约定 isMemberSelected 能力：检查会员单选组是否选中一项；具体实现写在对应类中。
        boolean isMemberSelected();
        // 功能：在接口中约定 getSelectedMember 能力：返回 Yes 或 No；未选择时返回空文字；具体实现写在对应类中。
        String getSelectedMember();

        // 功能：分别提示空输入、未选择会员状态，以及票数不合法。
        void showEmptyWarning();
        // 功能：在接口中约定 showMemberWarning 能力：提示用户明确选择会员或非会员；具体实现写在对应类中。
        void showMemberWarning();
        // 功能：在接口中约定 showInvalidWarning 能力：提示用户票数格式或范围不符合要求；具体实现写在对应类中。
        void showInvalidWarning();
        // 功能：在接口中约定 showAbout 能力：显示应用说明弹窗，内容来自字符串资源；具体实现写在对应类中。
        void showAbout();
        // 功能：在接口中约定 showExit 能力：结束当前输入页面；具体实现写在对应类中。
        void showExit();

        // 功能：恢复或清空输入内容。
        void setAdultText(String a);
        // 功能：在接口中约定 setChildText 能力：将传入文字写回 Child 对应输入框；具体实现写在对应类中。
        void setChildText(String c);
        // 功能：在接口中约定 selectYes 能力：选中名称对应的单选按钮，恢复之前保存的选择；具体实现写在对应类中。
        void selectYes();
        // 功能：在接口中约定 selectNo 能力：选中名称对应的单选按钮，恢复之前保存的选择；具体实现写在对应类中。
        void selectNo();
        // 功能：在接口中约定 clearSelection 能力：取消会员单选组的选中项；具体实现写在对应类中。
        void clearSelection();

        // 功能：输入全部合法后，把两项票数和会员状态传给小票页。
        void openReport(String adultStr, String childStr, String member);
    }

    // 功能：声明页面可以交给处理器执行的用户操作入口。
    interface Presenter {
        // 功能：在接口中约定 onReportClicked 能力：处理计算按钮；按本版本检查输入并决定提示或跳转；具体实现写在对应类中。
        void onReportClicked();
        // 功能：在接口中约定 onAboutClicked 能力：把说明操作交给页面的 showAbout 方法；具体实现写在对应类中。
        void onAboutClicked();
        // 功能：在接口中约定 onExitClicked 能力：通知页面结束当前 Activity；具体实现写在对应类中。
        void onExitClicked();
        // 功能：在接口中约定 onContextWikiClicked 能力：沿用原作业实现，打开应用说明；不是发起网络百科查询；具体实现写在对应类中。
        void onContextWikiClicked();
        // 功能：在接口中约定 onContextResetClicked 能力：清空两项票数和会员选择；具体实现写在对应类中。
        void onContextResetClicked();
        // 功能：在接口中约定 onLoad 能力：实现 声明输入页与输入处理器之间允许调用的方法，保证双方方法名称和参数一致 所需的 onLoad 操作；调用方必须与其参数、返回类型保持一致；具体实现写在对应类中。
        void onLoad();
    }
}
