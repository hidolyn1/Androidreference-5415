/*
 * 中文阅读说明：测试当前工程功能与行为。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.Ticket;

// 功能：导入 Test，用于标记可以运行的 JUnit 测试方法；导入本身不会执行该操作。
import org.junit.Test;

// 功能：导入 *，用于当前文件下面明确调用的 * 类型操作；导入本身不会执行该操作。
import static org.junit.Assert.*;

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
// 功能：定义当前组件的类型与可调用操作。
public class ExampleUnitTest {
    @Test
    // 功能：实现 当前组件 所需的 addition_isCorrect 操作；调用方必须与其参数、返回类型保持一致。
    public void addition_isCorrect() {
        // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
        assertEquals(4, 2 + 2);
    }
}
