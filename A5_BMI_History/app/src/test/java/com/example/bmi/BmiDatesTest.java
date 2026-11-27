/*
 * 中文阅读说明：测试当前工程功能与行为。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.bmi;

// 功能：导入 Test，用于标记可以运行的 JUnit 测试方法；导入本身不会执行该操作。
import org.junit.Test;
// 功能：导入 *，用于当前文件下面明确调用的 * 类型操作；导入本身不会执行该操作。
import static org.junit.Assert.*;

// 功能：定义当前组件的类型与可调用操作。
public class BmiDatesTest {
    // 功能：实现 当前组件 所需的 acceptsTodayAndPastLeapDay 操作；调用方必须与其参数、返回类型保持一致。
    @Test public void acceptsTodayAndPastLeapDay() {
        // 功能：检查这一业务场景确实满足预期条件。
        assertTrue(BmiDates.isPastOrToday(BmiDates.today()));
        // 功能：检查这一业务场景确实满足预期条件。
        assertTrue(BmiDates.isPastOrToday("2024-02-29"));
        // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
        assertEquals("2024-02-29", BmiDates.format(2024, 1, 29));
    }

    // 功能：实现 当前组件 所需的 rejectsInvalidAndFutureDates 操作；调用方必须与其参数、返回类型保持一致。
    @Test public void rejectsInvalidAndFutureDates() {
        // 功能：逐个处理这里的记录、刻度或测试样例，完成下方循环操作。
        for (String value : new String[]{null, "", "2025-02-29", "2024-02-30", "2024-13-01",
                "2024-1-01", "2024-01-01 extra", "0000-01-01", "9999-01-01"}) {
            // 功能：检查非法输入或不应发生的状态没有被错误接受。
            assertFalse(String.valueOf(value), BmiDates.isPastOrToday(value));
        }
    }

    // 功能：实现 当前组件 所需的 backdatedRecordKeepsSelectedDayAndCurrentEntryTime 操作；调用方必须与其参数、返回类型保持一致。
    @Test public void backdatedRecordKeepsSelectedDayAndCurrentEntryTime() {
        // 功能：声明或准备 before，供本组件后续读取、显示或计算使用。
        long before = System.currentTimeMillis();
        // 功能：把选定日期和当前输入整理成要保存的一条记录。
        BmiRecord record = BmiRecord.forDate("2024-02-29", 170, 65, 25, BmiModel.MALE);
        // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
        assertEquals("2024-02-29", record.date);
        // 功能：检查这一业务场景确实满足预期条件。
        assertTrue(record.recordedAt >= before);
        // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
        assertEquals(22.491349, record.bmi, .000001);
    }
}
