/*
 * 中文阅读说明：显示输入页面，绑定控件、读取文字、处理页面菜单、保存默认输入并执行页面跳转。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.bmi;

// 功能：导入 Intent，用于在 Activity 之间跳转并传递参数；导入本身不会执行该操作。
import android.content.Intent;
// 功能：导入 DatePickerDialog，用于当前文件下面明确调用的 DatePickerDialog 类型操作；导入本身不会执行该操作。
import android.app.DatePickerDialog;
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

/**
 * Main (input) screen in the MVP flavor. This class is purely a View: it binds
 * widgets, forwards user actions to the Presenter, and reflects the Presenter's
 * instructions back into the UI. It contains no business logic.
 */
// 功能：显示输入页面，绑定控件、读取文字、处理页面菜单、保存默认输入并执行页面跳转。
public class MainActivity extends AppCompatActivity implements MvpMainContract.View {

    // 功能：声明或准备 处理当前页面操作的 Presenter，供本组件后续读取、显示或计算使用。
    private MainPresenter presenter;

    // 功能：声明或准备 身高输入框，供本组件后续读取、显示或计算使用。
    private EditText heightET, weightET, ageET;
    // 功能：声明或准备 genderGroup，供本组件后续读取、显示或计算使用。
    private RadioGroup genderGroup;
    // 功能：声明或准备 radioMale，供本组件后续读取、显示或计算使用。
    private RadioButton radioMale, radioFemale;
    // 功能：声明或准备 reportBtn，供本组件后续读取、显示或计算使用。
    private Button reportBtn;

    // 功能：声明或准备 profile，供本组件后续读取、显示或计算使用。
    private ProfilePreferences profile;
    // 功能：声明或准备 STATE_DATE，供本组件后续读取、显示或计算使用。
    private static final String STATE_DATE = "recordDate";
    // 功能：声明或准备 dateET，供本组件后续读取、显示或计算使用。
    private EditText dateET;
    // 功能：声明或准备 选中的测量日期，供本组件后续读取、显示或计算使用。
    private String recordDate;

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：创建页面时加载 XML、绑定控件和设置点击事件；数据库类中则建立数据表。
    protected void onCreate(Bundle savedInstanceState) {
        // 功能：先执行 Activity 父类的页面创建逻辑。
        super.onCreate(savedInstanceState);
        // 功能：把这里指定的布局显示到当前页面；之后才能寻找其中的控件。
        setContentView(R.layout.activity_main);

        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        heightET = findViewById(R.id.heightET);
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        weightET = findViewById(R.id.weightET);
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        ageET = findViewById(R.id.ageET);
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        genderGroup = findViewById(R.id.genderGroup);
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        radioMale = findViewById(R.id.radioMale);
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        radioFemale = findViewById(R.id.radioFemale);
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        reportBtn = findViewById(R.id.reportBtn);
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        dateET = findViewById(R.id.dateET);
        // 功能：执行本组件的 setRecordDate 操作；其参数来自当前处理的数据和页面状态。
        setRecordDate(savedInstanceState == null ? BmiDates.today()
                // 功能：继续上一行的配置、判断或数据组合；这些参数与上一行共同实现同一项操作。
                : savedInstanceState.getString(STATE_DATE, BmiDates.today()));
        // 功能：登记控件被点击时执行的操作；此处登记监听，用户点击后才进入回调。
        dateET.setOnClickListener(v -> showDatePicker());

        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        View imageView = findViewById(R.id.imageView);
        // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
        if (imageView != null) {
            // 功能：让这里的控件在长按时能够显示已定义的菜单。
            registerForContextMenu(imageView);
        }

        // 功能：更新 profile，使后续操作使用这里确定的新值。
        profile = new ProfilePreferences(this);
        // 功能：创建输入处理器并把当前 Activity 作为 View 传入，供处理器取值和请求显示。
        presenter = new MainPresenter(this, BmiHistoryRepository.getInstance(this));
        // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
        if (savedInstanceState == null) loadPreferences();

        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        findViewById(R.id.historyBtn).setOnClickListener(v ->
                // 功能：准备打开目标 Activity；此处只是建立跳转指令，还没有执行跳转。
                startActivity(new Intent(this, HistoryActivity.class)));

        // 功能：登记控件被点击时执行的操作；此处登记监听，用户点击后才进入回调。
        reportBtn.setOnClickListener(new View.OnClickListener() {
            // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
            @Override
            // 功能：实现 显示输入页面，绑定控件、读取文字、处理页面菜单、保存默认输入并执行页面跳转 所需的 onClick 操作；调用方必须与其参数、返回类型保持一致。
            public void onClick(View v) {
                // 功能：把本次页面事件或传入数据交给 Presenter 的对应方法处理。
                presenter.onReportClicked();
            }
        });

        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        Button aboutBtn = findViewById(R.id.aboutBtn);
        // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
        if (aboutBtn != null) {
            // 功能：登记控件被点击时执行的操作；此处登记监听，用户点击后才进入回调。
            aboutBtn.setOnClickListener(new View.OnClickListener() {
                // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
                @Override
                // 功能：实现 显示输入页面，绑定控件、读取文字、处理页面菜单、保存默认输入并执行页面跳转 所需的 onClick 操作；调用方必须与其参数、返回类型保持一致。
                public void onClick(View v) {
                    // 功能：把本次页面事件或传入数据交给 Presenter 的对应方法处理。
                    presenter.onAboutClicked();
                }
            });
        }

    }

