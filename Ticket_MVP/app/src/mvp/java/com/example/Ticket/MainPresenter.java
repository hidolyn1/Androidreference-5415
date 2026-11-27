/*
 * 中文阅读说明：处理输入页操作，检查必填信息和业务条件，再决定提示错误或打开结果页。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.Ticket;

// 功能：处理输入页的计算、菜单和清空操作，界面本身不决定票数是否合法。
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
        // 功能：通过 View 接口读取成人票数文字，随后按 int 规则解析。
        String adultStr = view.getAdultText();
        // 功能：通过 View 接口读取儿童票数文字，随后按 int 规则解析。
        String childStr = view.getChildText();
        // 功能：缺少票数时留在输入页，提示用户填写。
        if (adultStr.isEmpty() || childStr.isEmpty()) {
            // 功能：通知页面提示必填项为空，并在后面 return 阻止继续操作。
            view.showEmptyWarning();
            // 功能：结束当前方法，阻止错误输入继续执行后面的跳转、保存或计算。
            return;
        }
        // 功能：在跳转前检查整数格式、单项范围和合计范围。
        try {
            // 功能：把票数转换为 int；调用所在的 try/catch 负责处理非法文字。
            int adult = TicketModel.parseValue(adultStr);
            // 功能：把票数转换为 int；调用所在的 try/catch 负责处理非法文字。
            int child = TicketModel.parseValue(childStr);
            // 功能：检查两类票数的单项范围及合计范围；不合法时不能进入小票计算。
            if (!TicketModel.isValid(adult, child)) {
                // 功能：通知页面提示票数格式或范围错误，输入页不执行跳转。
                view.showInvalidWarning();
                // 功能：结束当前方法，阻止错误输入继续执行后面的跳转、保存或计算。
                return;
            }
        // 功能：捕获数字转换失败，交给当前版本的错误返回或提示流程，避免直接崩溃。
        } catch (NumberFormatException error) {
            // 功能：拦住无法转换成 int 的输入，提示错误并结束本次点击处理。
            view.showInvalidWarning();
            // 功能：结束当前方法，阻止错误输入继续执行后面的跳转、保存或计算。
            return;
        }
        // 功能：要求明确选择会员或非会员，不把未选状态误当成非会员。
        String member = view.getSelectedMember();
        // 功能：检查会员文字只能是 Yes 或 No，不能将它当作数字解析。
        if (!view.isMemberSelected() || !TicketModel.isValidMember(member)) {
            // 功能：通知页面提示必须明确选择会员或非会员。
            view.showMemberWarning();
            // 功能：结束当前方法，阻止错误输入继续执行后面的跳转、保存或计算。
            return;
        }
        // 功能：只有所有检查通过后才打开小票页。
        view.openReport(adultStr, childStr, member);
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
    // 功能：清空两项票数和会员选择。
    public void onContextResetClicked() {
        // 功能：清空两项票数和会员选择，不再只清空单选按钮。
        view.setAdultText("");
        // 功能：把儿童票输入框清空，作为清空当前表单的一部分。
        view.setChildText("");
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
