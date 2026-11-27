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
public class BmiModelTest {
    // 功能：实现 当前组件 所需的 calculatesCentimetresAndRejectsInvalidValues 操作；调用方必须与其参数、返回类型保持一致。
    @Test public void calculatesCentimetresAndRejectsInvalidValues() {
        // 功能：调用共享模型计算 BMI，避免页面与历史记录使用不同公式。
        assertEquals(22.491349, BmiModel.computeBmi(170, 65), .000001);
        // 功能：按本版本的 BMI 规则检查数字；新题必须改为自己的范围和完整性规则。
        assertTrue(BmiModel.isValid(170.0, 65.0, 22.0));
        // 功能：按本版本的 BMI 规则检查数字；新题必须改为自己的范围和完整性规则。
        assertFalse(BmiModel.isValid(null, 65.0, 22.0));
        // 功能：按本版本的 BMI 规则检查数字；新题必须改为自己的范围和完整性规则。
        assertFalse(BmiModel.isValid(0.0, 65.0, 22.0));
        // 功能：按本版本的 BMI 规则检查数字；新题必须改为自己的范围和完整性规则。
        assertFalse(BmiModel.isValid(170.0, -65.0, 22.0));
        // 功能：按本版本的 BMI 规则检查数字；新题必须改为自己的范围和完整性规则。
        assertFalse(BmiModel.isValid(Double.NaN, 65.0, 22.0));
        // 功能：按本版本的 BMI 规则检查数字；新题必须改为自己的范围和完整性规则。
        assertFalse(BmiModel.isValid(Double.POSITIVE_INFINITY, 65.0, 22.0));
        // 功能：按本版本的 BMI 规则检查数字；新题必须改为自己的范围和完整性规则。
        assertFalse(BmiModel.isValid(170.0, Double.POSITIVE_INFINITY, 22.0));
        // 功能：按本版本的 BMI 规则检查数字；新题必须改为自己的范围和完整性规则。
        assertFalse(BmiModel.isValid(170.0, 65.0, 22.5));
        // 功能：按本版本的 BMI 规则检查数字；新题必须改为自己的范围和完整性规则。
        assertFalse(BmiModel.isValid(1e-300, 65.0, 22.0));
    }
}