    // ----- Menu & context menu forwarding to the Presenter -----

    // 功能：打开日期选择对话框，让用户补录过去的记录。
    private void showDatePicker() {
        // 功能：声明或准备 dialog，供本组件后续读取、显示或计算使用。
        DatePickerDialog dialog = new DatePickerDialog(this,
                // 功能：执行本组件的  操作；其参数来自当前处理的数据和页面状态。
                (picker, year, month, day) -> setRecordDate(BmiDates.format(year, month, day)),
                // 功能：把十进制整数文字转换成 int；格式不对或超出 int 范围会抛出异常。
                Integer.parseInt(recordDate.substring(0, 4)),
                // 功能：把十进制整数文字转换成 int；格式不对或超出 int 范围会抛出异常。
                Integer.parseInt(recordDate.substring(5, 7)) - 1,
                // 功能：把十进制整数文字转换成 int；格式不对或超出 int 范围会抛出异常。
                Integer.parseInt(recordDate.substring(8, 10)));
        // 功能：设置对话框标题，文字从资源文件读取以支持不同语言。
        dialog.setTitle(R.string.record_date);
        // 功能：执行本组件的 dialog.getDatePicker 操作；其参数来自当前处理的数据和页面状态。
        dialog.getDatePicker().setMaxDate(System.currentTimeMillis());
        // 功能：显示前面配置好的弹窗，用户此时才能在页面看到它。
        dialog.show();
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：保存重建页面时需要恢复的日期或临时状态。
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        // 功能：按约定的 key 准备保存一个字符串字段，读取时必须使用同一个 key。
        outState.putString(STATE_DATE, recordDate);
        // 功能：执行本组件的 super.onSaveInstanceState 操作；其参数来自当前处理的数据和页面状态。
        super.onSaveInstanceState(outState);
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：读取已保存的资料字段或当前日期，供界面恢复与保存使用。
    public String getRecordDate() { return recordDate; }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：检查并更新当前测量日期及其页面文字。
    public void setRecordDate(String date) {
        // 功能：更新 选中的测量日期，使后续操作使用这里确定的新值。
        recordDate = BmiDates.isPastOrToday(date) ? date : BmiDates.today();
        // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
        dateET.setText(recordDate);
        // 功能：执行本组件的 dateET.setContentDescription 操作；其参数来自当前处理的数据和页面状态。
        dateET.setContentDescription(getString(R.string.record_date_value, recordDate)
                // 功能：继续上一行的配置、判断或数据组合；这些参数与上一行共同实现同一项操作。
                + ". " + getString(R.string.record_date_hint));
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
        int id = item.getItemId();
        // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
        if (id == R.id.menu_history) {
            // 功能：准备打开目标 Activity；此处只是建立跳转指令，还没有执行跳转。
            startActivity(new Intent(this, HistoryActivity.class));
            // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
            return true;
        // 功能：执行本组件的 } else if 操作；其参数来自当前处理的数据和页面状态。
        } else if (id == R.id.menu_about) {
            // 功能：把本次页面事件或传入数据交给 Presenter 的对应方法处理。
            presenter.onAboutClicked();
            // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
            return true;
        // 功能：执行本组件的 } else if 操作；其参数来自当前处理的数据和页面状态。
        } else if (id == R.id.menu_exit) {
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
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        // 功能：执行本组件的 super.onCreateContextMenu 操作；其参数来自当前处理的数据和页面状态。
        super.onCreateContextMenu(menu, v, menuInfo);
        // 功能：读取 res/menu 中的菜单项，将 XML 定义变成页面菜单。
        getMenuInflater().inflate(R.menu.menu_context, menu);
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：按长按菜单 ID 转发说明或清空操作。
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        // 功能：取得被点击菜单项的 ID，供后面的分支决定执行哪项功能。
        int id = item.getItemId();
        // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
        if (id == R.id.context_wiki) {
            // 功能：把本次页面事件或传入数据交给 Presenter 的对应方法处理。
            presenter.onContextWikiClicked();
            // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
            return true;
        // 功能：执行本组件的 } else if 操作；其参数来自当前处理的数据和页面状态。
        } else if (id == R.id.context_reset) {
            // 功能：把本次页面事件或传入数据交给 Presenter 的对应方法处理。
            presenter.onContextResetClicked();
            // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
            return true;
        }
        // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
        return super.onContextItemSelected(item);
    }

    // ----- View contract implementations -----

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：读取 Height 对应输入框中的文字并去除首尾空格。
    public String getHeightText() {
        // 功能：读取输入框文字并清除首尾空格；文字仍需经过数字转换和规则检查。
        return heightET.getText().toString().trim();
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：读取 Weight 对应输入框中的文字并去除首尾空格。
    public String getWeightText() {
        // 功能：读取输入框文字并清除首尾空格；文字仍需经过数字转换和规则检查。
        return weightET.getText().toString().trim();
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：读取 Age 对应输入框中的文字并去除首尾空格。
    public String getAgeText() {
        // 功能：读取输入框文字并清除首尾空格；文字仍需经过数字转换和规则检查。
        return ageET.getText().toString().trim();
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：检查性别单选组是否选中一项。
    public boolean isGenderSelected() {
        // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
        return genderGroup.getCheckedRadioButtonId() != -1;
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：按当前选中的单选按钮返回性别标记。
    public String getSelectedGender() {
        // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
        if (!isGenderSelected()) return "";
        // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
        return (genderGroup.getCheckedRadioButtonId() == R.id.radioMale)
                // 功能：继续上一行的配置、判断或数据组合；这些参数与上一行共同实现同一项操作。
                ? BmiModel.MALE : BmiModel.FEMALE;
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：提示必填输入不能为空。
    public void showEmptyWarning() {
        // 功能：弹出短暂提示，让用户知道本次输入或保存出了什么问题。
        Toast.makeText(this, R.string.bmi_warning, Toast.LENGTH_SHORT).show();
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：提示用户选择性别。
    public void showGenderWarning() {
        // 功能：弹出短暂提示，让用户知道本次输入或保存出了什么问题。
        Toast.makeText(this, R.string.bmi_gender_warning, Toast.LENGTH_SHORT).show();
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：提示用户更正不合法的测量输入。
    public void showInvalidWarning() {
        // 功能：弹出短暂提示，让用户知道本次输入或保存出了什么问题。
        Toast.makeText(this, R.string.bmi_invalid_warning, Toast.LENGTH_LONG).show();
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：提示选择今天或过去的有效日期。
    public void showDateWarning() {
        // 功能：弹出短暂提示，让用户知道本次输入或保存出了什么问题。
        Toast.makeText(this, R.string.record_date_warning, Toast.LENGTH_LONG).show();
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：保存期间禁用按钮并更新提示文字，结束时恢复按钮。
    public void showSaving(boolean saving) {
        // 功能：执行本组件的 reportBtn.setEnabled 操作；其参数来自当前处理的数据和页面状态。
        reportBtn.setEnabled(!saving);
        // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
        reportBtn.setText(saving ? R.string.history_saving : R.string.bmi_btn);
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：提示历史记录保存失败。
    public void showSaveError() {
        // 功能：弹出短暂提示，让用户知道本次输入或保存出了什么问题。
        Toast.makeText(this, R.string.history_save_error, Toast.LENGTH_LONG).show();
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
                .setPositiveButton("OK", null)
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
    // 功能：将传入文字写回 Height 对应输入框。
    public void setHeightText(String h) {
        // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
        heightET.setText(h);
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：将传入文字写回 Weight 对应输入框。
    public void setWeightText(String w) {
        // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
        weightET.setText(w);
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：将传入文字写回 Age 对应输入框。
    public void setAgeText(String a) {
        // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
        ageET.setText(a);
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：选中名称对应的单选按钮，恢复之前保存的选择。
    public void selectMale() {
        // 功能：更新单选按钮的选中状态，使界面反映保存或处理后的选择。
        radioMale.setChecked(true);
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：选中名称对应的单选按钮，恢复之前保存的选择。
    public void selectFemale() {
        // 功能：更新单选按钮的选中状态，使界面反映保存或处理后的选择。
        radioFemale.setChecked(true);
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：取消性别单选组的选中项。
    public void clearSelection() {
        // 功能：取消当前单选组的选中项；不会自动清空其他输入框。
        genderGroup.clearCheck();
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：保存本阶段需要记住的输入，把字段放进 Intent，再打开结果页。
    public void openReport(String heightStr, String weightStr, String ageStr, String gender, String date) {
        // 功能：执行本组件的 profile.save 操作；其参数来自当前处理的数据和页面状态。
        profile.save(heightStr, ageStr, gender);
        // 功能：准备打开目标 Activity；此处只是建立跳转指令，还没有执行跳转。
        Intent intent = new Intent(MainActivity.this, ReportActivity.class);
        // 功能：把指定 key 与数据写入页面数据包；接收页必须使用相同 key 和匹配类型。
        intent.putExtra("height", heightStr);
        // 功能：把指定 key 与数据写入页面数据包；接收页必须使用相同 key 和匹配类型。
        intent.putExtra("weight", weightStr);
        // 功能：把指定 key 与数据写入页面数据包；接收页必须使用相同 key 和匹配类型。
        intent.putExtra("age", ageStr);
        // 功能：把指定 key 与数据写入页面数据包；接收页必须使用相同 key 和匹配类型。
        intent.putExtra("gender", gender);
        // 功能：把指定 key 与数据写入页面数据包；接收页必须使用相同 key 和匹配类型。
        intent.putExtra("date", date);
        // 功能：执行前面准备好的 Intent，打开目标页面。
        startActivity(intent);
    }

    // ----- Persistence (view-level concern) -----

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：页面离开前台时保存当前需要保留的输入资料。
    protected void onPause() {
        // 功能：执行本组件的 profile.save 操作；其参数来自当前处理的数据和页面状态。
        profile.save(getHeightText(), getAgeText(), getSelectedGender());
        // 功能：执行本组件的 super.onPause 操作；其参数来自当前处理的数据和页面状态。
        super.onPause();
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：页面销毁时解除 Presenter 对旧页面的引用。
    protected void onDestroy() {
        // 功能：把本次页面事件或传入数据交给 Presenter 的对应方法处理。
        presenter.detach();
        // 功能：执行本组件的 super.onDestroy 操作；其参数来自当前处理的数据和页面状态。
        super.onDestroy();
    }

    // 功能：从 SharedPreferences 读回上次保存的输入并填到页面。
    private void loadPreferences() {
        // 功能：执行本组件的 setHeightText 操作；其参数来自当前处理的数据和页面状态。
        setHeightText(profile.getHeight());
        // 功能：执行本组件的 setAgeText 操作；其参数来自当前处理的数据和页面状态。
        setAgeText(profile.getAge());
        // 功能：声明或准备 性别，供本组件后续读取、显示或计算使用。
        String gender = profile.getGender();
        // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
        if (BmiModel.MALE.equals(gender)) {
            // 功能：执行本组件的 selectMale 操作；其参数来自当前处理的数据和页面状态。
            selectMale();
        // 功能：执行本组件的 } else if 操作；其参数来自当前处理的数据和页面状态。
        } else if (BmiModel.FEMALE.equals(gender)) {
            // 功能：执行本组件的 selectFemale 操作；其参数来自当前处理的数据和页面状态。
            selectFemale();
        }
    }

}
