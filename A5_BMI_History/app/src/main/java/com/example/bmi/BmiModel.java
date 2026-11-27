/*
 * 中文阅读说明：提供 BMI 数字解析、合法性检查、公式计算和成人儿童分类规则。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.bmi;

/**
 * Shared, framework-free domain model for the BMI app.
 *
 * Encapsulates the BMI calculation and the adult / child advice classification
 * originally inlined in the flat ReportActivity. Handles the same thresholds:
 * adults use 18.5 / 23 / 25, children use the WHO percentiles keyed by age and
 * gender. Used identically by the MVP, MVVM and MVI flavors so that business
 * logic never lives in a view layer.
 */
// 功能：提供 BMI 数字解析、合法性检查、公式计算和成人儿童分类规则。
public final class BmiModel {

    /** Category identifiers, used by each flavor to pick string / drawable / styling. */
    // 功能：提供 BMI 数字解析、合法性检查、公式计算和成人儿童分类规则。
    public enum Category {
        ADULT_UNDER,
        ADULT_NORMAL,
        ADULT_OVER,
        ADULT_OBESE,

        CHILD_SEVERE_UNDER,
        CHILD_UNDER,
        CHILD_NORMAL,
        CHILD_OVER,
        CHILD_SEVERE_OVER
    }

    // 功能：声明或准备 MALE，供本组件后续读取、显示或计算使用。
    public static final String MALE = "Male";
    // 功能：声明或准备 FEMALE，供本组件后续读取、显示或计算使用。
    public static final String FEMALE = "Female";

    // 功能：构造并初始化此对象，保存调用者传入的页面、上下文、资料或回调，使后续方法能够使用这些依赖。
    private BmiModel() {
    }

    /** Parse user input; returns null when the value is missing or invalid. */
    // 功能：把输入文字转换为 Double；空值或格式错误返回 null，交给后续流程判断。
    public static Double parseValue(String text) {
        // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
        if (text == null) {
            // 功能：表示本次没有得到有效解析结果，由调用方判断并提示，而不是继续计算。
            return null;
        }
        // 功能：声明或准备 t，供本组件后续读取、显示或计算使用。
        String t = text.trim();
        // 功能：检查输入或集合是否为空；此处空值分支与后面的提示、返回共同阻止无效操作。
        if (t.isEmpty()) {
            // 功能：表示本次没有得到有效解析结果，由调用方判断并提示，而不是继续计算。
            return null;
        }
        // 功能：划定可能失败的操作及其错误处理范围，确保当前流程能正确结束或恢复。
        try {
            // 功能：把文字转换为 double；非数字格式会抛出 NumberFormatException。
            return Double.parseDouble(t);
        // 功能：捕获数字转换失败，交给当前版本的错误返回或提示流程，避免直接崩溃。
        } catch (NumberFormatException e) {
            // 功能：表示本次没有得到有效解析结果，由调用方判断并提示，而不是继续计算。
            return null;
        }
    }

    /** Convenience used by most flavors: also require the inputs to be non-zero. */
    // 功能：按本版本 BMI 规则检查输入；并非其他应用可以直接照搬的规则。
    public static boolean isValid(Double h, Double w, Double a) {
        // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
        return isPositiveFinite(h) && isPositiveFinite(w) && isPositiveFinite(a)
                // 功能：取得不大于当前数值的整数，用于本处年龄整数检查或图表刻度范围。
                && a <= Integer.MAX_VALUE && a == Math.floor(a)
                // 功能：继续上一行的配置、判断或数据组合；这些参数与上一行共同实现同一项操作。
                && isPositiveFinite(computeBmi(h, w));
    }

    // 功能：实现 提供 BMI 数字解析、合法性检查、公式计算和成人儿童分类规则 所需的 isPositiveFinite 操作；调用方必须与其参数、返回类型保持一致。
    private static boolean isPositiveFinite(Double value) {
        // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
        return value != null && value > 0 && !value.isInfinite() && !value.isNaN();
    }

