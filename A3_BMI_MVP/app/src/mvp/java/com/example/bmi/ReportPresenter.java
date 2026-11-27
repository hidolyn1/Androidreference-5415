/*
 * 中文阅读说明：处理结果页输入，调用业务模型计算，并通过 View 接口通知页面显示。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.bmi;

/**
 * Presenter for the report (result) screen in the MVP flavor. Computes the BMI
 * and classifies it via the shared BmiModel, then tells the View exactly what
 * to render. The View never performs math or lookup — it only draws.
 */
// 功能：处理结果页输入，调用业务模型计算，并通过 View 接口通知页面显示。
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
    public void onCreated(String heightStr, String weightStr, String ageStr, String gender) {
        // 功能：把身高、体重或年龄文字交给统一解析方法，获得数字或 null。
        Double height = BmiModel.parseValue(heightStr);
        // 功能：把身高、体重或年龄文字交给统一解析方法，获得数字或 null。
        Double weight = BmiModel.parseValue(weightStr);
        // 功能：把身高、体重或年龄文字交给统一解析方法，获得数字或 null。
        Double age = BmiModel.parseValue(ageStr);

        // 功能：按本版本的 BMI 规则检查数字；新题必须改为自己的范围和完整性规则。
        if (!BmiModel.isValid(height, weight, age)) {
            // 功能：通过 View 接口让页面显示当前处理结果或错误，不在 Presenter 中直接寻找控件。
            view.showInvalidInput();
            // 功能：结束当前方法，阻止错误输入继续执行后面的跳转、保存或计算。
            return;
        }

        // 功能：调用共享模型计算 BMI，避免页面与历史记录使用不同公式。
        double bmi = BmiModel.computeBmi(height, weight);
        // 功能：根据 BMI、年龄、性别决定结果类别，后续据此选文字和图片。
        BmiModel.Category category = BmiModel.classify(bmi, age.intValue(), gender);
        // 功能：把已经算好的结果与必要明细交给 Activity，Activity 只负责格式化和显示。
        view.showOutcome(bmi, category);
    }
}
