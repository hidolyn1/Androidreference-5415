/*
 * 中文阅读说明：显示输入页面，绑定控件、读取文字、处理页面菜单、保存默认输入并执行页面跳转。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.bmi;

// 功能：导入 Intent，用于在 Activity 之间跳转并传递参数；导入本身不会执行该操作。
import android.content.Intent;
// 功能：导入 SharedPreferences，用于按 key 保存少量输入或默认选项；导入本身不会执行该操作。
import android.content.SharedPreferences;
// 功能：导入 Bundle，用于保存或读取页面的附加参数与临时状态；导入本身不会执行该操作。
import android.os.Bundle;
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
// 功能：导入 AppCompatActivity，用于提供兼容式 Activity 与工具栏菜单能力；导入本身不会执行该操作。
import androidx.appcompat.app.AppCompatActivity;

// 功能：显示输入页面，绑定控件、读取文字、处理页面菜单、保存默认输入并执行页面跳转。
public class MainActivity extends AppCompatActivity {

    // 功能：声明或准备 身高输入框，供本组件后续读取、显示或计算使用。
    private EditText heightET, weightET, ageET;
    // 功能：声明或准备 genderGroup，供本组件后续读取、显示或计算使用。
    private RadioGroup genderGroup;
    // 功能：声明或准备 radioMale，供本组件后续读取、显示或计算使用。
    private RadioButton radioMale, radioFemale;
    // 功能：声明或准备 reportBtn，供本组件后续读取、显示或计算使用。
    private Button reportBtn;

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

        // 功能：登记控件被点击时执行的操作；此处登记监听，用户点击后才进入回调。
        reportBtn.setOnClickListener(new View.OnClickListener() {
            // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
            @Override
            // 功能：实现 显示输入页面，绑定控件、读取文字、处理页面菜单、保存默认输入并执行页面跳转 所需的 onClick 操作；调用方必须与其参数、返回类型保持一致。
            public void onClick(View v) {
                // 功能：读取输入框文字并清除首尾空格；文字仍需经过数字转换和规则检查。
                String heightStr = heightET.getText().toString().trim();
                // 功能：读取输入框文字并清除首尾空格；文字仍需经过数字转换和规则检查。
                String weightStr = weightET.getText().toString().trim();
                // 功能：读取输入框文字并清除首尾空格；文字仍需经过数字转换和规则检查。
                String ageStr = ageET.getText().toString().trim();

                // 功能：检查输入或集合是否为空；此处空值分支与后面的提示、返回共同阻止无效操作。
                if (heightStr.isEmpty() || weightStr.isEmpty() || ageStr.isEmpty()) {
                    // 功能：弹出短暂提示，让用户知道本次输入或保存出了什么问题。
                    Toast.makeText(MainActivity.this, R.string.bmi_warning, Toast.LENGTH_SHORT).show();
                    // 功能：结束当前方法，阻止错误输入继续执行后面的跳转、保存或计算。
                    return;
                }

                // 功能：声明或准备 selectedGenderId，供本组件后续读取、显示或计算使用。
                int selectedGenderId = genderGroup.getCheckedRadioButtonId();
                // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
                if (selectedGenderId == -1) {
                    // 功能：弹出短暂提示，让用户知道本次输入或保存出了什么问题。
                    Toast.makeText(MainActivity.this, R.string.bmi_gender_warning, Toast.LENGTH_SHORT).show();
                    // 功能：结束当前方法，阻止错误输入继续执行后面的跳转、保存或计算。
                    return;
                }

                // 功能：声明或准备 性别，供本组件后续读取、显示或计算使用。
                String gender = (selectedGenderId == R.id.radioMale) ? "Male" : "Female";

                // 功能：执行本组件的 savePreferences 操作；其参数来自当前处理的数据和页面状态。
                savePreferences(heightStr, weightStr, ageStr, gender);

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
                // 功能：执行前面准备好的 Intent，打开目标页面。
                startActivity(intent);
            }
        });
    }

    // 功能：把当前输入按键值写入 SharedPreferences，供下次进入页面恢复。
    public void savePreferences(String h, String w, String a, String g) {
        // 功能：打开应用私有的键值资料文件；这不是保存多条历史记录的 SQLite 表。
        SharedPreferences pref = getSharedPreferences("BMI", MODE_PRIVATE);
        // 功能：执行本组件的 pref.edit 操作；其参数来自当前处理的数据和页面状态。
        pref.edit()
                // 功能：按约定的 key 准备保存一个字符串字段，读取时必须使用同一个 key。
                .putString("height", h)
                // 功能：按约定的 key 准备保存一个字符串字段，读取时必须使用同一个 key。
                .putString("weight", w)
                // 功能：按约定的 key 准备保存一个字符串字段，读取时必须使用同一个 key。
                .putString("age", a)
                // 功能：按约定的 key 准备保存一个字符串字段，读取时必须使用同一个 key。
                .putString("gender", g)
                // 功能：提交偏好更改，令之后打开应用能够恢复这些字段。
                .apply();
    }

    // 功能：从 SharedPreferences 读回上次保存的输入并填到页面。
    public void loadPreferences() {
        // 功能：打开应用私有的键值资料文件；这不是保存多条历史记录的 SQLite 表。
        SharedPreferences pref = getSharedPreferences("BMI", MODE_PRIVATE);
        // 功能：读回上次保存的字符串；key 不存在时采用这里指定的默认值。
        heightET.setText(pref.getString("height", ""));
        // 功能：读回上次保存的字符串；key 不存在时采用这里指定的默认值。
        weightET.setText(pref.getString("weight", ""));
        // 功能：读回上次保存的字符串；key 不存在时采用这里指定的默认值。
        ageET.setText(pref.getString("age", ""));

        // 功能：读回上次保存的字符串；key 不存在时采用这里指定的默认值。
        String gender = pref.getString("gender", "");
        // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
        if ("Male".equals(gender)) {
            // 功能：更新单选按钮的选中状态，使界面反映保存或处理后的选择。
            radioMale.setChecked(true);
        // 功能：执行本组件的 } else if 操作；其参数来自当前处理的数据和页面状态。
        } else if ("Female".equals(gender)) {
            // 功能：更新单选按钮的选中状态，使界面反映保存或处理后的选择。
            radioFemale.setChecked(true);
        }
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：输入页开始可见时恢复默认输入；本版本的恢复标记决定是否重复恢复。
    protected void onStart() {
        // 功能：执行本组件的 super.onStart 操作；其参数来自当前处理的数据和页面状态。
        super.onStart();
        // 功能：执行本组件的 loadPreferences 操作；其参数来自当前处理的数据和页面状态。
        loadPreferences();
    }
}
