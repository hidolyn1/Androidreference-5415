/*
 * 中文阅读说明：接收输入页面传来的数据，并把本次计算结果显示到文字、图片等控件。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.bmi;

// 功能：导入 Color，用于当前文件下面明确调用的 Color 类型操作；导入本身不会执行该操作。
import android.graphics.Color;
// 功能：导入 Typeface，用于当前文件下面明确调用的 Typeface 类型操作；导入本身不会执行该操作。
import android.graphics.Typeface;
// 功能：导入 Bundle，用于保存或读取页面的附加参数与临时状态；导入本身不会执行该操作。
import android.os.Bundle;
// 功能：导入 ImageView，用于当前文件下面明确调用的 ImageView 类型操作；导入本身不会执行该操作。
import android.widget.ImageView;
// 功能：导入 TextView，用于显示标签、金额、建议或状态；导入本身不会执行该操作。
import android.widget.TextView;
// 功能：导入 AppCompatActivity，用于提供兼容式 Activity 与工具栏菜单能力；导入本身不会执行该操作。
import androidx.appcompat.app.AppCompatActivity;
// 功能：导入 DecimalFormat，用于将结果格式化为指定位数的小数文字；导入本身不会执行该操作。
import java.text.DecimalFormat;

// 功能：接收输入页面传来的数据，并把本次计算结果显示到文字、图片等控件。
public class ReportActivity extends AppCompatActivity {

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：创建页面时加载 XML、绑定控件和设置点击事件；数据库类中则建立数据表。
    protected void onCreate(Bundle savedInstanceState) {
        // 功能：先执行 Activity 父类的页面创建逻辑。
        super.onCreate(savedInstanceState);
        // 功能：把这里指定的布局显示到当前页面；之后才能寻找其中的控件。
        setContentView(R.layout.activity_report);

        // 功能：从启动当前 Activity 的 Intent 中读取传入数据；缺失参数要走错误处理。
        Bundle bundle = getIntent().getExtras();
        // 功能：结束当前方法，阻止错误输入继续执行后面的跳转、保存或计算。
        if (bundle == null) return;

        // 功能：把文字转换为 double；非数字格式会抛出 NumberFormatException。
        double heightCm = Double.parseDouble(bundle.getString("height"));
        // 功能：把文字转换为 double；非数字格式会抛出 NumberFormatException。
        double weightKg = Double.parseDouble(bundle.getString("weight"));
        // 功能：把十进制整数文字转换成 int；格式不对或超出 int 范围会抛出异常。
        int age = Integer.parseInt(bundle.getString("age"));
        // 功能：按约定的 key 从 Bundle 取回输入文字，交给本页处理器。
        String gender = bundle.getString("gender");

        // 功能：把厘米换算成米，保证身高单位符合 BMI 公式。
        double heightM = heightCm / 100.0;
        // 功能：用体重除以米制身高的平方，得到本次 BMI。
        double bmi = weightKg / (heightM * heightM);

        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        TextView resultTV = findViewById(R.id.report_result);
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        TextView adviceTV = findViewById(R.id.report_advice);
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        ImageView imageView = findViewById(R.id.report_image);

        // 功能：声明或准备 df，供本组件后续读取、显示或计算使用。
        DecimalFormat df = new DecimalFormat("0.00");
        // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
        resultTV.setText(getString(R.string.bmi_result) + " " + df.format(bmi));

        // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
        if (age > 18) {
            // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
            if (bmi >= 25.0) {
                // 功能：把当前分类对应的图片显示到 ImageView。
                imageView.setImageResource(R.drawable.bot_fat);
                // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
                adviceTV.setText(R.string.adult_obese);
                // 功能：执行本组件的 setWarningStyle 操作；其参数来自当前处理的数据和页面状态。
                setWarningStyle(adviceTV, true);
            // 功能：执行本组件的 } else if 操作；其参数来自当前处理的数据和页面状态。
            } else if (bmi >= 23.0) {
                // 功能：把当前分类对应的图片显示到 ImageView。
                imageView.setImageResource(R.drawable.bot_fat);
                // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
                adviceTV.setText(R.string.adult_overweight);
                // 功能：执行本组件的 setWarningStyle 操作；其参数来自当前处理的数据和页面状态。
                setWarningStyle(adviceTV, false);
            // 功能：执行本组件的 } else if 操作；其参数来自当前处理的数据和页面状态。
            } else if (bmi >= 18.5) {
                // 功能：把当前分类对应的图片显示到 ImageView。
                imageView.setImageResource(R.drawable.bot_fit);
                // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
                adviceTV.setText(R.string.adult_normal);
                // 功能：执行本组件的 setWarningStyle 操作；其参数来自当前处理的数据和页面状态。
                setWarningStyle(adviceTV, false);
            } else {
                // 功能：把当前分类对应的图片显示到 ImageView。
                imageView.setImageResource(R.drawable.bot_thin);
                // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
                adviceTV.setText(R.string.adult_underweight);
                // 功能：执行本组件的 setWarningStyle 操作；其参数来自当前处理的数据和页面状态。
                setWarningStyle(adviceTV, false);
            }
        } else {
            // 功能：声明或准备 severelyUnderweightLimit，供本组件后续读取、显示或计算使用。
            double severelyUnderweightLimit = 0;
            // 功能：声明或准备 underweightLimit，供本组件后续读取、显示或计算使用。
            double underweightLimit = 0;
            // 功能：声明或准备 overweightLimit，供本组件后续读取、显示或计算使用。
            double overweightLimit = 0;
            // 功能：声明或准备 severelyOverweightLimit，供本组件后续读取、显示或计算使用。
            double severelyOverweightLimit = 0;

            // 功能：声明或准备 lookupAge，供本组件后续读取、显示或计算使用。
            int lookupAge = Math.max(age, 6);

            // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
            if ("Male".equals(gender)) {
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
                    // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
                    case 18: severelyUnderweightLimit = 16.1; underweightLimit = 16.6; overweightLimit = 27.4; severelyOverweightLimit = 32.5; break;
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
                    // 功能：当前分类或年龄匹配此值时，使用本分支给出的阈值、图片或文字。
                    case 18: severelyUnderweightLimit = 16.1; underweightLimit = 16.5; overweightLimit = 25.9; severelyOverweightLimit = 30.3; break;
                }
            }

            // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
            if (bmi < severelyUnderweightLimit) {
                // 功能：把当前分类对应的图片显示到 ImageView。
                imageView.setImageResource(R.drawable.bot_thin);
                // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
                adviceTV.setText(R.string.child_severe_underweight);
                // 功能：执行本组件的 setWarningStyle 操作；其参数来自当前处理的数据和页面状态。
                setWarningStyle(adviceTV, true);
            // 功能：执行本组件的 } else if 操作；其参数来自当前处理的数据和页面状态。
            } else if (bmi < underweightLimit) {
                // 功能：把当前分类对应的图片显示到 ImageView。
                imageView.setImageResource(R.drawable.bot_thin);
                // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
                adviceTV.setText(R.string.child_underweight);
                // 功能：执行本组件的 setWarningStyle 操作；其参数来自当前处理的数据和页面状态。
                setWarningStyle(adviceTV, false);
            // 功能：执行本组件的 } else if 操作；其参数来自当前处理的数据和页面状态。
            } else if (bmi <= overweightLimit) {
                // 功能：把当前分类对应的图片显示到 ImageView。
                imageView.setImageResource(R.drawable.bot_fit);
                // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
                adviceTV.setText(R.string.child_normal);
                // 功能：执行本组件的 setWarningStyle 操作；其参数来自当前处理的数据和页面状态。
                setWarningStyle(adviceTV, false);
            // 功能：执行本组件的 } else if 操作；其参数来自当前处理的数据和页面状态。
            } else if (bmi <= severelyOverweightLimit) {
                // 功能：把当前分类对应的图片显示到 ImageView。
                imageView.setImageResource(R.drawable.bot_fat);
                // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
                adviceTV.setText(R.string.child_overweight);
                // 功能：执行本组件的 setWarningStyle 操作；其参数来自当前处理的数据和页面状态。
                setWarningStyle(adviceTV, false);
            } else {
                // 功能：把当前分类对应的图片显示到 ImageView。
                imageView.setImageResource(R.drawable.bot_fat);
                // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
                adviceTV.setText(R.string.child_severe_overweight);
                // 功能：执行本组件的 setWarningStyle 操作；其参数来自当前处理的数据和页面状态。
                setWarningStyle(adviceTV, true);
            }
        }
    }

    // 功能：根据警告标记切换文字颜色与粗体样式。
    private void setWarningStyle(TextView tv, boolean isWarning) {
        // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
        if (isWarning) {
            // 功能：执行本组件的 tv.setTextColor 操作；其参数来自当前处理的数据和页面状态。
            tv.setTextColor(Color.RED);
            // 功能：执行本组件的 tv.setTypeface 操作；其参数来自当前处理的数据和页面状态。
            tv.setTypeface(null, Typeface.BOLD);
        } else {
            // 功能：执行本组件的 tv.setTextColor 操作；其参数来自当前处理的数据和页面状态。
            tv.setTextColor(Color.BLACK);
            // 功能：执行本组件的 tv.setTypeface 操作；其参数来自当前处理的数据和页面状态。
            tv.setTypeface(null, Typeface.NORMAL);
        }
    }
}
