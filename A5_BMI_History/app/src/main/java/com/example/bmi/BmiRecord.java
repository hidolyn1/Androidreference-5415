/*
 * 中文阅读说明：把一次测量的日期、录入时间、输入资料和 BMI 组合成一个数据对象。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.bmi;

// 功能：导入 Calendar，用于当前文件下面明确调用的 Calendar 类型操作；导入本身不会执行该操作。
import java.util.Calendar;
// 功能：导入 GregorianCalendar，用于当前文件下面明确调用的 GregorianCalendar 类型操作；导入本身不会执行该操作。
import java.util.GregorianCalendar;
// 功能：导入 Locale，用于决定数字、日期和语言相关的格式；导入本身不会执行该操作。
import java.util.Locale;
// 功能：导入 TimeZone，用于当前文件下面明确调用的 TimeZone 类型操作；导入本身不会执行该操作。
import java.util.TimeZone;

/** One measurement with a selected calendar date and an independent entry timestamp. */
// 功能：把一次测量的日期、录入时间、输入资料和 BMI 组合成一个数据对象。
public final class BmiRecord {
    // 功能：声明或准备 测量日期，供本组件后续读取、显示或计算使用。
    public final String date;
    // 功能：声明或准备 recordedAt，供本组件后续读取、显示或计算使用。
    public final long recordedAt;
    // 功能：声明或准备 身高，供本组件后续读取、显示或计算使用。
    public final double height;
    // 功能：声明或准备 体重，供本组件后续读取、显示或计算使用。
    public final double weight;
    // 功能：声明或准备 年龄，供本组件后续读取、显示或计算使用。
    public final int age;
    // 功能：声明或准备 性别，供本组件后续读取、显示或计算使用。
    public final String gender;
    // 功能：声明或准备 计算出的 BMI 数值，供本组件后续读取、显示或计算使用。
    public final double bmi;

    // 功能：构造并初始化此对象，保存调用者传入的页面、上下文、资料或回调，使后续方法能够使用这些依赖。
    public BmiRecord(String date, long recordedAt, double height, double weight,
                     // 功能：声明或准备 年龄，供本组件后续读取、显示或计算使用。
                     int age, String gender, double bmi) {
        // 功能：更新 测量日期，使后续操作使用这里确定的新值。
        this.date = date;
        // 功能：更新 recordedAt，使后续操作使用这里确定的新值。
        this.recordedAt = recordedAt;
        // 功能：更新 身高，使后续操作使用这里确定的新值。
        this.height = height;
        // 功能：更新 体重，使后续操作使用这里确定的新值。
        this.weight = weight;
        // 功能：更新 年龄，使后续操作使用这里确定的新值。
        this.age = age;
        // 功能：更新 性别，使后续操作使用这里确定的新值。
        this.gender = gender;
        // 功能：更新 计算出的 BMI 数值，使后续操作使用这里确定的新值。
        this.bmi = bmi;
    }

    // 功能：使用今天日期创建测量记录。
    public static BmiRecord now(double height, double weight, int age, String gender) {
        // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
        return forDate(BmiDates.today(), height, weight, age, gender);
    }

    // 功能：检查指定日期并创建带当前录入时间和 BMI 的记录。
    public static BmiRecord forDate(String date, double height, double weight, int age, String gender) {
        // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
        if (!BmiDates.isPastOrToday(date)) throw new IllegalArgumentException("Invalid measurement date");
        // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
        return new BmiRecord(date, System.currentTimeMillis(), height, weight, age, gender,
                // 功能：调用共享模型计算 BMI，避免页面与历史记录使用不同公式。
                BmiModel.computeBmi(height, weight));
    }

    /** UTC is only used for calendar-day spacing, avoiding DST and timezone shifts. */
    // 功能：把日期换算成整数天数，使图表横向距离反映真实相隔天数。
    public long getDayIndex() {
        // 功能：声明或准备 day，供本组件后续读取、显示或计算使用。
        Calendar day = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        // 功能：执行本组件的 day.clear 操作；其参数来自当前处理的数据和页面状态。
        day.clear();
        // 功能：把十进制整数文字转换成 int；格式不对或超出 int 范围会抛出异常。
        day.set(Integer.parseInt(date.substring(0, 4)),
                // 功能：把十进制整数文字转换成 int；格式不对或超出 int 范围会抛出异常。
                Integer.parseInt(date.substring(5, 7)) - 1,
                // 功能：把十进制整数文字转换成 int；格式不对或超出 int 范围会抛出异常。
                Integer.parseInt(date.substring(8, 10)));
        // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
        return day.getTimeInMillis() / 86400000L;
    }
}