    /** Compute BMI (kg / m^2). */
    // 功能：先把厘米换成米，再用体重除以身高平方计算 BMI。
    public static double computeBmi(double heightCm, double weightKg) {
        // 功能：把厘米换算成米，保证身高单位符合 BMI 公式。
        double heightM = heightCm / 100.0;
        // 功能：用体重除以米制身高的平方，得到本次 BMI。
        return weightKg / (heightM * heightM);
    }

    /**
     * Classify a BMI against the adult or child thresholds, matching the
     * original ReportActivity exactly.
     */
    // 功能：按年龄、性别和 BMI 阈值选择分类；这些分支属于 BMI 专用业务。
    public static Category classify(double bmi, int age, String gender) {
        // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
        if (age > 18) {
            // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
            if (bmi >= 25.0) {
                // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
                return Category.ADULT_OBESE;
            // 功能：执行本组件的 } else if 操作；其参数来自当前处理的数据和页面状态。
            } else if (bmi >= 23.0) {
                // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
                return Category.ADULT_OVER;
            // 功能：执行本组件的 } else if 操作；其参数来自当前处理的数据和页面状态。
            } else if (bmi >= 18.5) {
                // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
                return Category.ADULT_NORMAL;
            } else {
                // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
                return Category.ADULT_UNDER;
            }
        }

        // 功能：声明或准备 lookupAge，供本组件后续读取、显示或计算使用。
        int lookupAge = Math.max(age, 6);
        // 功能：声明或准备 male，供本组件后续读取、显示或计算使用。
        boolean male = MALE.equals(gender);

        // 功能：声明或准备 severelyUnderweightLimit，供本组件后续读取、显示或计算使用。
        double severelyUnderweightLimit;
        // 功能：声明或准备 underweightLimit，供本组件后续读取、显示或计算使用。
        double underweightLimit;
        // 功能：声明或准备 overweightLimit，供本组件后续读取、显示或计算使用。
        double overweightLimit;
        // 功能：声明或准备 severelyOverweightLimit，供本组件后续读取、显示或计算使用。
        double severelyOverweightLimit;

        // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
        if (male) {
            // 功能：执行本组件的 switch 操作；其参数来自当前处理的数据和页面状态。
            switch (lookupAge) {
                // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
                case 6:  severelyUnderweightLimit = 12.8; underweightLimit = 13.1; overweightLimit = 18.8; severelyOverweightLimit = 21.4; break;
                // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
                case 7:  severelyUnderweightLimit = 13.0; underweightLimit = 13.3; overweightLimit = 19.8; severelyOverweightLimit = 23.0; break;
                // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
                case 8:  severelyUnderweightLimit = 13.2; underweightLimit = 13.6; overweightLimit = 20.9; severelyOverweightLimit = 24.6; break;
                // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
                case 9:  severelyUnderweightLimit = 13.5; underweightLimit = 13.8; overweightLimit = 21.8; severelyOverweightLimit = 26.0; break;
                // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
                case 10: severelyUnderweightLimit = 13.8; underweightLimit = 14.1; overweightLimit = 22.7; severelyOverweightLimit = 27.3; break;
                // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
                case 11: severelyUnderweightLimit = 14.1; underweightLimit = 14.5; overweightLimit = 23.6; severelyOverweightLimit = 28.3; break;
                // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
                case 12: severelyUnderweightLimit = 14.4; underweightLimit = 14.8; overweightLimit = 24.3; severelyOverweightLimit = 29.2; break;
                // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
                case 13: severelyUnderweightLimit = 14.7; underweightLimit = 15.1; overweightLimit = 25.0; severelyOverweightLimit = 30.0; break;
                // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
                case 14: severelyUnderweightLimit = 15.0; underweightLimit = 15.4; overweightLimit = 25.5; severelyOverweightLimit = 30.6; break;
                // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
                case 15: severelyUnderweightLimit = 15.3; underweightLimit = 15.8; overweightLimit = 26.1; severelyOverweightLimit = 31.2; break;
                // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
                case 16: severelyUnderweightLimit = 15.6; underweightLimit = 16.1; overweightLimit = 26.5; severelyOverweightLimit = 31.7; break;
                // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
                case 17: severelyUnderweightLimit = 15.9; underweightLimit = 16.3; overweightLimit = 27.0; severelyOverweightLimit = 32.1; break;
                default: severelyUnderweightLimit = 16.1; underweightLimit = 16.6; overweightLimit = 27.4; severelyOverweightLimit = 32.5; break;
            }
        } else {
            // 功能：执行本组件的 switch 操作；其参数来自当前处理的数据和页面状态。
            switch (lookupAge) {
                // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
                case 6:  severelyUnderweightLimit = 12.6; underweightLimit = 12.8; overweightLimit = 18.3; severelyOverweightLimit = 20.5; break;
                // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
                case 7:  severelyUnderweightLimit = 12.8; underweightLimit = 13.1; overweightLimit = 19.1; severelyOverweightLimit = 21.8; break;
                // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
                case 8:  severelyUnderweightLimit = 13.1; underweightLimit = 13.4; overweightLimit = 20.1; severelyOverweightLimit = 23.1; break;
                // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
                case 9:  severelyUnderweightLimit = 13.4; underweightLimit = 13.7; overweightLimit = 21.0; severelyOverweightLimit = 24.4; break;
                // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
                case 10: severelyUnderweightLimit = 13.7; underweightLimit = 14.1; overweightLimit = 21.9; severelyOverweightLimit = 25.6; break;
                // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
                case 11: severelyUnderweightLimit = 14.1; underweightLimit = 14.4; overweightLimit = 22.7; severelyOverweightLimit = 26.6; break;
                // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
                case 12: severelyUnderweightLimit = 14.4; underweightLimit = 14.8; overweightLimit = 23.4; severelyOverweightLimit = 27.5; break;
                // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
                case 13: severelyUnderweightLimit = 14.8; underweightLimit = 15.2; overweightLimit = 24.0; severelyOverweightLimit = 28.3; break;
                // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
                case 14: severelyUnderweightLimit = 15.1; underweightLimit = 15.5; overweightLimit = 24.6; severelyOverweightLimit = 28.9; break;
                // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
                case 15: severelyUnderweightLimit = 15.4; underweightLimit = 15.8; overweightLimit = 25.0; severelyOverweightLimit = 29.4; break;
                // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
                case 16: severelyUnderweightLimit = 15.7; underweightLimit = 16.1; overweightLimit = 25.4; severelyOverweightLimit = 29.7; break;
                // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
                case 17: severelyUnderweightLimit = 15.9; underweightLimit = 16.3; overweightLimit = 25.7; severelyOverweightLimit = 30.0; break;
                default: severelyUnderweightLimit = 16.1; underweightLimit = 16.5; overweightLimit = 25.9; severelyOverweightLimit = 30.3; break;
            }
        }

        // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
        if (bmi < severelyUnderweightLimit) {
            // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
            return Category.CHILD_SEVERE_UNDER;
        // 功能：执行本组件的 } else if 操作；其参数来自当前处理的数据和页面状态。
        } else if (bmi < underweightLimit) {
            // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
            return Category.CHILD_UNDER;
        // 功能：执行本组件的 } else if 操作；其参数来自当前处理的数据和页面状态。
        } else if (bmi <= overweightLimit) {
            // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
            return Category.CHILD_NORMAL;
        // 功能：执行本组件的 } else if 操作；其参数来自当前处理的数据和页面状态。
        } else if (bmi <= severelyOverweightLimit) {
            // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
            return Category.CHILD_OVER;
        } else {
            // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
            return Category.CHILD_SEVERE_OVER;
        }
    }
}
