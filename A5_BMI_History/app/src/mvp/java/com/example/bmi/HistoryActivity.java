/*
 * 中文阅读说明：显示历史摘要、历史列表和折线图，并在页面重新可见时加载最新记录。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.bmi;

// 功能：导入 Bundle，用于保存或读取页面的附加参数与临时状态；导入本身不会执行该操作。
import android.os.Bundle;
// 功能：导入 LayoutInflater，用于当前文件下面明确调用的 LayoutInflater 类型操作；导入本身不会执行该操作。
import android.view.LayoutInflater;
// 功能：导入 MenuItem，用于当前文件下面明确调用的 MenuItem 类型操作；导入本身不会执行该操作。
import android.view.MenuItem;
// 功能：导入 View，用于处理控件事件或作为自定义图表的父类；导入本身不会执行该操作。
import android.view.View;
// 功能：导入 ViewGroup，用于当前文件下面明确调用的 ViewGroup 类型操作；导入本身不会执行该操作。
import android.view.ViewGroup;
// 功能：导入 BaseAdapter，用于当前文件下面明确调用的 BaseAdapter 类型操作；导入本身不会执行该操作。
import android.widget.BaseAdapter;
// 功能：导入 ListView，用于当前文件下面明确调用的 ListView 类型操作；导入本身不会执行该操作。
import android.widget.ListView;
// 功能：导入 TextView，用于显示标签、金额、建议或状态；导入本身不会执行该操作。
import android.widget.TextView;

// 功能：导入 NonNull，用于标注参数或返回值不应为空的约定；导入本身不会执行该操作。
import androidx.annotation.NonNull;
// 功能：导入 AppCompatActivity，用于提供兼容式 Activity 与工具栏菜单能力；导入本身不会执行该操作。
import androidx.appcompat.app.AppCompatActivity;

// 功能：导入 ArrayList，用于创建可逐项加入数据的列表；导入本身不会执行该操作。
import java.util.ArrayList;
// 功能：导入 List，用于保存有序的消息或历史记录集合；导入本身不会执行该操作。
import java.util.List;
// 功能：导入 Locale，用于决定数字、日期和语言相关的格式；导入本身不会执行该操作。
import java.util.Locale;

// 功能：显示历史摘要、历史列表和折线图，并在页面重新可见时加载最新记录。
public final class HistoryActivity extends AppCompatActivity implements HistoryPresenter.View {
    // 功能：声明或准备 处理当前页面操作的 Presenter，供本组件后续读取、显示或计算使用。
    private HistoryPresenter presenter;
    // 功能：声明或准备 header，供本组件后续读取、显示或计算使用。
    private View header;
    // 功能：声明或准备 status，供本组件后续读取、显示或计算使用。
    private TextView status;
    // 功能：声明或准备 list，供本组件后续读取、显示或计算使用。
    private ListView list;
    // 功能：声明或准备 adapter，供本组件后续读取、显示或计算使用。
    private final RecordsAdapter adapter = new RecordsAdapter();

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：创建页面时加载 XML、绑定控件和设置点击事件；数据库类中则建立数据表。
    protected void onCreate(Bundle state) {
        // 功能：先执行 Activity 父类的页面创建逻辑。
        super.onCreate(state);
        // 功能：把这里指定的布局显示到当前页面；之后才能寻找其中的控件。
        setContentView(R.layout.activity_history);
        // 功能：执行本组件的 setTitle 操作；其参数来自当前处理的数据和页面状态。
        setTitle(R.string.history_title);
        // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        status = findViewById(R.id.historyStatus);
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        list = findViewById(R.id.historyList);
        // 功能：更新 header，使后续操作使用这里确定的新值。
        header = getLayoutInflater().inflate(R.layout.history_header, list, false);
        // 功能：执行本组件的 list.addHeaderView 操作；其参数来自当前处理的数据和页面状态。
        list.addHeaderView(header, null, false);
        // 功能：执行本组件的 list.setAdapter 操作；其参数来自当前处理的数据和页面状态。
        list.setAdapter(adapter);
        // 功能：更新 处理当前页面操作的 Presenter，使后续操作使用这里确定的新值。
        presenter = new HistoryPresenter(this, BmiHistoryRepository.getInstance(this));
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        findViewById(R.id.historyRetry).setOnClickListener(v -> presenter.load());
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：历史页开始可见时重新读取记录，确保返回页面后看到最新数据。
    protected void onStart() {
        // 功能：执行本组件的 super.onStart 操作；其参数来自当前处理的数据和页面状态。
        super.onStart();
        // 功能：把本次页面事件或传入数据交给 Presenter 的对应方法处理。
        presenter.load();
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：让历史页显示正在加载的状态。
    public void showLoading() {
        // 功能：执行本组件的 status.setVisibility 操作；其参数来自当前处理的数据和页面状态。
        status.setVisibility(View.VISIBLE);
        // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
        status.setText(R.string.history_loading);
        // 功能：执行本组件的 list.setVisibility 操作；其参数来自当前处理的数据和页面状态。
        list.setVisibility(View.GONE);
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        findViewById(R.id.historyRetry).setVisibility(View.GONE);
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：把历史数据更新到摘要、列表和折线图。
    public void showRecords(List<BmiRecord> records) {
        // 功能：检查输入或集合是否为空；此处空值分支与后面的提示、返回共同阻止无效操作。
        if (records.isEmpty()) {
            // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
            status.setText(R.string.history_empty);
            // 功能：执行本组件的 status.setVisibility 操作；其参数来自当前处理的数据和页面状态。
            status.setVisibility(View.VISIBLE);
            // 功能：执行本组件的 list.setVisibility 操作；其参数来自当前处理的数据和页面状态。
            list.setVisibility(View.GONE);
            // 功能：结束当前方法，阻止错误输入继续执行后面的跳转、保存或计算。
            return;
        }
        // 功能：执行本组件的 status.setVisibility 操作；其参数来自当前处理的数据和页面状态。
        status.setVisibility(View.GONE);
        // 功能：执行本组件的 list.setVisibility 操作；其参数来自当前处理的数据和页面状态。
        list.setVisibility(View.VISIBLE);
        // 功能：声明或准备 latest，供本组件后续读取、显示或计算使用。
        BmiRecord latest = records.get(records.size() - 1);
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        ((TextView) header.findViewById(R.id.historyLatest)).setText(format(latest.bmi));
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        ((TextView) header.findViewById(R.id.historyLatestDate)).setText(latest.date);
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        ((TextView) header.findViewById(R.id.historyChange)).setText(records.size() < 2
                // 功能：继续上一行的配置、判断或数据组合；这些参数与上一行共同实现同一项操作。
                ? getString(R.string.history_no_change)
                // 功能：继续上一行的配置、判断或数据组合；这些参数与上一行共同实现同一项操作。
                : String.format(Locale.getDefault(), "%+.2f", latest.bmi - records.get(0).bmi));
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        ((TextView) header.findViewById(R.id.historyDays)).setText(
                // 功能：执行本组件的 getResources 操作；其参数来自当前处理的数据和页面状态。
                getResources().getQuantityString(R.plurals.history_days, records.size(), records.size()));
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        ((TextView) header.findViewById(R.id.historyDateRange)).setText(
                // 功能：执行本组件的 getString 操作；其参数来自当前处理的数据和页面状态。
                getString(R.string.history_date_range, records.get(0).date, latest.date));
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        ((BmiTrendView) header.findViewById(R.id.historyChart)).setRecords(records);
        // 功能：执行本组件的 adapter.records = new ArrayList<> 操作；其参数来自当前处理的数据和页面状态。
        adapter.records = new ArrayList<>(records);
        // 功能：执行本组件的 adapter.notifyDataSetChanged 操作；其参数来自当前处理的数据和页面状态。
        adapter.notifyDataSetChanged();
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：让历史页显示加载失败和重试入口。
    public void showLoadError() {
        // 功能：把格式化后的文字或资源内容显示到目标 TextView / 输入框。
        status.setText(R.string.history_load_error);
        // 功能：执行本组件的 status.setVisibility 操作；其参数来自当前处理的数据和页面状态。
        status.setVisibility(View.VISIBLE);
        // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
        findViewById(R.id.historyRetry).setVisibility(View.VISIBLE);
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：根据被选中的菜单 ID 调用说明、退出或历史入口。
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        // 功能：取得被点击菜单项的 ID，供后面的分支决定执行哪项功能。
        if (item.getItemId() == android.R.id.home) {
            // 功能：关闭当前 Activity，让系统按返回栈切换页面。
            finish();
            // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
            return true;
        }
        // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
        return super.onOptionsItemSelected(item);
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

    // 功能：将年、月、日转成 yyyy-MM-dd 日期文字。
    private String format(double value) {
        // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
        return String.format(Locale.getDefault(), "%.2f", value);
    }

    // 功能：显示历史摘要、历史列表和折线图，并在页面重新可见时加载最新记录。
    private final class RecordsAdapter extends BaseAdapter {
        // 功能：声明或准备 历史记录列表，供本组件后续读取、显示或计算使用。
        private List<BmiRecord> records = new ArrayList<>();
        // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
        @Override public int getCount() { return records.size(); }
        // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
        @Override public BmiRecord getItem(int position) { return records.get(records.size() - 1 - position); }
        // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
        @Override public long getItemId(int position) { return position; }

        // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
        @Override
        // 功能：实现 显示历史摘要、历史列表和折线图，并在页面重新可见时加载最新记录 所需的 getView 操作；调用方必须与其参数、返回类型保持一致。
        public View getView(int position, View recycled, ViewGroup parent) {
            // 功能：声明或准备 row，供本组件后续读取、显示或计算使用。
            View row = recycled == null ? LayoutInflater.from(HistoryActivity.this)
                    // 功能：继续上一行的配置、判断或数据组合；这些参数与上一行共同实现同一项操作。
                    .inflate(R.layout.history_row, parent, false) : recycled;
            // 功能：声明或准备 一条测量记录，供本组件后续读取、显示或计算使用。
            BmiRecord record = getItem(position);
            // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
            ((TextView) row.findViewById(R.id.historyRowDate)).setText(record.date);
            // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
            ((TextView) row.findViewById(R.id.historyRowDetails)).setText(
                    // 功能：执行本组件的 getString 操作；其参数来自当前处理的数据和页面状态。
                    getString(R.string.history_row_details, record.weight, record.height));
            // 功能：从当前横屏或竖屏布局查找对应 ID 的控件；两套布局都要提供 Java 使用的 ID。
            ((TextView) row.findViewById(R.id.historyRowBmi)).setText(
                    // 功能：执行本组件的 getString 操作；其参数来自当前处理的数据和页面状态。
                    getString(R.string.history_row_bmi, record.bmi));
            // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
            return row;
        }
    }
}
