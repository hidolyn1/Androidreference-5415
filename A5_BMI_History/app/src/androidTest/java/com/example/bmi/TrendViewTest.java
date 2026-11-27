/*
 * 中文阅读说明：测试当前工程功能与行为。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.bmi;

// 功能：导入 Context，用于访问应用资源、偏好文件或数据库所需的上下文；导入本身不会执行该操作。
import android.content.Context;
// 功能：导入 Bitmap，用于当前文件下面明确调用的 Bitmap 类型操作；导入本身不会执行该操作。
import android.graphics.Bitmap;
// 功能：导入 Canvas，用于在自定义 View 上绘制图表；导入本身不会执行该操作。
import android.graphics.Canvas;
// 功能：导入 View，用于处理控件事件或作为自定义图表的父类；导入本身不会执行该操作。
import android.view.View;
// 功能：导入 AndroidJUnit4，用于当前文件下面明确调用的 AndroidJUnit4 类型操作；导入本身不会执行该操作。
import androidx.test.ext.junit.runners.AndroidJUnit4;
// 功能：导入 InstrumentationRegistry，用于当前文件下面明确调用的 InstrumentationRegistry 类型操作；导入本身不会执行该操作。
import androidx.test.platform.app.InstrumentationRegistry;
// 功能：导入 Test，用于标记可以运行的 JUnit 测试方法；导入本身不会执行该操作。
import org.junit.Test;
// 功能：导入 RunWith，用于当前文件下面明确调用的 RunWith 类型操作；导入本身不会执行该操作。
import org.junit.runner.RunWith;
// 功能：导入 Arrays，用于当前文件下面明确调用的 Arrays 类型操作；导入本身不会执行该操作。
import java.util.Arrays;
// 功能：导入 Collections，用于当前文件下面明确调用的 Collections 类型操作；导入本身不会执行该操作。
import java.util.Collections;
// 功能：导入 ArrayList，用于创建可逐项加入数据的列表；导入本身不会执行该操作。
import java.util.ArrayList;
// 功能：导入 List，用于保存有序的消息或历史记录集合；导入本身不会执行该操作。
import java.util.List;
// 功能：导入 *，用于当前文件下面明确调用的 * 类型操作；导入本身不会执行该操作。
import static org.junit.Assert.*;

// 功能：执行本组件的 @RunWith 操作；其参数来自当前处理的数据和页面状态。
@RunWith(AndroidJUnit4.class)
// 功能：定义当前组件的类型与可调用操作。
public class TrendViewTest {
    // 功能：实现 当前组件 所需的 rendersEmptySingleAndEqualValuesAcrossMissingDays 操作；调用方必须与其参数、返回类型保持一致。
    @Test public void rendersEmptySingleAndEqualValuesAcrossMissingDays() {
        // 功能：声明或准备 context，供本组件后续读取、显示或计算使用。
        Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        // 功能：执行本组件的 InstrumentationRegistry.getInstrumentation 操作；其参数来自当前处理的数据和页面状态。
        InstrumentationRegistry.getInstrumentation().runOnMainSync(() -> {
            // 功能：声明或准备 chart，供本组件后续读取、显示或计算使用。
            BmiTrendView chart = new BmiTrendView(context, null);
            // 功能：声明或准备 bitmap，供本组件后续读取、显示或计算使用。
            Bitmap bitmap = Bitmap.createBitmap(1080, 750, Bitmap.Config.ARGB_8888);
            // 功能：划定可能失败的操作及其错误处理范围，确保当前流程能正确结束或恢复。
            try {
                // 功能：执行本组件的 chart.measure 操作；其参数来自当前处理的数据和页面状态。
                chart.measure(View.MeasureSpec.makeMeasureSpec(1080, View.MeasureSpec.EXACTLY),
                        // 功能：执行本组件的 View.MeasureSpec.makeMeasureSpec 操作；其参数来自当前处理的数据和页面状态。
                        View.MeasureSpec.makeMeasureSpec(750, View.MeasureSpec.EXACTLY));
                // 功能：执行本组件的 chart.layout 操作；其参数来自当前处理的数据和页面状态。
                chart.layout(0, 0, 1080, 750);
                // 功能：执行本组件的 chart.setRecords 操作；其参数来自当前处理的数据和页面状态。
                chart.setRecords(Collections.emptyList());
                // 功能：执行本组件的 chart.draw 操作；其参数来自当前处理的数据和页面状态。
                chart.draw(new Canvas(bitmap));
                // 功能：声明或准备 first，供本组件后续读取、显示或计算使用。
                BmiRecord first = new BmiRecord("2026-11-01", 1, 170, 65, 25, BmiModel.MALE, 22.49);
                // 功能：执行本组件的 chart.setRecords 操作；其参数来自当前处理的数据和页面状态。
                chart.setRecords(Collections.singletonList(first));
                // 功能：执行本组件的 chart.draw 操作；其参数来自当前处理的数据和页面状态。
                chart.draw(new Canvas(bitmap));
                // 功能：检查这一业务场景确实满足预期条件。
                assertTrue(chart.getContentDescription().toString().contains("2026-11-01"));
                // 功能：执行本组件的 chart.setRecords 操作；其参数来自当前处理的数据和页面状态。
                chart.setRecords(Arrays.asList(first,
                        // 功能：执行本组件的 new BmiRecord 操作；其参数来自当前处理的数据和页面状态。
                        new BmiRecord("2026-11-16", 2, 170, 65, 25, BmiModel.MALE, 22.49)));
                // 功能：执行本组件的 chart.draw 操作；其参数来自当前处理的数据和页面状态。
                chart.draw(new Canvas(bitmap));
                // 功能：检查这一业务场景确实满足预期条件。
                assertTrue(chart.getContentDescription().toString().contains("2026-11-16"));
                // 功能：声明或准备 month，供本组件后续读取、显示或计算使用。
                List<BmiRecord> month = new ArrayList<>();
                // 功能：逐个处理这里的记录、刻度或测试样例，完成下方循环操作。
                for (int day = 1; day <= 31; day++) {
                    // 功能：把选定日期和当前输入整理成要保存的一条记录。
                    month.add(BmiRecord.forDate(BmiDates.format(2024, 0, day), 170,
                            70 - day * .1, 25, BmiModel.MALE));
                }
                // 功能：执行本组件的 chart.setRecords 操作；其参数来自当前处理的数据和页面状态。
                chart.setRecords(month);
                // 功能：执行本组件的 chart.draw 操作；其参数来自当前处理的数据和页面状态。
                chart.draw(new Canvas(bitmap));
                // 功能：检查这一业务场景确实满足预期条件。
                assertTrue(chart.getContentDescription().toString().contains("2024-01-31"));
            } finally {
                // 功能：执行本组件的 bitmap.recycle 操作；其参数来自当前处理的数据和页面状态。
                bitmap.recycle();
            }
        });
    }
}
