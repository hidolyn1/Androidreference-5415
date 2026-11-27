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

// 功能：验证票价、会员折扣、边界票数和不合法输入，防止修复后再次出现相同问题。
public class TicketModelTest {
    // 功能：验证此场景的实际结果符合测试断言；修改业务时要同步检查预期值。
    @Test public void calculatesExpectedPrices() {
        // 功能：根据两类整数票数和会员文字得到金额；金额与票数使用不同的数据类型。
        assertEquals(115.0, TicketModel.Total(2, 1, TicketModel.No), 0.00001);
        // 功能：根据两类整数票数和会员文字得到金额；金额与票数使用不同的数据类型。
        assertEquals(103.5, TicketModel.Total(2, 1, new String("Yes")), 0.00001);
        // 功能：根据两类整数票数和会员文字得到金额；金额与票数使用不同的数据类型。
        assertEquals(45.0, TicketModel.Total(0, 2, TicketModel.Yes), 0.00001);
        // 功能：根据两类整数票数和会员文字得到金额；金额与票数使用不同的数据类型。
        assertEquals(900.0, TicketModel.Total(20, 0, TicketModel.No), 0.00001);
    }

    // 功能：验证此场景的实际结果符合测试断言；修改业务时要同步检查预期值。
    @Test public void acceptsBoundaryCountsAndRejectsBadTotals() {
        // 功能：检查两类票数的单项范围及合计范围；不合法时不能进入小票计算。
        assertTrue(TicketModel.isValid(0, 1));
        // 功能：检查两类票数的单项范围及合计范围；不合法时不能进入小票计算。
        assertTrue(TicketModel.isValid(20, 0));
        // 功能：检查两类票数的单项范围及合计范围；不合法时不能进入小票计算。
        assertFalse(TicketModel.isValid(0, 0));
        // 功能：检查两类票数的单项范围及合计范围；不合法时不能进入小票计算。
        assertFalse(TicketModel.isValid(12, 9));
        // 功能：检查两类票数的单项范围及合计范围；不合法时不能进入小票计算。
        assertFalse(TicketModel.isValid(-1, 1));
    }

    // 功能：验证此场景的实际结果符合测试断言；修改业务时要同步检查预期值。
    @Test public void rejectsNonIntegerText() {
        // 功能：逐个处理这里的记录、刻度或测试样例，完成下方循环操作。
        for (String value : new String[]{"", "1.5", "1.0", "-1", "abc", "1e1", "999999999999999999999"}) {
            // 功能：捕获数字转换失败，交给当前版本的错误返回或提示流程，避免直接崩溃。
            assertThrows(NumberFormatException.class, () -> TicketModel.parseValue(value));
        }
        // 功能：捕获数字转换失败，交给当前版本的错误返回或提示流程，避免直接崩溃。
        assertThrows(NumberFormatException.class, () -> TicketModel.parseValue(null));
        // 功能：把票数转换为 int；调用所在的 try/catch 负责处理非法文字。
        assertEquals(0, TicketModel.parseValue("0"));
    }

    // 功能：验证此场景的实际结果符合测试断言；修改业务时要同步检查预期值。
    @Test public void rejectsUnknownMember() {
        // 功能：检查会员文字只能是 Yes 或 No，不能将它当作数字解析。
        assertFalse(TicketModel.isValidMember("null"));
        // 功能：检查会员文字只能是 Yes 或 No，不能将它当作数字解析。
        assertFalse(TicketModel.isValidMember(null));
    }
}
