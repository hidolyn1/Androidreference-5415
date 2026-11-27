/*
 * 中文阅读说明：用 int 表示两类票数，检查票数范围，并按票价和会员状态计算金额。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.Ticket;

// 功能：统一检查票数，并计算成人票、儿童票和会员折扣后的金额。
public final class TicketModel {
    // 功能：声明或准备 Yes，供本组件后续读取、显示或计算使用。
    public static final String Yes = "Yes";
    // 功能：声明或准备 No，供本组件后续读取、显示或计算使用。
    public static final String No = "No";

    // 功能：构造并初始化此对象，保存调用者传入的页面、上下文、资料或回调，使后续方法能够使用这些依赖。
    private TicketModel() {
    }

    // 功能：把票数文字转成 int；空值、小数、负数和过大的数字抛出格式异常。
    public static int parseValue(String text) {
        // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
        if (text == null || !text.trim().matches("[0-9]+")) {
            // 功能：捕获数字转换失败，交给当前版本的错误返回或提示流程，避免直接崩溃。
            throw new NumberFormatException("Ticket quantity must be a non-negative integer");
        }
        // 功能：把十进制整数文字转换成 int；格式不对或超出 int 范围会抛出异常。
        return Integer.parseInt(text.trim());
    }

    // 功能：允许某一类为 0 张；每类最多 20 张，两类合计必须为 1～20 张。
    public static boolean isValid(int adult, int child) {
        // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
        return adult >= 0 && adult <= 20
                // 功能：继续上一行的配置、判断或数据组合；这些参数与上一行共同实现同一项操作。
                && child >= 0 && child <= 20
                // 功能：继续上一行的配置、判断或数据组合；这些参数与上一行共同实现同一项操作。
                && adult + child >= 1 && adult + child <= 20;
    }

    // 功能：只接受页面约定的 Yes / No 会员状态，阻止缺失或错误参数。
    public static boolean isValidMember(String member) {
        // 功能：按字符串内容判断是否为会员；不是比较两个对象是不是同一个实例。
        return Yes.equals(member) || No.equals(member);
    }

    // 功能：成人每张 45 元、儿童每张 25 元；会员按合计金额打九折。
    public static double Total(int adult, int child, String member) {
        // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
        if (!isValid(adult, child) || !isValidMember(member)) {
            // 功能：拒绝无法继续的输入或操作，把具体失败原因交给调用方处理。
            throw new IllegalArgumentException("Invalid ticket input");
        }
        // 功能：声明或准备 总金额，供本组件后续读取、显示或计算使用。
        double total = adult * 45.0 + child * 25.0;
        // 功能：比较会员文字的内容，而不是用 == 比较字符串对象。
        return Yes.equals(member) ? total * 0.9 : total;
    }
}
