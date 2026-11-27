/*
 * 中文阅读说明：协调历史页的加载状态、历史仓库与成功失败显示。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.bmi;

// 功能：导入 List，用于保存有序的消息或历史记录集合；导入本身不会执行该操作。
import java.util.List;

// 功能：协调历史页的加载状态、历史仓库与成功失败显示。
public final class HistoryPresenter {
    // 功能：协调历史页的加载状态、历史仓库与成功失败显示。
    public interface View {
        // 功能：在接口中约定 showLoading 能力：让历史页显示正在加载的状态；具体实现写在对应类中。
        void showLoading();
        // 功能：在接口中约定 showRecords 能力：把历史数据更新到摘要、列表和折线图；具体实现写在对应类中。
        void showRecords(List<BmiRecord> records);
        // 功能：在接口中约定 showLoadError 能力：让历史页显示加载失败和重试入口；具体实现写在对应类中。
        void showLoadError();
    }

    // 功能：声明或准备 当前页面提供的操作接口，供本组件后续读取、显示或计算使用。
    private View view;
    // 功能：声明或准备 history，供本组件后续读取、显示或计算使用。
    private final BmiHistoryStore history;

    // 功能：构造并初始化此对象，保存调用者传入的页面、上下文、资料或回调，使后续方法能够使用这些依赖。
    public HistoryPresenter(View view, BmiHistoryStore history) {
        // 功能：把构造方法收到的页面接口保存在当前对象中，后续通过 view 取输入或通知页面显示。
        this.view = view;
        // 功能：更新 history，使后续操作使用这里确定的新值。
        this.history = history;
    }

    // 功能：请求读取历史；结果通过 onSuccess 或 onError 返回。
    public void load() {
        // 功能：页面引用已解除时停止操作，避免异步结果更新已关闭或重建前的界面。
        if (view == null) return;
        // 功能：通过 View 接口让页面显示当前处理结果或错误，不在 Presenter 中直接寻找控件。
        view.showLoading();
        // 功能：请求读取历史，完成后由回调交回数据或错误。
        history.load(new BmiHistoryStore.Callback<List<BmiRecord>>() {
            // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
            @Override
            // 功能：接收异步操作成功通知，继续显示数据或执行页面跳转。
            public void onSuccess(List<BmiRecord> records) {
                // 功能：通过 View 接口让页面显示当前处理结果或错误，不在 Presenter 中直接寻找控件。
                if (view != null) view.showRecords(records);
            }

            // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
            @Override
            // 功能：接收异步存储失败通知并让页面显示错误。
            public void onError() {
                // 功能：通过 View 接口让页面显示当前处理结果或错误，不在 Presenter 中直接寻找控件。
                if (view != null) view.showLoadError();
            }
        });
    }

    // 功能：解除对旧页面的引用，避免异步结果更新已关闭的界面。
    public void detach() { view = null; }
}
