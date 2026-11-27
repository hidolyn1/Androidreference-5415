/*
 * 中文阅读说明：接收输入页面传来的数据，并把本次计算结果显示到文字、图片等控件。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.bmi;

// 功能：导入 Color，用于当前文件下面明确调用的 Color 类型操作；导入本身不会执行该操作。
import android.graphics.Color;
// 功能：导入 Intent，用于在 Activity 之间跳转并传递参数；导入本身不会执行该操作。
import android.content.Intent;
// 功能：导入 Typeface，用于当前文件下面明确调用的 Typeface 类型操作；导入本身不会执行该操作。
import android.graphics.Typeface;
// 功能：导入 Bundle，用于保存或读取页面的附加参数与临时状态；导入本身不会执行该操作。
import android.os.Bundle;
// 功能：导入 ImageView，用于当前文件下面明确调用的 ImageView 类型操作；导入本身不会执行该操作。
import android.widget.ImageView;
// 功能：导入 TextView，用于显示标签、金额、建议或状态；导入本身不会执行该操作。
import android.widget.TextView;

// 功能：导入 NonNull，用于标注参数或返回值不应为空的约定；导入本身不会执行该操作。
import androidx.annotation.NonNull;
// 功能：导入 AppCompatActivity，用于提供兼容式 Activity 与工具栏菜单能力；导入本身不会执行该操作。
import androidx.appcompat.app.AppCompatActivity;

// 功能：导入 DecimalFormat，用于将结果格式化为指定位数的小数文字；导入本身不会执行该操作。
import java.text.DecimalFormat;

// 功能：接收输入页面传来的数据，并把本次计算结果显示到文字、图片等控件。
public class ReportActivity extends AppCompatActivity implements MvpReportContract.View {

    // 功能：声明或准备 显示 BMI 结果的文字控件，供本组件后续读取、显示或计算使用。
    private TextView resultTV;
    // 功能：声明或准备 显示分类建议的文字控件，供本组件后续读取、显示或计算使用。
    private TextView adviceTV;
    // 功能：声明或准备 llmSuggestionTv，供本组件后续读取、显示或计算使用。
    private TextView llmSuggestionTv;
    // 功能：声明或准备 imageView，供本组件后续读取、显示或计算使用。
    private ImageView imageView;
    // 功能：声明或准备 处理当前页面操作的 Presenter，供本组件后续读取、显示或计算使用。
    private ReportPresenter presenter;

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：创建页面时加载 XML、绑定控件和设置点击事件；数据库类中则建立数据表。
    protected void onCreate(Bundle savedInstanceState) {
        // 功能：先执行 Activity 父类的页面创建逻辑。
        super.onCreate(savedInstanceState);
        // 功能：把这里指定的布局显示到当前页面；之后才能寻找其中的控件。
        setContentView(R.layout.activity_report);

        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        resultTV = findViewById(R.id.report_result);
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        adviceTV = findViewById(R.id.report_advice);
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        llmSuggestionTv = findViewById(R.id.llm_suggestion_tv);
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        imageView = findViewById(R.id.report_image);
        // 功能：从启动当前 Activity 的 Intent 中读取传入数据；缺失参数要走错误处理。
        String date = getIntent().getStringExtra("date");
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        ((TextView) findViewById(R.id.report_date)).setText(
                // 功能：执行本组件的 getString 操作；其参数来自当前处理的数据和页面状态。
                getString(R.string.record_date_value, date == null ? BmiDates.today() : date));
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        findViewById(R.id.historyBtn).setOnClickListener(v ->
                // 功能：准备打开目标 Activity；此处只是建立跳转指令，还没有执行跳转。
                startActivity(new Intent(this, HistoryActivity.class)));

        // 功能：创建结果处理器并把当前结果 Activity 作为 View 传入。
        presenter = new ReportPresenter(this);

        // 功能：从启动当前 Activity 的 Intent 中读取传入数据；缺失参数要走错误处理。
        Bundle bundle = getIntent().getExtras();
        // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
        if (bundle == null) {
            // 功能：执行本组件的 showInvalidInput 操作；其参数来自当前处理的数据和页面状态。
            showInvalidInput();
            // 功能：结束当前方法，阻止错误输入继续执行后面的跳转、保存或计算。
            return;
        }
        // 功能：把本次页面事件或传入数据交给 Presenter 的对应方法处理。
        presenter.onCreated(
                // 功能：按约定的 key 从 Bundle 取回输入文字，交给本页处理器。
                bundle.getString("height"),
                // 功能：按约定的 key 从 Bundle 取回输入文字，交给本页处理器。
                bundle.getString("weight"),
                // 功能：按约定的 key 从 Bundle 取回输入文字，交给本页处理器。
                bundle.getString("age"),
                // 功能：按约定的 key 从 Bundle 取回输入文字，交给本页处理器。
                bundle.getString("gender"));
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：格式化 BMI 并显示对应分类建议、图片和警告样式。
    public void showOutcome(double bmi, @NonNull BmiModel.Category category) {
        // 功能：声明或准备 df，供本组件后续读取、显示或计算使用。
        DecimalFormat df = new DecimalFormat("0.00");
        // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
        resultTV.setText(getString(R.string.bmi_result) + " " + df.format(bmi));

        // 功能：声明或准备 分类对应的文字、图片和警告设置，供本组件后续读取、显示或计算使用。
        BmiViewHints hints = BmiViewHints.forCategory(category);
        // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
        adviceTV.setText(hints.stringRes);
        // 功能：把当前分类对应的图片显示到 ImageView。
        imageView.setImageResource(hints.drawableRes);
        // 功能：执行本组件的 setWarningStyle 操作；其参数来自当前处理的数据和页面状态。
        setWarningStyle(adviceTV, hints.isWarning);
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：接收到非法参数时显示错误或占位内容，不将其当成有效结果。
    public void showInvalidInput() {
        // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
        resultTV.setText(getString(R.string.bmi_result) + " \"--\"");
        // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
        adviceTV.setText(R.string.adult_normal);
        // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
        llmSuggestionTv.setText("");
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：在 AI 建议区域显示请求等待文字。
    public void showLlmLoading() {
        // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
        llmSuggestionTv.setText("Consulting AI...");
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：把服务返回的建议显示到文字控件。
    public void showLlmSuggestion(String suggestion) {
        // 功能：确保文字更新在界面线程执行，而不是任意后台线程。
        runOnUiThread(() -> llmSuggestionTv.setText(suggestion));
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：在建议区域显示请求错误。
    public void showLlmError(String msg) {
        // 功能：确保文字更新在界面线程执行，而不是任意后台线程。
        runOnUiThread(() -> llmSuggestionTv.setText(msg));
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
