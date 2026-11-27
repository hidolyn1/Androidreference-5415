/*
 * 中文阅读说明：在后台执行数据库读写，再把成功或失败通知发送回界面线程。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.bmi;

// 功能：导入 Context，用于访问应用资源、偏好文件或数据库所需的上下文；导入本身不会执行该操作。
import android.content.Context;
// 功能：导入 Handler，用于安排任务回到指定线程，仓库中用于通知界面；导入本身不会执行该操作。
import android.os.Handler;
// 功能：导入 Looper，用于取得 Android 主线程的消息循环；导入本身不会执行该操作。
import android.os.Looper;
// 功能：导入 Log，用于记录调试或失败信息，不负责显示页面提示；导入本身不会执行该操作。
import android.util.Log;

// 功能：导入 List，用于保存有序的消息或历史记录集合；导入本身不会执行该操作。
import java.util.List;
// 功能：导入 ExecutorService，用于接收并执行后台任务；导入本身不会执行该操作。
import java.util.concurrent.ExecutorService;
// 功能：导入 Executors，用于创建用于后台数据库操作的工作队列；导入本身不会执行该操作。
import java.util.concurrent.Executors;

/** One connection and one ordered worker for all database work in this process. */
// 功能：在后台执行数据库读写，再把成功或失败通知发送回界面线程。
public final class BmiHistoryRepository implements BmiHistoryStore {
    // 功能：声明或准备 instance，供本组件后续读取、显示或计算使用。
    private static BmiHistoryRepository instance;
    // 功能：声明或准备 SQLite 数据库帮助对象，供本组件后续读取、显示或计算使用。
    private final BmiHistoryDatabase database;
    // 功能：声明或准备 后台任务执行器，供本组件后续读取、显示或计算使用。
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    // 功能：声明或准备 向界面线程发送任务的 Handler，供本组件后续读取、显示或计算使用。
    private final Handler main = new Handler(Looper.getMainLooper());

    // 功能：构造并初始化此对象，保存调用者传入的页面、上下文、资料或回调，使后续方法能够使用这些依赖。
    private BmiHistoryRepository(Context context) {
        // 功能：更新 SQLite 数据库帮助对象，使后续操作使用这里确定的新值。
        database = new BmiHistoryDatabase(context.getApplicationContext());
    }

    // 功能：执行本组件的 public static synchronized BmiHistoryRepository getInstance 操作；其参数来自当前处理的数据和页面状态。
    public static synchronized BmiHistoryRepository getInstance(Context context) {
        // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
        if (instance == null) instance = new BmiHistoryRepository(context);
        // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
        return instance;
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：将记录写入数据库，或提交给后台仓库保存。
    public void save(BmiRecord record, Callback<Void> callback) {
        // 功能：把数据库操作交给后台工作队列，避免在界面线程做读写。
        worker.execute(() -> {
            // 功能：划定可能失败的操作及其错误处理范围，确保当前流程能正确结束或恢复。
            try {
                // 功能：真正调用 SQLite 帮助类，把本次记录写入数据库。
                database.save(record);
                // 功能：将处理结果安排回 Android 界面线程，让回调能安全更新页面。
                main.post(() -> callback.onSuccess(null));
            // 功能：执行本组件的 } catch 操作；其参数来自当前处理的数据和页面状态。
            } catch (RuntimeException error) {
                // 功能：执行本组件的 Log.e 操作；其参数来自当前处理的数据和页面状态。
                Log.e("BmiHistory", "Saving history failed", error);
                // 功能：将处理结果安排回 Android 界面线程，让回调能安全更新页面。
                main.post(callback::onError);
            }
        });
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：请求读取历史；结果通过 onSuccess 或 onError 返回。
    public void load(Callback<List<BmiRecord>> callback) {
        // 功能：把数据库操作交给后台工作队列，避免在界面线程做读写。
        worker.execute(() -> {
            // 功能：划定可能失败的操作及其错误处理范围，确保当前流程能正确结束或恢复。
            try {
                // 功能：从 SQLite 取出按日期排序的全部历史记录。
                List<BmiRecord> records = database.getAll();
                // 功能：将处理结果安排回 Android 界面线程，让回调能安全更新页面。
                main.post(() -> callback.onSuccess(records));
            // 功能：执行本组件的 } catch 操作；其参数来自当前处理的数据和页面状态。
            } catch (RuntimeException error) {
                // 功能：执行本组件的 Log.e 操作；其参数来自当前处理的数据和页面状态。
                Log.e("BmiHistory", "Loading history failed", error);
                // 功能：将处理结果安排回 Android 界面线程，让回调能安全更新页面。
                main.post(callback::onError);
            }
        });
    }
}
