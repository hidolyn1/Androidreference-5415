/*
 * 中文阅读说明：生成日期、严格检查日期格式，并判断日期是否允许作为测量日期。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.bmi;

// 功能：导入 ParsePosition，用于当前文件下面明确调用的 ParsePosition 类型操作；导入本身不会执行该操作。
import java.text.ParsePosition;
// 功能：导入 SimpleDateFormat，用于当前文件下面明确调用的 SimpleDateFormat 类型操作；导入本身不会执行该操作。
import java.text.SimpleDateFormat;
// 功能：导入 Date，用于当前文件下面明确调用的 Date 类型操作；导入本身不会执行该操作。
import java.util.Date;
// 功能：导入 Locale，用于决定数字、日期和语言相关的格式；导入本身不会执行该操作。
import java.util.Locale;

/** Calendar dates are stored independently of the time the user enters a result. */
// 功能：生成日期、严格检查日期格式，并判断日期是否允许作为测量日期。
public final class BmiDates {
    // 功能：构造并初始化此对象，保存调用者传入的页面、上下文、资料或回调，使后续方法能够使用这些依赖。
    private BmiDates() { }

    // 功能：返回今天的标准日期文字。
    public static String today() {
        // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
        return new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
    }

    // 功能：将年、月、日转成 yyyy-MM-dd 日期文字。
    public static String format(int year, int zeroBasedMonth, int day) {
        // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
        return String.format(Locale.US, "%04d-%02d-%02d", year, zeroBasedMonth + 1, day);
    }

    // 功能：按本版本 BMI 规则检查输入；并非其他应用可以直接照搬的规则。
    public static boolean isValid(String date) {
        // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
        if (date == null || !date.matches("[0-9]{4}-[0-9]{2}-[0-9]{2}")) return false;
        // 功能：声明或准备 format，供本组件后续读取、显示或计算使用。
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        // 功能：执行本组件的 format.setLenient 操作；其参数来自当前处理的数据和页面状态。
        format.setLenient(false);
        // 功能：声明或准备 position，供本组件后续读取、显示或计算使用。
        ParsePosition position = new ParsePosition(0);
        // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
        return format.parse(date, position) != null && position.getIndex() == date.length();
    }

    // 功能：确认日期格式有效且不晚于今天。
    public static boolean isPastOrToday(String date) {
        // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
        return isValid(date) && date.compareTo(today()) <= 0;
    }
}
