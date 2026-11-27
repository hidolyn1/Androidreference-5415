/*
 * 中文阅读说明：使用 Canvas、Paint 和 Path 绘制按真实日间距排列的 BMI 折线图。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.bmi;

// 功能：导入 Context，用于访问应用资源、偏好文件或数据库所需的上下文；导入本身不会执行该操作。
import android.content.Context;
// 功能：导入 Canvas，用于在自定义 View 上绘制图表；导入本身不会执行该操作。
import android.graphics.Canvas;
// 功能：导入 Paint，用于设置绘图颜色、线宽、字号等；导入本身不会执行该操作。
import android.graphics.Paint;
// 功能：导入 Path，用于连接折线图的数据点；导入本身不会执行该操作。
import android.graphics.Path;
// 功能：导入 AttributeSet，用于接收 XML 中传给自定义 View 的属性；导入本身不会执行该操作。
import android.util.AttributeSet;
// 功能：导入 View，用于处理控件事件或作为自定义图表的父类；导入本身不会执行该操作。
import android.view.View;

// 功能：导入 ContextCompat，用于当前文件下面明确调用的 ContextCompat 类型操作；导入本身不会执行该操作。
import androidx.core.content.ContextCompat;

// 功能：导入 ArrayList，用于创建可逐项加入数据的列表；导入本身不会执行该操作。
import java.util.ArrayList;
// 功能：导入 List，用于保存有序的消息或历史记录集合；导入本身不会执行该操作。
import java.util.List;
// 功能：导入 Locale，用于决定数字、日期和语言相关的格式；导入本身不会执行该操作。
import java.util.Locale;

/** A dependency-free line chart. Horizontal distances represent actual calendar days. */
// 功能：使用 Canvas、Paint 和 Path 绘制按真实日间距排列的 BMI 折线图。
public final class BmiTrendView extends View {
    // 功能：声明或准备 绘制图表的画笔，供本组件后续读取、显示或计算使用。
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    // 功能：声明或准备 连接图表数据点的路径，供本组件后续读取、显示或计算使用。
    private final Path line = new Path();
    // 功能：声明或准备 历史记录列表，供本组件后续读取、显示或计算使用。
    private List<BmiRecord> records = new ArrayList<>();

