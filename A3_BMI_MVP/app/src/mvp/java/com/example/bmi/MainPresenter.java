/*
 * 中文阅读说明：处理输入页操作，检查必填信息和业务条件，再决定提示错误或打开结果页。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.bmi;

/**
 * Presenter for the main (input) screen in the MVP flavor. Owns all business
 * logic: validation, decision to navigate, and context-menu actions. The View
 * only renders; it never decides what happens next.
 */
// 功能：处理输入页操作，检查必填信息和业务条件，再决定提示错误或打开结果页。
public class MainPresenter implements MvpMainContract.Presenter {

    // 功能：声明或准备 当前页面提供的操作接口，供本组件后续读取、显示或计算使用。
    private final MvpMainContract.View view;

    // 功能：构造并初始化此对象，保存调用者传入的页面、上下文、资料或回调，使后续方法能够使用这些依赖。
    public MainPresenter(MvpMainContract.View view) {
        // 功能：把构造方法收到的页面接口保存在当前对象中，后续通过 view 取输入或通知页面显示。
        this.view = view;
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：处理计算按钮；按本版本检查输入并决定提示或跳转。
    public void onReportClicked() {
        // 功能：通过 View 接口读取身高文字，Presenter 不直接访问 EditText。
        String heightStr = view.getHeightText();
        // 功能：通过 View 接口读取体重文字，Presenter 不直接访问 EditText。
        String weightStr = view.getWeightText();
        // 功能：通过 View 接口读取年龄文字，稍后检查是否为有效年龄。
        String ageStr = view.getAgeText();

        // 功能：检查输入或集合是否为空；此处空值分支与后面的提示、返回共同阻止无效操作。
        if (heightStr.isEmpty() || weightStr.isEmpty() || ageStr.isEmpty()) {
            // 功能：通知页面提示必填项为空，并在后面 return 阻止继续操作。
            view.showEmptyWarning();
            // 功能：结束当前方法，阻止错误输入继续执行后面的跳转、保存或计算。
            return;
        }

        // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
        if (!view.isGenderSelected()) {
            // 功能：通过 View 接口让页面显示当前处理结果或错误，不在 Presenter 中直接寻找控件。
            view.showGenderWarning();
            // 功能：结束当前方法，阻止错误输入继续执行后面的跳转、保存或计算。
            return;
        }

        // 功能：声明或准备 性别，供本组件后续读取、显示或计算使用。
        String gender = view.getSelectedGender();
        // 功能：输入检查通过后请求页面打开结果；历史阶段还要求保存成功。
        view.openReport(heightStr, weightStr, ageStr, gender);
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：把说明操作交给页面的 showAbout 方法。
    public void onAboutClicked() {
        // 功能：调用 Activity 实现的说明弹窗，多个入口可以复用这一个显示方法。
        view.showAbout();
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：通知页面结束当前 Activity。
    public void onExitClicked() {
        // 功能：通知 Activity 结束当前页面，Presenter 不直接操作 Android 窗口。
        view.showExit();
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：沿用原作业实现，打开应用说明；不是发起网络百科查询。
    public void onContextWikiClicked() {
        // 功能：调用 Activity 实现的说明弹窗，多个入口可以复用这一个显示方法。
        view.showAbout();
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：沿用此阶段原实现，只取消性别选择，并未清空所有文字输入。
    public void onContextResetClicked() {
        // 功能：要求页面取消单选项；文字输入框需要另外调用各自的清空方法。
        view.clearSelection();
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：实现 处理输入页操作，检查必填信息和业务条件，再决定提示错误或打开结果页 所需的 onLoad 操作；调用方必须与其参数、返回类型保持一致。
    public void onLoad() {
        // 功能：要求页面取消单选项；文字输入框需要另外调用各自的清空方法。
        view.clearSelection();
    }
}
