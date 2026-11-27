/*
 * 中文阅读说明：测试当前工程功能与行为。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.bmi;

// 功能：导入 Context，用于访问应用资源、偏好文件或数据库所需的上下文；导入本身不会执行该操作。
import android.content.Context;

// 功能：导入 InstrumentationRegistry，用于当前文件下面明确调用的 InstrumentationRegistry 类型操作；导入本身不会执行该操作。
import androidx.test.platform.app.InstrumentationRegistry;
// 功能：导入 AndroidJUnit4，用于当前文件下面明确调用的 AndroidJUnit4 类型操作；导入本身不会执行该操作。
import androidx.test.ext.junit.runners.AndroidJUnit4;

// 功能：导入 Test，用于标记可以运行的 JUnit 测试方法；导入本身不会执行该操作。
import org.junit.Test;
// 功能：导入 RunWith，用于当前文件下面明确调用的 RunWith 类型操作；导入本身不会执行该操作。
import org.junit.runner.RunWith;

// 功能：导入 *，用于当前文件下面明确调用的 * 类型操作；导入本身不会执行该操作。
import static org.junit.Assert.*;

/**
 * Instrumented test, which will execute on an Android device.
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
// 功能：执行本组件的 @RunWith 操作；其参数来自当前处理的数据和页面状态。
@RunWith(AndroidJUnit4.class)
// 功能：定义当前组件的类型与可调用操作。
public class ExampleInstrumentedTest {
    @Test
    // 功能：实现 当前组件 所需的 useAppContext 操作；调用方必须与其参数、返回类型保持一致。
    public void useAppContext() {
        // Context of the app under test.
        // 功能：声明或准备 appContext，供本组件后续读取、显示或计算使用。
        Context appContext = InstrumentationRegistry.getInstrumentation().getTargetContext();
        // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
        assertEquals(BuildConfig.APPLICATION_ID, appContext.getPackageName());
    }
}