    // 功能：构造并初始化此对象，保存调用者传入的页面、上下文、资料或回调，使后续方法能够使用这些依赖。
    public BmiTrendView(Context context, AttributeSet attrs) {
        // 功能：执行本组件的 super 操作；其参数来自当前处理的数据和页面状态。
        super(context, attrs);
        // 功能：执行本组件的 setImportantForAccessibility 操作；其参数来自当前处理的数据和页面状态。
        setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_YES);
    }

    // 功能：复制要绘制的记录，更新无障碍描述并请求重新绘制。
    public void setRecords(List<BmiRecord> records) {
        // 功能：更新 历史记录列表，使后续操作使用这里确定的新值。
        this.records = new ArrayList<>(records);
        // 功能：检查输入或集合是否为空；此处空值分支与后面的提示、返回共同阻止无效操作。
        if (!records.isEmpty()) {
            // 功能：执行本组件的 setContentDescription 操作；其参数来自当前处理的数据和页面状态。
            setContentDescription(getResources().getQuantityString(R.plurals.history_chart_description, records.size(),
                    // 功能：执行本组件的 records.size 操作；其参数来自当前处理的数据和页面状态。
                    records.size(), records.get(0).date, records.get(records.size() - 1).date,
                    // 功能：执行本组件的 records.get 操作；其参数来自当前处理的数据和页面状态。
                    records.get(records.size() - 1).bmi));
        } else {
            // 功能：执行本组件的 setContentDescription 操作；其参数来自当前处理的数据和页面状态。
            setContentDescription(getContext().getString(R.string.history_empty));
        }
        // 功能：通知 Android 重新测量与安排此 View 的大小。
        requestLayout();
        // 功能：请求 Android 重新调用绘图流程，使新记录反映到折线图。
        invalidate();
    }

    // 功能：把 dp 单位换算成当前屏幕实际像素。
    private float dp(float value) { return value * getResources().getDisplayMetrics().density; }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：确定图表需要的宽高，记录较多时允许更宽的绘图区域。
    protected void onMeasure(int widthSpec, int heightSpec) {
        // 功能：声明或准备 desiredWidth，供本组件后续读取、显示或计算使用。
        int desiredWidth = (int) dp(records.size() <= 31 ? 320
                // 功能：继续上一行的配置、判断或数据组合；这些参数与上一行共同实现同一项操作。
                : Math.min(12000, records.size() * 40 + 80));
        // 功能：执行本组件的 setMeasuredDimension 操作；其参数来自当前处理的数据和页面状态。
        setMeasuredDimension(resolveSize(desiredWidth, widthSpec), resolveSize((int) dp(250), heightSpec));
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：根据每条记录的日期和 BMI 计算坐标，再画刻度、连线、圆点和标签。
    protected void onDraw(Canvas canvas) {
        // 功能：执行本组件的 super.onDraw 操作；其参数来自当前处理的数据和页面状态。
        super.onDraw(canvas);
        // 功能：检查输入或集合是否为空；此处空值分支与后面的提示、返回共同阻止无效操作。
        if (records.isEmpty()) return;
        // 功能：声明或准备 left，供本组件后续读取、显示或计算使用。
        float left = dp(48), right = getWidth() - dp(24);
        // 功能：声明或准备 top，供本组件后续读取、显示或计算使用。
        float top = dp(30), bottom = getHeight() - dp(38);
        // 功能：结束当前方法，阻止错误输入继续执行后面的跳转、保存或计算。
        if (right <= left || bottom <= top) return;
        // 功能：声明或准备 min，供本组件后续读取、显示或计算使用。
        double min = records.get(0).bmi, max = min;
        // 功能：逐个处理这里的记录、刻度或测试样例，完成下方循环操作。
        for (BmiRecord record : records) {
            // 功能：更新 min，使后续操作使用这里确定的新值。
            min = Math.min(min, record.bmi);
            // 功能：更新 max，使后续操作使用这里确定的新值。
            max = Math.max(max, record.bmi);
        }
        // 功能：声明或准备 padding，供本组件后续读取、显示或计算使用。
        double padding = Math.max(1, (max - min) * .2);
        // 功能：取得不大于当前数值的整数，用于本处年龄整数检查或图表刻度范围。
        min = Math.max(0, Math.floor(min - padding));
        // 功能：更新 max，使后续操作使用这里确定的新值。
        max = Math.ceil(max + padding);
        // 功能：声明或准备 range，供本组件后续读取、显示或计算使用。
        double range = max - min;
        // 功能：配置接下来绘制的颜色、线宽、字号或对齐方式。
        paint.setTextSize(12 * getResources().getDisplayMetrics().scaledDensity);
        // 功能：配置接下来绘制的颜色、线宽、字号或对齐方式。
        paint.setTypeface(android.graphics.Typeface.DEFAULT);
        // 功能：逐个处理这里的记录、刻度或测试样例，完成下方循环操作。
        for (int tick = 0; tick <= 4; tick++) {
            // 功能：声明或准备 y，供本组件后续读取、显示或计算使用。
            float y = bottom - (bottom - top) * tick / 4f;
            // 功能：配置接下来绘制的颜色、线宽、字号或对齐方式。
            paint.setColor(ContextCompat.getColor(getContext(), R.color.history_grid));
            // 功能：配置接下来绘制的颜色、线宽、字号或对齐方式。
            paint.setStrokeWidth(dp(1));
            // 功能：在图表画布上绘制当前网格、文字、数据点或折线。
            canvas.drawLine(left, y, right, y, paint);
            // 功能：配置接下来绘制的颜色、线宽、字号或对齐方式。
            paint.setColor(ContextCompat.getColor(getContext(), R.color.history_muted));
            // 功能：配置接下来绘制的颜色、线宽、字号或对齐方式。
            paint.setTextAlign(Paint.Align.RIGHT);
            // 功能：在图表画布上绘制当前网格、文字、数据点或折线。
            canvas.drawText(String.format(Locale.getDefault(), "%.1f", min + range * tick / 4),
                    // 功能：执行本组件的 left - dp 操作；其参数来自当前处理的数据和页面状态。
                    left - dp(8), y + dp(4), paint);
        }
        // 功能：声明或准备 start，供本组件后续读取、显示或计算使用。
        long start = records.get(0).getDayIndex();
        // 功能：声明或准备 span，供本组件后续读取、显示或计算使用。
        long span = records.get(records.size() - 1).getDayIndex() - start;
        // 功能：执行本组件的 line.reset 操作；其参数来自当前处理的数据和页面状态。
        line.reset();
        // 功能：声明或准备 lastLabelRight，供本组件后续读取、显示或计算使用。
        float lastLabelRight = -Float.MAX_VALUE;
        // 功能：逐个处理这里的记录、刻度或测试样例，完成下方循环操作。
        for (int i = 0; i < records.size(); i++) {
            // 功能：声明或准备 一条测量记录，供本组件后续读取、显示或计算使用。
            BmiRecord record = records.get(i);
            // 功能：声明或准备 x，供本组件后续读取、显示或计算使用。
            float x = span == 0 ? (left + right) / 2
                    // 功能：继续上一行的配置、判断或数据组合；这些参数与上一行共同实现同一项操作。
                    : left + (right - left) * (record.getDayIndex() - start) / span;
            // 功能：声明或准备 y，供本组件后续读取、显示或计算使用。
            float y = bottom - (float) ((record.bmi - min) / range) * (bottom - top);
            // 功能：把折线路径的起点移到第一个数据点。
            if (i == 0) line.moveTo(x, y); else line.lineTo(x, y);
            // 功能：声明或准备 label，供本组件后续读取、显示或计算使用。
            String label = record.date.substring(5).replace('-', '/');
            // 功能：声明或准备 halfLabel，供本组件后续读取、显示或计算使用。
            float halfLabel = paint.measureText(label) / 2;
            // Leave space for the final date even when samples are close together.
            // 功能：声明或准备 fitsBeforeLast，供本组件后续读取、显示或计算使用。
            boolean fitsBeforeLast = i == records.size() - 1 || x + halfLabel < right - dp(48);
            // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
            if (x - halfLabel > lastLabelRight + dp(12) && fitsBeforeLast) {
                // 功能：配置接下来绘制的颜色、线宽、字号或对齐方式。
                paint.setTextAlign(Paint.Align.CENTER);
                // 功能：配置接下来绘制的颜色、线宽、字号或对齐方式。
                paint.setColor(ContextCompat.getColor(getContext(), R.color.history_muted));
                // 功能：在图表画布上绘制当前网格、文字、数据点或折线。
                canvas.drawText(label, x, bottom + dp(24), paint);
                // 功能：更新 lastLabelRight，使后续操作使用这里确定的新值。
                lastLabelRight = x + halfLabel;
            }
        }
        // 功能：配置接下来绘制的颜色、线宽、字号或对齐方式。
        paint.setStyle(Paint.Style.STROKE);
        // 功能：配置接下来绘制的颜色、线宽、字号或对齐方式。
        paint.setStrokeJoin(Paint.Join.ROUND);
        // 功能：配置接下来绘制的颜色、线宽、字号或对齐方式。
        paint.setStrokeWidth(dp(3));
        // 功能：配置接下来绘制的颜色、线宽、字号或对齐方式。
        paint.setColor(ContextCompat.getColor(getContext(), R.color.history_line));
        // 功能：在图表画布上绘制当前网格、文字、数据点或折线。
        canvas.drawPath(line, paint);
        // 功能：配置接下来绘制的颜色、线宽、字号或对齐方式。
        paint.setStyle(Paint.Style.FILL);
        // 功能：逐个处理这里的记录、刻度或测试样例，完成下方循环操作。
        for (BmiRecord record : records) {
            // 功能：声明或准备 x，供本组件后续读取、显示或计算使用。
            float x = span == 0 ? (left + right) / 2
                    // 功能：继续上一行的配置、判断或数据组合；这些参数与上一行共同实现同一项操作。
                    : left + (right - left) * (record.getDayIndex() - start) / span;
            // 功能：声明或准备 y，供本组件后续读取、显示或计算使用。
            float y = bottom - (float) ((record.bmi - min) / range) * (bottom - top);
            // 功能：配置接下来绘制的颜色、线宽、字号或对齐方式。
            paint.setColor(ContextCompat.getColor(getContext(), R.color.history_line));
            // 功能：在图表画布上绘制当前网格、文字、数据点或折线。
            canvas.drawCircle(x, y, dp(records.size() > 15 ? 3 : 4), paint);
        }
        // A single point remains useful before a multi-day trend exists.
        // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
        if (records.size() == 1) {
            // 功能：配置接下来绘制的颜色、线宽、字号或对齐方式。
            paint.setTextAlign(Paint.Align.CENTER);
            // 功能：在图表画布上绘制当前网格、文字、数据点或折线。
            canvas.drawText(String.format(Locale.getDefault(), "%.2f", records.get(0).bmi),
                    // 功能：执行本组件的  操作；其参数来自当前处理的数据和页面状态。
                    (left + right) / 2, bottom - (float) ((records.get(0).bmi - min) / range)
                            * (bottom - top) - dp(12), paint);
        }
    }
}
