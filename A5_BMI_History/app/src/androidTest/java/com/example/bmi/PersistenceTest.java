/*
 * 中文阅读说明：测试当前工程功能与行为。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.bmi;

// 功能：导入 Context，用于访问应用资源、偏好文件或数据库所需的上下文；导入本身不会执行该操作。
import android.content.Context;
// 功能：导入 SharedPreferences，用于按 key 保存少量输入或默认选项；导入本身不会执行该操作。
import android.content.SharedPreferences;
// 功能：导入 AndroidJUnit4，用于当前文件下面明确调用的 AndroidJUnit4 类型操作；导入本身不会执行该操作。
import androidx.test.ext.junit.runners.AndroidJUnit4;
// 功能：导入 InstrumentationRegistry，用于当前文件下面明确调用的 InstrumentationRegistry 类型操作；导入本身不会执行该操作。
import androidx.test.platform.app.InstrumentationRegistry;
// 功能：导入 Test，用于标记可以运行的 JUnit 测试方法；导入本身不会执行该操作。
import org.junit.Test;
// 功能：导入 RunWith，用于当前文件下面明确调用的 RunWith 类型操作；导入本身不会执行该操作。
import org.junit.runner.RunWith;
// 功能：导入 List，用于保存有序的消息或历史记录集合；导入本身不会执行该操作。
import java.util.List;
// 功能：导入 UUID，用于当前文件下面明确调用的 UUID 类型操作；导入本身不会执行该操作。
import java.util.UUID;
// 功能：导入 Calendar，用于当前文件下面明确调用的 Calendar 类型操作；导入本身不会执行该操作。
import java.util.Calendar;
// 功能：导入 *，用于当前文件下面明确调用的 * 类型操作；导入本身不会执行该操作。
import static org.junit.Assert.*;

// 功能：执行本组件的 @RunWith 操作；其参数来自当前处理的数据和页面状态。
@RunWith(AndroidJUnit4.class)
// 功能：定义当前组件的类型与可调用操作。
public class PersistenceTest {
    // 功能：实现 当前组件 所需的 supportsBackfillingAnEntireMonthAndReplacingOnePastDay 操作；调用方必须与其参数、返回类型保持一致。
    @Test public void supportsBackfillingAnEntireMonthAndReplacingOnePastDay() {
        // 功能：声明或准备 context，供本组件后续读取、显示或计算使用。
        Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        // 功能：声明或准备 name，供本组件后续读取、显示或计算使用。
        String name = "month-test-" + UUID.randomUUID() + ".db";
        // 功能：声明或准备 db，供本组件后续读取、显示或计算使用。
        BmiHistoryDatabase db = new BmiHistoryDatabase(context, name);
        // 功能：声明或准备 month，供本组件后续读取、显示或计算使用。
        Calendar month = Calendar.getInstance();
        // 功能：执行本组件的 month.set 操作；其参数来自当前处理的数据和页面状态。
        month.set(Calendar.DAY_OF_MONTH, 1);
        // 功能：执行本组件的 month.add 操作；其参数来自当前处理的数据和页面状态。
        month.add(Calendar.MONTH, -1);
        // 功能：声明或准备 year，供本组件后续读取、显示或计算使用。
        int year = month.get(Calendar.YEAR), monthIndex = month.get(Calendar.MONTH);
        // 功能：声明或准备 days，供本组件后续读取、显示或计算使用。
        int days = month.getActualMaximum(Calendar.DAY_OF_MONTH);
        // 功能：划定可能失败的操作及其错误处理范围，确保当前流程能正确结束或恢复。
        try {
            // 功能：逐个处理这里的记录、刻度或测试样例，完成下方循环操作。
            for (int day = days; day >= 1; day--) {
                // 功能：把选定日期和当前输入整理成要保存的一条记录。
                db.save(BmiRecord.forDate(BmiDates.format(year, monthIndex, day),
                        170, 70 - day * .1, 25, BmiModel.MALE));
            }
            // 功能：声明或准备 replacedDate，供本组件后续读取、显示或计算使用。
            String replacedDate = BmiDates.format(year, monthIndex, 15);
            // 功能：把选定日期和当前输入整理成要保存的一条记录。
            db.save(BmiRecord.forDate(replacedDate, 170, 65, 25, BmiModel.MALE));
            // 功能：执行本组件的 db.close 操作；其参数来自当前处理的数据和页面状态。
            db.close();
            // 功能：更新 db，使后续操作使用这里确定的新值。
            db = new BmiHistoryDatabase(context, name);
            // 功能：声明或准备 历史记录列表，供本组件后续读取、显示或计算使用。
            List<BmiRecord> records = db.getAll();
            // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
            assertEquals(days, records.size());
            // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
            assertEquals(BmiDates.format(year, monthIndex, 1), records.get(0).date);
            // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
            assertEquals(BmiDates.format(year, monthIndex, days), records.get(days - 1).date);
            // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
            assertEquals(replacedDate, records.get(14).date);
            // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
            assertEquals(65, records.get(14).weight, 0);
            // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
            assertEquals(days - 1, records.get(days - 1).getDayIndex() - records.get(0).getDayIndex());
        } finally {
            // 功能：执行本组件的 db.close 操作；其参数来自当前处理的数据和页面状态。
            db.close();
            // 功能：执行本组件的 context.deleteDatabase 操作；其参数来自当前处理的数据和页面状态。
            context.deleteDatabase(name);
        }
    }

    // 功能：实现 当前组件 所需的 sqliteKeepsLatestPerDayAndSurvivesReopenInDateOrder 操作；调用方必须与其参数、返回类型保持一致。
    @Test public void sqliteKeepsLatestPerDayAndSurvivesReopenInDateOrder() {
        // 功能：声明或准备 context，供本组件后续读取、显示或计算使用。
        Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        // 功能：声明或准备 name，供本组件后续读取、显示或计算使用。
        String name = "history-test-" + UUID.randomUUID() + ".db";
        // 功能：声明或准备 db，供本组件后续读取、显示或计算使用。
        BmiHistoryDatabase db = new BmiHistoryDatabase(context, name);
        // 功能：划定可能失败的操作及其错误处理范围，确保当前流程能正确结束或恢复。
        try {
            // 功能：执行本组件的 db.save 操作；其参数来自当前处理的数据和页面状态。
            db.save(new BmiRecord("2026-11-16", 100, 170, 70, 22, BmiModel.MALE, 24.22));
            // 功能：执行本组件的 db.save 操作；其参数来自当前处理的数据和页面状态。
            db.save(new BmiRecord("2026-11-14", 90, 170, 72, 22, BmiModel.MALE, 24.91));
            // 功能：执行本组件的 db.save 操作；其参数来自当前处理的数据和页面状态。
            db.save(new BmiRecord("2026-11-16", 200, 170, 65, 22, BmiModel.FEMALE, 22.49));
            // 功能：执行本组件的 db.close 操作；其参数来自当前处理的数据和页面状态。
            db.close();
            // 功能：更新 db，使后续操作使用这里确定的新值。
            db = new BmiHistoryDatabase(context, name);
            // 功能：声明或准备 历史记录列表，供本组件后续读取、显示或计算使用。
            List<BmiRecord> records = db.getAll();
            // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
            assertEquals(2, records.size());
            // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
            assertEquals("2026-11-14", records.get(0).date);
            // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
            assertEquals("2026-11-16", records.get(1).date);
            // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
            assertEquals(22.49, records.get(1).bmi, 0);
            // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
            assertEquals(65, records.get(1).weight, 0);
            // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
            assertEquals(BmiModel.FEMALE, records.get(1).gender);
            // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
            assertEquals(200, records.get(1).recordedAt);
        } finally {
            // 功能：执行本组件的 db.close 操作；其参数来自当前处理的数据和页面状态。
            db.close();
            // 功能：执行本组件的 context.deleteDatabase 操作；其参数来自当前处理的数据和页面状态。
            context.deleteDatabase(name);
        }
    }

    // 功能：实现 当前组件 所需的 profileRestoresHeightAgeGenderAndSupportsClearing 操作；调用方必须与其参数、返回类型保持一致。
    @Test public void profileRestoresHeightAgeGenderAndSupportsClearing() {
        // 功能：声明或准备 context，供本组件后续读取、显示或计算使用。
        Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        // 功能：打开应用私有的键值资料文件；这不是保存多条历史记录的 SQLite 表。
        SharedPreferences prefs = context.getSharedPreferences("profile-test-" + UUID.randomUUID(), 0);
        // 功能：划定可能失败的操作及其错误处理范围，确保当前流程能正确结束或恢复。
        try {
            // 功能：声明或准备 profile，供本组件后续读取、显示或计算使用。
            ProfilePreferences profile = new ProfilePreferences(prefs);
            // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
            assertEquals("", profile.getHeight());
            // 功能：执行本组件的 profile.save 操作；其参数来自当前处理的数据和页面状态。
            profile.save("170.5", "22", BmiModel.FEMALE);
            // 功能：声明或准备 reopened，供本组件后续读取、显示或计算使用。
            ProfilePreferences reopened = new ProfilePreferences(prefs);
            // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
            assertEquals("170.5", reopened.getHeight());
            // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
            assertEquals("22", reopened.getAge());
            // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
            assertEquals(BmiModel.FEMALE, reopened.getGender());
            // 功能：检查非法输入或不应发生的状态没有被错误接受。
            assertFalse(prefs.contains("weight"));
            // 功能：执行本组件的 reopened.save 操作；其参数来自当前处理的数据和页面状态。
            reopened.save("", "", "");
            // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
            assertEquals("", new ProfilePreferences(prefs).getGender());
            // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
            assertEquals("", new ProfilePreferences(prefs).getHeight());
        } finally {
            // 功能：执行本组件的 prefs.edit 操作；其参数来自当前处理的数据和页面状态。
            prefs.edit().clear().commit();
        }
    }
}
