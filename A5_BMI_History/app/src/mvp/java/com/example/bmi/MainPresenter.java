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
    private MvpMainContract.View view;
    // 功能：声明或准备 history，供本组件后续读取、显示或计算使用。
    private final BmiHistoryStore history;
    // 功能：声明或准备 防止重复提交的保存状态，供本组件后续读取、显示或计算使用。
    private boolean saving;

    // 功能：构造并初始化此对象，保存调用者传入的页面、上下文、资料或回调，使后续方法能够使用这些依赖。
    public MainPresenter(MvpMainContract.View view, BmiHistoryStore history) {
        // 功能：把构造方法收到的页面接口保存在当前对象中，后续通过 view 取输入或通知页面显示。
        this.view = view;
        // 功能：更新 history，使后续操作使用这里确定的新值。
        this.history = history;
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：读取输入并检查后决定是否跳转；本阶段还需先保存历史。
    public void onReportClicked() {
        // 功能：页面引用已解除时停止操作，避免异步结果更新已关闭或重建前的界面。
        if (saving || view == null) return;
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

        // 功能：把身高、体重或年龄文字交给统一解析方法，获得数字或 null。
        Double height = BmiModel.parseValue(heightStr);
        // 功能：把身高、体重或年龄文字交给统一解析方法，获得数字或 null。
        Double weight = BmiModel.parseValue(weightStr);
        // 功能：把身高、体重或年龄文字交给统一解析方法，获得数字或 null。
        Double age = BmiModel.parseValue(ageStr);
        // 功能：按本版本的 BMI 规则检查数字；新题必须改为自己的范围和完整性规则。
        if (!BmiModel.isValid(height, weight, age)) {
            // 功能：通知页面提示票数格式或范围错误，输入页不执行跳转。
            view.showInvalidWarning();
            // 功能：结束当前方法，阻止错误输入继续执行后面的跳转、保存或计算。
            return;
        }

        // 功能：声明或准备 性别，供本组件后续读取、显示或计算使用。
        String gender = view.getSelectedGender();
        // 功能：声明或准备 测量日期，供本组件后续读取、显示或计算使用。
        String date = view.getRecordDate();
        // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
        if (!BmiDates.isPastOrToday(date)) {
            // 功能：通过 View 接口让页面显示当前处理结果或错误，不在 Presenter 中直接寻找控件。
            view.showDateWarning();
            // 功能：结束当前方法，阻止错误输入继续执行后面的跳转、保存或计算。
            return;
        }
        // 功能：把选定日期和当前输入整理成要保存的一条记录。
        BmiRecord record = BmiRecord.forDate(date, height, weight, age.intValue(), gender);
        // 功能：更新 防止重复提交的保存状态，使后续操作使用这里确定的新值。
        saving = true;
        // 功能：通过 View 接口让页面显示当前处理结果或错误，不在 Presenter 中直接寻找控件。
        view.showSaving(true);
        // 功能：提交保存历史的异步任务，成功后才能继续当前保存流程。
        history.save(record, new BmiHistoryStore.Callback<Void>() {
            // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
            @Override
            // 功能：接收异步操作成功通知，继续显示数据或执行页面跳转。
            public void onSuccess(Void result) {
                // 功能：更新 防止重复提交的保存状态，使后续操作使用这里确定的新值。
                saving = false;
                // 功能：页面引用已解除时停止操作，避免异步结果更新已关闭或重建前的界面。
                if (view == null) return;
                // 功能：通过 View 接口让页面显示当前处理结果或错误，不在 Presenter 中直接寻找控件。
                view.showSaving(false);
                // 功能：输入检查通过后请求页面打开结果；历史阶段还要求保存成功。
                view.openReport(heightStr, weightStr, ageStr, gender, date);
            }

            // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
            @Override
            // 功能：接收异步存储失败通知并让页面显示错误。
            public void onError() {
                // 功能：更新 防止重复提交的保存状态，使后续操作使用这里确定的新值。
                saving = false;
                // 功能：页面引用已解除时停止操作，避免异步结果更新已关闭或重建前的界面。
                if (view == null) return;
                // 功能：通过 View 接口让页面显示当前处理结果或错误，不在 Presenter 中直接寻找控件。
                view.showSaving(false);
                // 功能：通过 View 接口让页面显示当前处理结果或错误，不在 Presenter 中直接寻找控件。
                view.showSaveError();
            }
        });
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
    // 功能：清空测量输入、性别选择并恢复今天日期。
    public void onContextResetClicked() {
        // 功能：执行本组件的 view.setHeightText 操作；其参数来自当前处理的数据和页面状态。
        view.setHeightText("");
        // 功能：执行本组件的 view.setWeightText 操作；其参数来自当前处理的数据和页面状态。
        view.setWeightText("");
        // 功能：执行本组件的 view.setAgeText 操作；其参数来自当前处理的数据和页面状态。
        view.setAgeText("");
        // 功能：执行本组件的 view.setRecordDate 操作；其参数来自当前处理的数据和页面状态。
        view.setRecordDate(BmiDates.today());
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

    // 功能：解除对旧页面的引用，避免异步结果更新已关闭的界面。
    public void detach() {
        // 功能：更新 当前页面提供的操作接口，使后续操作使用这里确定的新值。
        view = null;
    }
}
