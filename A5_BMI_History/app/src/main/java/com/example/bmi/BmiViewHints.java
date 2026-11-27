/*
 * 中文阅读说明：把 BMI 类别映射为字符串资源、图片资源和是否显示警告样式。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.bmi;

/**
 * Shared presentation hints for a {@link BmiModel.Category}: which localized
 * advice string, which bot drawable, and whether it is a "warning" that should
 * be styled in bold/red. Framework-free — returns resource/drawable ids so it
 * can be reused by all three flavors without importing any widget classes.
 */
// 功能：把 BMI 类别映射为字符串资源、图片资源和是否显示警告样式。
public final class BmiViewHints {

    // 功能：声明或准备 stringRes，供本组件后续读取、显示或计算使用。
    public final int stringRes;
    // 功能：声明或准备 drawableRes，供本组件后续读取、显示或计算使用。
    public final int drawableRes;
    // 功能：声明或准备 isWarning，供本组件后续读取、显示或计算使用。
    public final boolean isWarning;

    // 功能：构造并初始化此对象，保存调用者传入的页面、上下文、资料或回调，使后续方法能够使用这些依赖。
    private BmiViewHints(int stringRes, int drawableRes, boolean isWarning) {
        // 功能：更新 stringRes，使后续操作使用这里确定的新值。
        this.stringRes = stringRes;
        // 功能：更新 drawableRes，使后续操作使用这里确定的新值。
        this.drawableRes = drawableRes;
        // 功能：更新 isWarning，使后续操作使用这里确定的新值。
        this.isWarning = isWarning;
    }

    // 功能：按分类选择提示字符串、机器人图片和警告标记。
    public static BmiViewHints forCategory(BmiModel.Category category) {
        // 功能：执行本组件的 switch 操作；其参数来自当前处理的数据和页面状态。
        switch (category) {
            // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
            case ADULT_OBESE:
                // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
                return new BmiViewHints(R.string.adult_obese, R.drawable.bot_fat, true);
            // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
            case ADULT_OVER:
                // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
                return new BmiViewHints(R.string.adult_overweight, R.drawable.bot_fat, false);
            // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
            case ADULT_NORMAL:
                // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
                return new BmiViewHints(R.string.adult_normal, R.drawable.bot_fit, false);
            // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
            case ADULT_UNDER:
                // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
                return new BmiViewHints(R.string.adult_underweight, R.drawable.bot_thin, false);

            // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
            case CHILD_SEVERE_UNDER:
                // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
                return new BmiViewHints(R.string.child_severe_underweight, R.drawable.bot_thin, true);
            // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
            case CHILD_UNDER:
                // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
                return new BmiViewHints(R.string.child_underweight, R.drawable.bot_thin, false);
            // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
            case CHILD_NORMAL:
                // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
                return new BmiViewHints(R.string.child_normal, R.drawable.bot_fit, false);
            // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
            case CHILD_OVER:
                // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
                return new BmiViewHints(R.string.child_overweight, R.drawable.bot_fat, false);
            // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
            case CHILD_SEVERE_OVER:
            default:
                // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
                return new BmiViewHints(R.string.child_severe_overweight, R.drawable.bot_fat, true);
        }
    }
}
