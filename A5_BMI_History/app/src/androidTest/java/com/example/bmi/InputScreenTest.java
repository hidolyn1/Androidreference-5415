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
// 功能：导入 EditText，用于读取和设置输入框文字；导入本身不会执行该操作。
import android.widget.EditText;
// 功能：导入 RadioGroup，用于管理互斥的单选按钮；导入本身不会执行该操作。
import android.widget.RadioGroup;
// 功能：导入 DatePicker，用于当前文件下面明确调用的 DatePicker 类型操作；导入本身不会执行该操作。
import android.widget.DatePicker;
// 功能：导入 View，用于处理控件事件或作为自定义图表的父类；导入本身不会执行该操作。
import android.view.View;
// 功能：导入 ActivityScenario，用于当前文件下面明确调用的 ActivityScenario 类型操作；导入本身不会执行该操作。
import androidx.test.core.app.ActivityScenario;
// 功能：导入 UiController，用于当前文件下面明确调用的 UiController 类型操作；导入本身不会执行该操作。
import androidx.test.espresso.UiController;
// 功能：导入 ViewAction，用于当前文件下面明确调用的 ViewAction 类型操作；导入本身不会执行该操作。
import androidx.test.espresso.ViewAction;
// 功能：导入 AndroidJUnit4，用于当前文件下面明确调用的 AndroidJUnit4 类型操作；导入本身不会执行该操作。
import androidx.test.ext.junit.runners.AndroidJUnit4;
// 功能：导入 InstrumentationRegistry，用于当前文件下面明确调用的 InstrumentationRegistry 类型操作；导入本身不会执行该操作。
import androidx.test.platform.app.InstrumentationRegistry;
// 功能：导入 Test，用于标记可以运行的 JUnit 测试方法；导入本身不会执行该操作。
import org.junit.Test;
// 功能：导入 RunWith，用于当前文件下面明确调用的 RunWith 类型操作；导入本身不会执行该操作。
import org.junit.runner.RunWith;
// 功能：导入 Map，用于当前文件下面明确调用的 Map 类型操作；导入本身不会执行该操作。
import java.util.Map;
// 功能：导入 Matcher，用于当前文件下面明确调用的 Matcher 类型操作；导入本身不会执行该操作。
import org.hamcrest.Matcher;
// 功能：导入 *，用于当前文件下面明确调用的 * 类型操作；导入本身不会执行该操作。
import static org.junit.Assert.*;
// 功能：导入 onView，用于当前文件下面明确调用的 onView 类型操作；导入本身不会执行该操作。
import static androidx.test.espresso.Espresso.onView;
// 功能：导入 click，用于当前文件下面明确调用的 click 类型操作；导入本身不会执行该操作。
import static androidx.test.espresso.action.ViewActions.click;
// 功能：导入 *，用于当前文件下面明确调用的 * 类型操作；导入本身不会执行该操作。
import static androidx.test.espresso.matcher.ViewMatchers.*;

