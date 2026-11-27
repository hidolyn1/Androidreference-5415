/*
 * 中文阅读说明：接收输入页面传来的数据，并把本次计算结果显示到文字、图片等控件。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.Ticket;

// 功能：导入 Bundle，用于保存或读取页面的附加参数与临时状态；导入本身不会执行该操作。
import android.os.Bundle;
// 功能：导入 TextView，用于显示标签、金额、建议或状态；导入本身不会执行该操作。
import android.widget.TextView;
// 功能：导入 AppCompatActivity，用于提供兼容式 Activity 与工具栏菜单能力；导入本身不会执行该操作。
import androidx.appcompat.app.AppCompatActivity;

// 功能：显示成人票数、儿童票数、会员状态和保留两位小数的总金额。
public class ReportActivity extends AppCompatActivity implements MvpReportContract.View {
    // 功能：声明或准备 成人票数文字控件，供本组件后续读取、显示或计算使用。
    private TextView adultTV, childTV, memberTV, totalTV;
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
        // 功能：横竖屏都使用相同的四个结果控件，防止旋转后找不到控件。
        adultTV = findViewById(R.id.report_adult);
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        childTV = findViewById(R.id.report_child);
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        memberTV = findViewById(R.id.report_member);
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        totalTV = findViewById(R.id.report_total);
        // 功能：创建结果处理器并把当前结果 Activity 作为 View 传入。
        presenter = new ReportPresenter(this);
        // 功能：从启动当前 Activity 的 Intent 中读取传入数据；缺失参数要走错误处理。
        presenter.onCreated(getIntent().getStringExtra("adult"),
                // 功能：从启动当前 Activity 的 Intent 中读取传入数据；缺失参数要走错误处理。
                getIntent().getStringExtra("child"), getIntent().getStringExtra("member"));
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：填入成人票、儿童票、会员明细与两位小数金额。
    public void showOutcome(int adult, int child, String member, double ticket) {
        // 功能：将实际购票资料填入明细，不再保留 BMI 的分类提示。
        adultTV.setText(getString(R.string.report_adult_value, adult));
        // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
        childTV.setText(getString(R.string.report_child_value, child));
        // 功能：按字符串内容判断是否为会员；不是比较两个对象是不是同一个实例。
        String memberText = getString(TicketModel.Yes.equals(member)
                // 功能：继续上一行的配置、判断或数据组合；这些参数与上一行共同实现同一项操作。
                ? R.string.ticket_yes : R.string.ticket_no);
        // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
        memberTV.setText(getString(R.string.report_member_value, memberText));
        // 功能：按当前语言格式化金额，并固定显示两位小数。
        totalTV.setText(getString(R.string.report_total_value, ticket));
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：接收到非法参数时显示错误或占位内容，不将其当成有效结果。
    public void showInvalidInput() {
        // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
        adultTV.setText(R.string.report_placeholder);
        // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
        childTV.setText(R.string.report_placeholder);
        // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
        memberTV.setText(R.string.report_placeholder);
        // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
        totalTV.setText(R.string.ticket_invalid_warning);
    }
}
