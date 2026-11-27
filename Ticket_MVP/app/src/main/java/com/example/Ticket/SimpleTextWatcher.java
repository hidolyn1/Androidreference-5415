/*
 * 中文阅读说明：将文字监听的三个回调简化为一个可实现的操作；当前 MVP 主要使用按钮计算，不必强行使用它。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.Ticket;

// 功能：导入 Editable，用于当前文件下面明确调用的 Editable 类型操作；导入本身不会执行该操作。
import android.text.Editable;
// 功能：导入 TextWatcher，用于当前文件下面明确调用的 TextWatcher 类型操作；导入本身不会执行该操作。
import android.text.TextWatcher;

/**
 * Minimal {@link TextWatcher} that exposes just the changed text, so the MVVM
 * View can forward each keystroke to the ViewModel without implementing the
 * full three-method interface.
 */
public abstract class SimpleTextWatcher implements TextWatcher {

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：实现 将文字监听的三个回调简化为一个可实现的操作；当前 MVP 主要使用按钮计算，不必强行使用它 所需的 beforeTextChanged 操作；调用方必须与其参数、返回类型保持一致。
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        // no-op
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：实现 将文字监听的三个回调简化为一个可实现的操作；当前 MVP 主要使用按钮计算，不必强行使用它 所需的 onTextChanged 操作；调用方必须与其参数、返回类型保持一致。
    public void onTextChanged(CharSequence s, int start, int before, int count) {
        // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
        if (s != null) {
            // 功能：执行本组件的 onTextChanged 操作；其参数来自当前处理的数据和页面状态。
            onTextChanged(s.toString());
        }
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：实现 将文字监听的三个回调简化为一个可实现的操作；当前 MVP 主要使用按钮计算，不必强行使用它 所需的 afterTextChanged 操作；调用方必须与其参数、返回类型保持一致。
    public void afterTextChanged(Editable s) {
        // no-op
    }

    // 功能：执行本组件的 public abstract void onTextChanged 操作；其参数来自当前处理的数据和页面状态。
    public abstract void onTextChanged(String text);
}
