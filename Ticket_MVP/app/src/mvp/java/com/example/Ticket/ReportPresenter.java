/*
 * 中文阅读说明：处理结果页输入，调用业务模型计算，并通过 View 接口通知页面显示。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.Ticket;

// 功能：接收传入参数，再次检查后计算，并将完整小票资料交给页面。
public class ReportPresenter implements MvpReportContract.Presenter {
    // 功能：声明或准备 当前页面提供的操作接口，供本组件后续读取、显示或计算使用。
    private final MvpReportContract.View view;

    // 功能：构造并初始化此对象，保存调用者传入的页面、上下文、资料或回调，使后续方法能够使用这些依赖。
    public ReportPresenter(MvpReportContract.View view) {
        // 功能：把构造方法收到的页面接口保存在当前对象中，后续通过 view 取输入或通知页面显示。
        this.view = view;
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：实现 处理结果页输入，调用业务模型计算，并通过 View 接口通知页面显示 所需的 onCreated 操作；调用方必须与其参数、返回类型保持一致。
    public void onCreated(String adultStr, String childStr, String memberStr) {
        // 功能：会员是 Yes / No 文字，直接保留，不能交给数字解析方法。
        String member = memberStr;
        // 功能：划定可能失败的操作及其错误处理范围，确保当前流程能正确结束或恢复。
        try {
            // 功能：把票数转换为 int；调用所在的 try/catch 负责处理非法文字。
            int adult = TicketModel.parseValue(adultStr);
            // 功能：把票数转换为 int；调用所在的 try/catch 负责处理非法文字。
            int child = TicketModel.parseValue(childStr);
            // 功能：防止缺失或错误的 Intent 参数让结果页显示错误金额或崩溃。
            if (!TicketModel.isValid(adult, child) || !TicketModel.isValidMember(member)) {
                // 功能：通过 View 接口让页面显示当前处理结果或错误，不在 Presenter 中直接寻找控件。
                view.showInvalidInput();
                // 功能：结束当前方法，阻止错误输入继续执行后面的跳转、保存或计算。
                return;
            }
            // 功能：根据两类整数票数和会员文字得到金额；金额与票数使用不同的数据类型。
            double total = TicketModel.Total(adult, child, member);
            // 功能：把已经算好的结果与必要明细交给 Activity，Activity 只负责格式化和显示。
            view.showOutcome(adult, child, member, total);
        // 功能：捕获数字转换失败，交给当前版本的错误返回或提示流程，避免直接崩溃。
        } catch (NumberFormatException error) {
            // 功能：通过 View 接口让页面显示当前处理结果或错误，不在 Presenter 中直接寻找控件。
            view.showInvalidInput();
        }
    }
}
