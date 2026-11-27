/*
 * 中文阅读说明：测试当前工程功能与行为。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.bmi;

// 功能：导入 Test，用于标记可以运行的 JUnit 测试方法；导入本身不会执行该操作。
import org.junit.Test;
// 功能：导入 SimpleDateFormat，用于当前文件下面明确调用的 SimpleDateFormat 类型操作；导入本身不会执行该操作。
import java.text.SimpleDateFormat;
// 功能：导入 Date，用于当前文件下面明确调用的 Date 类型操作；导入本身不会执行该操作。
import java.util.Date;
// 功能：导入 Locale，用于决定数字、日期和语言相关的格式；导入本身不会执行该操作。
import java.util.Locale;
// 功能：导入 *，用于当前文件下面明确调用的 * 类型操作；导入本身不会执行该操作。
import static org.junit.Assert.*;

// 功能：定义当前组件的类型与可调用操作。
public class BmiRecordTest {
    // 功能：实现 当前组件 所需的 record 操作；调用方必须与其参数、返回类型保持一致。
    private BmiRecord record(String day) {
        // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
        return new BmiRecord(day, 0, 170, 65, 22, BmiModel.MALE, 22.49);
    }

    // 功能：实现 当前组件 所需的 chartSpacingHandlesMissingDaysAndLeapYear 操作；调用方必须与其参数、返回类型保持一致。
    @Test public void chartSpacingHandlesMissingDaysAndLeapYear() {
        // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
        assertEquals(3, record("2024-03-02").getDayIndex() - record("2024-02-28").getDayIndex());
        // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
        assertEquals(1, record("2027-01-01").getDayIndex() - record("2026-12-31").getDayIndex());
    }

    // 功能：实现 当前组件 所需的 measurementUsesLocalDateAndStoresOriginalValues 操作；调用方必须与其参数、返回类型保持一致。
    @Test public void measurementUsesLocalDateAndStoresOriginalValues() {
        // 功能：声明或准备 一条测量记录，供本组件后续读取、显示或计算使用。
        BmiRecord record = BmiRecord.now(170, 65, 22, BmiModel.FEMALE);
        // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
        assertEquals(new SimpleDateFormat("yyyy-MM-dd", Locale.US)
                // 功能：继续上一行的配置、判断或数据组合；这些参数与上一行共同实现同一项操作。
                .format(new Date(record.recordedAt)), record.date);
        // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
        assertEquals(22.491349, record.bmi, .000001);
        // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
        assertEquals(65, record.weight, 0);
    }
}
