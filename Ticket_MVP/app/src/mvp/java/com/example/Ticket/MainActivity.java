/*
 * 中文阅读说明：显示输入页面，绑定控件、读取文字、处理页面菜单、保存默认输入并执行页面跳转。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.Ticket;

// 功能：导入 Intent，用于在 Activity 之间跳转并传递参数；导入本身不会执行该操作。
import android.content.Intent;
// 功能：导入 SharedPreferences，用于按 key 保存少量输入或默认选项；导入本身不会执行该操作。
import android.content.SharedPreferences;
// 功能：导入 Bundle，用于保存或读取页面的附加参数与临时状态；导入本身不会执行该操作。
import android.os.Bundle;
// 功能：导入 ContextMenu，用于当前文件下面明确调用的 ContextMenu 类型操作；导入本身不会执行该操作。
import android.view.ContextMenu;
// 功能：导入 Menu，用于当前文件下面明确调用的 Menu 类型操作；导入本身不会执行该操作。
import android.view.Menu;
// 功能：导入 MenuItem，用于当前文件下面明确调用的 MenuItem 类型操作；导入本身不会执行该操作。
import android.view.MenuItem;
// 功能：导入 View，用于处理控件事件或作为自定义图表的父类；导入本身不会执行该操作。
import android.view.View;
// 功能：导入 Button，用于绑定按钮点击操作；导入本身不会执行该操作。
import android.widget.Button;
// 功能：导入 EditText，用于读取和设置输入框文字；导入本身不会执行该操作。
import android.widget.EditText;
// 功能：导入 RadioButton，用于读取或恢复某一个单选项；导入本身不会执行该操作。
import android.widget.RadioButton;
// 功能：导入 RadioGroup，用于管理互斥的单选按钮；导入本身不会执行该操作。
import android.widget.RadioGroup;
// 功能：导入 Toast，用于显示短暂的输入错误提示；导入本身不会执行该操作。
import android.widget.Toast;
// 功能：导入 NonNull，用于标注参数或返回值不应为空的约定；导入本身不会执行该操作。
import androidx.annotation.NonNull;
// 功能：导入 AlertDialog，用于创建说明或确认对话框；导入本身不会执行该操作。
import androidx.appcompat.app.AlertDialog;
// 功能：导入 AppCompatActivity，用于提供兼容式 Activity 与工具栏菜单能力；导入本身不会执行该操作。
import androidx.appcompat.app.AppCompatActivity;

// 功能：显示购票输入页，把按钮操作交给 MainPresenter，负责显示提示和执行跳转。
public class MainActivity extends AppCompatActivity implements MvpMainContract.View {
    // 功能：声明或准备 处理当前页面操作的 Presenter，供本组件后续读取、显示或计算使用。
    private MainPresenter presenter;
    // 功能：声明或准备 adultET，供本组件后续读取、显示或计算使用。
    private EditText adultET, childET;
    // 功能：声明或准备 memberGroup，供本组件后续读取、显示或计算使用。
    private RadioGroup memberGroup;
    // 功能：声明或准备 radioYes，供本组件后续读取、显示或计算使用。
    private RadioButton radioYes, radioNo;
    // 功能：声明或准备 totalBtn，供本组件后续读取、显示或计算使用。
    private Button totalBtn;
    // 功能：声明或准备 hasLoadedPrefs，供本组件后续读取、显示或计算使用。
    private boolean hasLoadedPrefs;

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：创建页面时加载 XML、绑定控件和设置点击事件；数据库类中则建立数据表。
    protected void onCreate(Bundle savedInstanceState) {
        // 功能：先执行 Activity 父类的页面创建逻辑。
        super.onCreate(savedInstanceState);
        // 功能：把这里指定的布局显示到当前页面；之后才能寻找其中的控件。
        setContentView(R.layout.activity_main);
        // 功能：绑定成人票、儿童票、会员选项和计算按钮；横竖屏采用相同 ID。
        adultET = findViewById(R.id.AdultET);
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        childET = findViewById(R.id.ChildET);
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        memberGroup = findViewById(R.id.memberGroup);
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        radioYes = findViewById(R.id.radioYes);
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        radioNo = findViewById(R.id.radioNo);
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        totalBtn = findViewById(R.id.totalBtn);
        // 功能：创建输入处理器并把当前 Activity 作为 View 传入，供处理器取值和请求显示。
        presenter = new MainPresenter(this);
        // 功能：登记控件被点击时执行的操作；此处登记监听，用户点击后才进入回调。
        totalBtn.setOnClickListener(v -> presenter.onReportClicked());
        // 功能：长按计算按钮显示说明和清空菜单，不再依赖已删除的 BMI 图片。
        registerForContextMenu(totalBtn);
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        findViewById(R.id.aboutBtn).setOnClickListener(v -> presenter.onAboutClicked());
        // 功能：旋转屏幕时保留系统恢复的输入，不用旧偏好覆盖当前内容。
        hasLoadedPrefs = savedInstanceState != null;
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：把选项菜单 XML 加载到右上角菜单。
    public boolean onCreateOptionsMenu(Menu menu) {
        // 功能：读取 res/menu 中的菜单项，将 XML 定义变成页面菜单。
        getMenuInflater().inflate(R.menu.menu_options, menu);
        // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
        return true;
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：根据被选中的菜单 ID 调用说明、退出或历史入口。
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        // 功能：取得被点击菜单项的 ID，供后面的分支决定执行哪项功能。
        if (item.getItemId() == R.id.menu_about) {
            // 功能：把本次页面事件或传入数据交给 Presenter 的对应方法处理。
            presenter.onAboutClicked();
            // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
            return true;
        // 功能：取得被点击菜单项的 ID，供后面的分支决定执行哪项功能。
        } else if (item.getItemId() == R.id.menu_exit) {
            // 功能：把本次页面事件或传入数据交给 Presenter 的对应方法处理。
            presenter.onExitClicked();
            // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
            return true;
        }
        // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
        return super.onOptionsItemSelected(item);
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：为已注册的控件加载长按菜单。
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo info) {
        // 功能：执行本组件的 super.onCreateContextMenu 操作；其参数来自当前处理的数据和页面状态。
        super.onCreateContextMenu(menu, v, info);
        // 功能：读取 res/menu 中的菜单项，将 XML 定义变成页面菜单。
        getMenuInflater().inflate(R.menu.menu_context, menu);
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：按长按菜单 ID 转发说明或清空操作。
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        // 功能：取得被点击菜单项的 ID，供后面的分支决定执行哪项功能。
        if (item.getItemId() == R.id.context_wiki) {
            // 功能：把本次页面事件或传入数据交给 Presenter 的对应方法处理。
            presenter.onContextWikiClicked();
            // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
            return true;
        // 功能：取得被点击菜单项的 ID，供后面的分支决定执行哪项功能。
        } else if (item.getItemId() == R.id.context_reset) {
            // 功能：把本次页面事件或传入数据交给 Presenter 的对应方法处理。
            presenter.onContextResetClicked();
            // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
            return true;
        }
        // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
        return super.onContextItemSelected(item);
    }

    // 功能：提供去掉首尾空格的输入文字。
    @Override
    // 功能：读取 Adult 对应输入框中的文字并去除首尾空格。
    public String getAdultText() {
        // 功能：读取输入框文字并清除首尾空格；文字仍需经过数字转换和规则检查。
        return adultET.getText().toString().trim();
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：读取 Child 对应输入框中的文字并去除首尾空格。
    public String getChildText() {
        // 功能：读取输入框文字并清除首尾空格；文字仍需经过数字转换和规则检查。
        return childET.getText().toString().trim();
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：检查会员单选组是否选中一项。
    public boolean isMemberSelected() {
        // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
        return memberGroup.getCheckedRadioButtonId() != -1;
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：返回 Yes 或 No；未选择时返回空文字。
    public String getSelectedMember() {
        // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
        if (!isMemberSelected()) return "";
        // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
        return radioYes.isChecked() ? TicketModel.Yes : TicketModel.No;
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：提示必填输入不能为空。
    public void showEmptyWarning() {
        // 功能：弹出短暂提示，让用户知道本次输入或保存出了什么问题。
        Toast.makeText(this, R.string.ticket_warning, Toast.LENGTH_SHORT).show();
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：提示用户明确选择会员或非会员。
    public void showMemberWarning() {
        // 功能：弹出短暂提示，让用户知道本次输入或保存出了什么问题。
        Toast.makeText(this, R.string.ticket_member_warning, Toast.LENGTH_SHORT).show();
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：提示用户票数格式或范围不符合要求。
    public void showInvalidWarning() {
        // 功能：弹出短暂提示，让用户知道本次输入或保存出了什么问题。
        Toast.makeText(this, R.string.ticket_invalid_warning, Toast.LENGTH_LONG).show();
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：显示应用说明弹窗，内容来自字符串资源。
    public void showAbout() {
        // 功能：创建说明或日期等对话框的配置对象。
        new AlertDialog.Builder(this)
                // 功能：设置对话框标题，文字从资源文件读取以支持不同语言。
                .setTitle(R.string.about_button)
                // 功能：设置对话框正文，正文变化通常只需修改相应字符串资源。
                .setMessage(R.string.about_msg)
                // 功能：给对话框添加确认按钮；null 监听器表示使用默认关闭行为。
                .setPositiveButton(android.R.string.ok, null)
                // 功能：显示前面配置好的弹窗，用户此时才能在页面看到它。
                .show();
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：结束当前输入页面。
    public void showExit() {
        // 功能：关闭当前 Activity，让系统按返回栈切换页面。
        finish();
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：将传入文字写回 Adult 对应输入框。
    public void setAdultText(String a) {
        // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
        adultET.setText(a);
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：将传入文字写回 Child 对应输入框。
    public void setChildText(String c) {
        // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
        childET.setText(c);
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：选中名称对应的单选按钮，恢复之前保存的选择。
    public void selectYes() {
        // 功能：更新单选按钮的选中状态，使界面反映保存或处理后的选择。
        radioYes.setChecked(true);
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：选中名称对应的单选按钮，恢复之前保存的选择。
    public void selectNo() {
        // 功能：更新单选按钮的选中状态，使界面反映保存或处理后的选择。
        radioNo.setChecked(true);
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：取消会员单选组的选中项。
    public void clearSelection() {
        // 功能：取消当前单选组的选中项；不会自动清空其他输入框。
        memberGroup.clearCheck();
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：保存本阶段需要记住的输入，把字段放进 Intent，再打开结果页。
    public void openReport(String adultStr, String childStr, String member) {
        // 功能：执行本组件的 savePreferences 操作；其参数来自当前处理的数据和页面状态。
        savePreferences(adultStr, childStr, member);
        // 功能：传递两种票数和会员文字；发送键与结果页读取键保持一致。
        Intent intent = new Intent(this, ReportActivity.class);
        // 功能：把指定 key 与数据写入页面数据包；接收页必须使用相同 key 和匹配类型。
        intent.putExtra("adult", adultStr);
        // 功能：把指定 key 与数据写入页面数据包；接收页必须使用相同 key 和匹配类型。
        intent.putExtra("child", childStr);
        // 功能：把指定 key 与数据写入页面数据包；接收页必须使用相同 key 和匹配类型。
        intent.putExtra("member", member);
        // 功能：执行前面准备好的 Intent，打开目标页面。
        startActivity(intent);
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：输入页开始可见时恢复默认输入；本版本的恢复标记决定是否重复恢复。
    protected void onStart() {
        // 功能：执行本组件的 super.onStart 操作；其参数来自当前处理的数据和页面状态。
        super.onStart();
        // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
        if (!hasLoadedPrefs) {
            // 功能：执行本组件的 loadPreferences 操作；其参数来自当前处理的数据和页面状态。
            loadPreferences();
            // 功能：更新 hasLoadedPrefs，使后续操作使用这里确定的新值。
            hasLoadedPrefs = true;
        }
    }

    // 功能：沿用原来的记住输入功能，在首次进入页面时恢复资料。
    private void loadPreferences() {
        // 功能：打开应用私有的键值资料文件；这不是保存多条历史记录的 SQLite 表。
        SharedPreferences pref = getSharedPreferences("Ticket", MODE_PRIVATE);
        // 功能：读回上次保存的字符串；key 不存在时采用这里指定的默认值。
        setAdultText(pref.getString("adult", ""));
        // 功能：读回上次保存的字符串；key 不存在时采用这里指定的默认值。
        setChildText(pref.getString("child", ""));
        // 功能：读回上次保存的字符串；key 不存在时采用这里指定的默认值。
        String member = pref.getString("member", "");
        // 功能：按字符串内容判断是否为会员；不是比较两个对象是不是同一个实例。
        if (TicketModel.Yes.equals(member)) selectYes();
        // 功能：当前面的条件不满足时，执行另一种结果或错误处理。
        else if (TicketModel.No.equals(member)) selectNo();
    }

    // 功能：把当前输入按键值写入 SharedPreferences，供下次进入页面恢复。
    private void savePreferences(String a, String c, String m) {
        // 功能：打开应用私有的键值资料文件；这不是保存多条历史记录的 SQLite 表。
        getSharedPreferences("Ticket", MODE_PRIVATE).edit()
                // 功能：按约定的 key 准备保存一个字符串字段，读取时必须使用同一个 key。
                .putString("adult", a)
                // 功能：按约定的 key 准备保存一个字符串字段，读取时必须使用同一个 key。
                .putString("child", c)
                // 功能：按约定的 key 准备保存一个字符串字段，读取时必须使用同一个 key。
                .putString("member", m)
                // 功能：提交偏好更改，令之后打开应用能够恢复这些字段。
                .apply();
    }
}