// 功能：执行本组件的 @RunWith 操作；其参数来自当前处理的数据和页面状态。
@RunWith(AndroidJUnit4.class)
// 功能：定义当前组件的类型与可调用操作。
public class InputScreenTest {
    // 功能：实现 当前组件 所需的 relaunchRestoresProfileAndRotationPreservesCurrentWeight 操作；调用方必须与其参数、返回类型保持一致。
    @Test public void relaunchRestoresProfileAndRotationPreservesCurrentWeight() {
        // 功能：声明或准备 context，供本组件后续读取、显示或计算使用。
        Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        // 功能：打开应用私有的键值资料文件；这不是保存多条历史记录的 SQLite 表。
        SharedPreferences prefs = context.getSharedPreferences("BMI", 0);
        // 功能：执行本组件的 Map<String, ?> original = prefs.getAll 操作；其参数来自当前处理的数据和页面状态。
        Map<String, ?> original = prefs.getAll();
        // 功能：划定可能失败的操作及其错误处理范围，确保当前流程能正确结束或恢复。
        try {
            // 功能：执行本组件的 prefs.edit 操作；其参数来自当前处理的数据和页面状态。
            prefs.edit().clear().commit();
            // 功能：划定可能失败的操作及其错误处理范围，确保当前流程能正确结束或恢复。
            try (ActivityScenario<MainActivity> first = ActivityScenario.launch(MainActivity.class)) {
                // 功能：执行本组件的 first.onActivity 操作；其参数来自当前处理的数据和页面状态。
                first.onActivity(activity -> {
                    // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
                    ((EditText) activity.findViewById(R.id.heightET)).setText("172.5");
                    // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
                    ((EditText) activity.findViewById(R.id.ageET)).setText("25");
                    // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
                    ((RadioGroup) activity.findViewById(R.id.genderGroup)).check(R.id.radioFemale);
                    // 功能：执行本组件的 activity.setRecordDate 操作；其参数来自当前处理的数据和页面状态。
                    activity.setRecordDate("2024-02-29");
                });
            }
            // 功能：划定可能失败的操作及其错误处理范围，确保当前流程能正确结束或恢复。
            try (ActivityScenario<MainActivity> second = ActivityScenario.launch(MainActivity.class)) {
                // 功能：执行本组件的 second.onActivity 操作；其参数来自当前处理的数据和页面状态。
                second.onActivity(activity -> {
                    // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
                    assertEquals("172.5", activity.getHeightText());
                    // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
                    assertEquals("25", activity.getAgeText());
                    // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
                    assertEquals(BmiModel.FEMALE, activity.getSelectedGender());
                    // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
                    assertEquals("", activity.getWeightText());
                    // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
                    assertEquals(BmiDates.today(), activity.getRecordDate());
                    // 功能：执行本组件的 activity.setRecordDate 操作；其参数来自当前处理的数据和页面状态。
                    activity.setRecordDate("2024-02-29");
                    // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
                    ((EditText) activity.findViewById(R.id.weightET)).setText("64");
                });
                // 功能：执行本组件的 second.recreate 操作；其参数来自当前处理的数据和页面状态。
                second.recreate();
                // 功能：执行本组件的 second.onActivity 操作；其参数来自当前处理的数据和页面状态。
                second.onActivity(activity -> {
                    // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
                    assertEquals("172.5", activity.getHeightText());
                    // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
                    assertEquals("64", activity.getWeightText());
                    // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
                    assertEquals(BmiModel.FEMALE, activity.getSelectedGender());
                    // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
                    assertEquals("2024-02-29", activity.getRecordDate());
                });
            }
        } finally {
            // 功能：声明或准备 editor，供本组件后续读取、显示或计算使用。
            SharedPreferences.Editor editor = prefs.edit().clear();
            // All values in this app's preference file are strings.
            // 功能：逐个处理这里的记录、刻度或测试样例，完成下方循环操作。
            for (Map.Entry<String, ?> entry : original.entrySet()) {
                // 功能：按约定的 key 准备保存一个字符串字段，读取时必须使用同一个 key。
                if (entry.getValue() instanceof String) editor.putString(entry.getKey(), (String) entry.getValue());
            }
            // 功能：执行本组件的 editor.commit 操作；其参数来自当前处理的数据和页面状态。
            editor.commit();
        }
    }

    // 功能：实现 当前组件 所需的 dateFieldOpensPickerAndAppliesPastDate 操作；调用方必须与其参数、返回类型保持一致。
    @Test public void dateFieldOpensPickerAndAppliesPastDate() {
        // 功能：划定可能失败的操作及其错误处理范围，确保当前流程能正确结束或恢复。
        try (ActivityScenario<MainActivity> scenario = ActivityScenario.launch(MainActivity.class)) {
            // 功能：执行本组件的 onView 操作；其参数来自当前处理的数据和页面状态。
            onView(withId(R.id.dateET)).perform(click());
            // 功能：执行本组件的 onView 操作；其参数来自当前处理的数据和页面状态。
            onView(isAssignableFrom(DatePicker.class)).perform(new ViewAction() {
                // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
                @Override public Matcher<View> getConstraints() { return isAssignableFrom(DatePicker.class); }
                // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
                @Override public String getDescription() { return "Select a past measurement date"; }
                // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
                @Override public void perform(UiController controller, View view) {
                    // 功能：声明或准备 picker，供本组件后续读取、显示或计算使用。
                    DatePicker picker = (DatePicker) view;
                    // 功能：检查这一业务场景确实满足预期条件。
                    assertTrue(picker.getMaxDate() <= System.currentTimeMillis());
                    // 功能：执行本组件的 picker.updateDate 操作；其参数来自当前处理的数据和页面状态。
                    picker.updateDate(2024, 1, 29);
                    // 功能：执行本组件的 controller.loopMainThreadUntilIdle 操作；其参数来自当前处理的数据和页面状态。
                    controller.loopMainThreadUntilIdle();
                }
            });
            // 功能：执行本组件的 onView 操作；其参数来自当前处理的数据和页面状态。
            onView(withId(android.R.id.button1)).perform(click());
            // 功能：执行本组件的 scenario.onActivity 操作；其参数来自当前处理的数据和页面状态。
            scenario.onActivity(activity -> {
                // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
                assertEquals("2024-02-29", activity.getRecordDate());
                // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
                assertEquals("2024-02-29", ((EditText) activity.findViewById(R.id.dateET)).getText().toString());
            });
        }
    }
}
