/*
 * 中文阅读说明：声明输入页与输入处理器之间允许调用的方法，保证双方方法名称和参数一致。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.bmi;

/**
 * MVP contract for the main (input) screen. The View is the Activity, the
 * Presenter owns all business logic and navigation decisions, and the View
 * only renders whatever the Presenter tells it to.
 */
// 功能：声明输入页与输入处理器之间允许调用的方法，保证双方方法名称和参数一致。
public interface MvpMainContract {

    // 功能：声明页面必须实现的取值和显示能力，Presenter 通过这些方法与 Activity 配合。
    interface View {
        // 功能：在接口中约定 getHeightText 能力：读取 Height 对应输入框中的文字并去除首尾空格；具体实现写在对应类中。
        String getHeightText();
        // 功能：在接口中约定 getWeightText 能力：读取 Weight 对应输入框中的文字并去除首尾空格；具体实现写在对应类中。
        String getWeightText();
        // 功能：在接口中约定 getAgeText 能力：读取 Age 对应输入框中的文字并去除首尾空格；具体实现写在对应类中。
        String getAgeText();
        // 功能：在接口中约定 getRecordDate 能力：读取已保存的资料字段或当前日期，供界面恢复与保存使用；具体实现写在对应类中。
        String getRecordDate();
        // 功能：在接口中约定 isGenderSelected 能力：检查性别单选组是否选中一项；具体实现写在对应类中。
        boolean isGenderSelected();
        // 功能：在接口中约定 getSelectedGender 能力：按当前选中的单选按钮返回性别标记；具体实现写在对应类中。
        String getSelectedGender(); // "Male" or "Female"

        // 功能：在接口中约定 showEmptyWarning 能力：提示必填输入不能为空；具体实现写在对应类中。
        void showEmptyWarning();
        // 功能：在接口中约定 showGenderWarning 能力：提示用户选择性别；具体实现写在对应类中。
        void showGenderWarning();
        // 功能：在接口中约定 showInvalidWarning 能力：提示用户更正不合法的测量输入；具体实现写在对应类中。
        void showInvalidWarning();
        // 功能：在接口中约定 showDateWarning 能力：提示选择今天或过去的有效日期；具体实现写在对应类中。
        void showDateWarning();
        // 功能：在接口中约定 showSaving 能力：保存期间禁用按钮并更新提示文字，结束时恢复按钮；具体实现写在对应类中。
        void showSaving(boolean saving);
        // 功能：在接口中约定 showSaveError 能力：提示历史记录保存失败；具体实现写在对应类中。
        void showSaveError();
        // 功能：在接口中约定 showAbout 能力：显示应用说明弹窗，内容来自字符串资源；具体实现写在对应类中。
        void showAbout();
        // 功能：在接口中约定 showExit 能力：结束当前输入页面；具体实现写在对应类中。
        void showExit();

        // 功能：在接口中约定 setHeightText 能力：将传入文字写回 Height 对应输入框；具体实现写在对应类中。
        void setHeightText(String h);
        // 功能：在接口中约定 setWeightText 能力：将传入文字写回 Weight 对应输入框；具体实现写在对应类中。
        void setWeightText(String w);
        // 功能：在接口中约定 setAgeText 能力：将传入文字写回 Age 对应输入框；具体实现写在对应类中。
        void setAgeText(String a);
        // 功能：在接口中约定 setRecordDate 能力：检查并更新当前测量日期及其页面文字；具体实现写在对应类中。
        void setRecordDate(String date);
        // 功能：在接口中约定 selectMale 能力：选中名称对应的单选按钮，恢复之前保存的选择；具体实现写在对应类中。
        void selectMale();
        // 功能：在接口中约定 selectFemale 能力：选中名称对应的单选按钮，恢复之前保存的选择；具体实现写在对应类中。
        void selectFemale();
        // 功能：在接口中约定 clearSelection 能力：取消性别单选组的选中项；具体实现写在对应类中。
        void clearSelection();

        // 功能：在接口中约定 openReport 能力：保存本阶段需要记住的输入，把字段放进 Intent，再打开结果页；具体实现写在对应类中。
        void openReport(String heightStr, String weightStr, String ageStr, String gender, String date);
    }

    // 功能：声明页面可以交给处理器执行的用户操作入口。
    interface Presenter {
        // 功能：在接口中约定 onReportClicked 能力：读取输入并检查后决定是否跳转；本阶段还需先保存历史；具体实现写在对应类中。
        void onReportClicked();
        // 功能：在接口中约定 onAboutClicked 能力：把说明操作交给页面的 showAbout 方法；具体实现写在对应类中。
        void onAboutClicked();
        // 功能：在接口中约定 onExitClicked 能力：通知页面结束当前 Activity；具体实现写在对应类中。
        void onExitClicked();
        // 功能：在接口中约定 onContextWikiClicked 能力：沿用原作业实现，打开应用说明；不是发起网络百科查询；具体实现写在对应类中。
        void onContextWikiClicked();
        // 功能：在接口中约定 onContextResetClicked 能力：清空测量输入、性别选择并恢复今天日期；具体实现写在对应类中。
        void onContextResetClicked();
        // 功能：在接口中约定 onLoad 能力：实现 声明输入页与输入处理器之间允许调用的方法，保证双方方法名称和参数一致 所需的 onLoad 操作；调用方必须与其参数、返回类型保持一致；具体实现写在对应类中。
        void onLoad();
    }
}
