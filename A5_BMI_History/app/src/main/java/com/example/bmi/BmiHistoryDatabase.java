/*
 * 中文阅读说明：创建 SQLite 表，按日期保存或替换记录，再按日期顺序读取全部历史。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.bmi;

// 功能：导入 ContentValues，用于把列名与要写入数据库的值对应；导入本身不会执行该操作。
import android.content.ContentValues;
// 功能：导入 Context，用于访问应用资源、偏好文件或数据库所需的上下文；导入本身不会执行该操作。
import android.content.Context;
// 功能：导入 Cursor，用于逐行读取数据库查询结果；导入本身不会执行该操作。
import android.database.Cursor;
// 功能：导入 SQLiteDatabase，用于执行建表、插入和查询等数据库操作；导入本身不会执行该操作。
import android.database.sqlite.SQLiteDatabase;
// 功能：导入 SQLiteException，用于当前文件下面明确调用的 SQLiteException 类型操作；导入本身不会执行该操作。
import android.database.sqlite.SQLiteException;
// 功能：导入 SQLiteOpenHelper，用于管理 SQLite 数据库创建和升级；导入本身不会执行该操作。
import android.database.sqlite.SQLiteOpenHelper;

// 功能：导入 ArrayList，用于创建可逐项加入数据的列表；导入本身不会执行该操作。
import java.util.ArrayList;
// 功能：导入 List，用于保存有序的消息或历史记录集合；导入本身不会执行该操作。
import java.util.List;

// 功能：创建 SQLite 表，按日期保存或替换记录，再按日期顺序读取全部历史。
public final class BmiHistoryDatabase extends SQLiteOpenHelper {
    // 功能：声明或准备 TABLE，供本组件后续读取、显示或计算使用。
    private static final String TABLE = "bmi_history";

    // 功能：构造并初始化此对象，保存调用者传入的页面、上下文、资料或回调，使后续方法能够使用这些依赖。
    public BmiHistoryDatabase(Context context) {
        // 功能：执行本组件的 this 操作；其参数来自当前处理的数据和页面状态。
        this(context, "bmi_history.db");
    }

    // A separate database name lets instrumentation tests avoid personal history.
    // 功能：执行本组件的 BmiHistoryDatabase 操作；其参数来自当前处理的数据和页面状态。
    BmiHistoryDatabase(Context context, String databaseName) {
        // 功能：执行本组件的 super 操作；其参数来自当前处理的数据和页面状态。
        super(context, databaseName, null, 1);
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：创建页面时加载 XML、绑定控件和设置点击事件；数据库类中则建立数据表。
    public void onCreate(SQLiteDatabase db) {
        // 功能：首次建立历史表，下面的列名和类型决定每条记录包含什么数据。
        db.execSQL("CREATE TABLE " + TABLE + " ("
                // 功能：将 date 设为唯一主键，使一份日期只对应一条历史记录。
                + "date TEXT PRIMARY KEY NOT NULL, recorded_at INTEGER NOT NULL, "
                // 功能：继续上一行的配置、判断或数据组合；这些参数与上一行共同实现同一项操作。
                + "height REAL NOT NULL, weight REAL NOT NULL, age INTEGER NOT NULL, "
                // 功能：继续上一行的配置、判断或数据组合；这些参数与上一行共同实现同一项操作。
                + "gender TEXT NOT NULL, bmi REAL NOT NULL)");
    }

    // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
    @Override
    // 功能：处理数据库版本变化；本版本未定义迁移时抛错，不静默删除历史。
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Version 1 has no migrations. Never silently discard the user's history.
        // 功能：拒绝无法继续的输入或操作，把具体失败原因交给调用方处理。
        throw new SQLiteException("No migration from " + oldVersion + " to " + newVersion);
    }

    // 功能：将记录写入数据库，或提交给后台仓库保存。
    public void save(BmiRecord record) {
        // 功能：声明或准备 存放数据库列名和值的容器，供本组件后续读取、显示或计算使用。
        ContentValues values = new ContentValues();
        // 功能：把记录中的字段与 SQLite 列名对应，列名必须与建表 SQL 一致。
        values.put("date", record.date);
        // 功能：把记录中的字段与 SQLite 列名对应，列名必须与建表 SQL 一致。
        values.put("recorded_at", record.recordedAt);
        // 功能：把记录中的字段与 SQLite 列名对应，列名必须与建表 SQL 一致。
        values.put("height", record.height);
        // 功能：把记录中的字段与 SQLite 列名对应，列名必须与建表 SQL 一致。
        values.put("weight", record.weight);
        // 功能：把记录中的字段与 SQLite 列名对应，列名必须与建表 SQL 一致。
        values.put("age", record.age);
        // 功能：把记录中的字段与 SQLite 列名对应，列名必须与建表 SQL 一致。
        values.put("gender", record.gender);
        // 功能：把记录中的字段与 SQLite 列名对应，列名必须与建表 SQL 一致。
        values.put("bmi", record.bmi);
        // The selected date is unique: recalculating it atomically replaces that day's row.
        // 功能：把这一组列和值写入表，并按指定冲突策略处理重复主键。
        long result = getWritableDatabase().insertWithOnConflict(TABLE, null, values,
                // 功能：日期主键重复时替换当天旧记录，实现同一天只保留最后保存的一次。
                SQLiteDatabase.CONFLICT_REPLACE);
        // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
        if (result == -1) {
            // 功能：拒绝无法继续的输入或操作，把具体失败原因交给调用方处理。
            throw new SQLiteException("Could not save BMI result");
        }
    }

    // 功能：逐行读取历史记录并按 date ASC 从早到晚返回。
    public List<BmiRecord> getAll() {
        // 功能：声明或准备 历史记录列表，供本组件后续读取、显示或计算使用。
        List<BmiRecord> records = new ArrayList<>();
        // 功能：划定可能失败的操作及其错误处理范围，确保当前流程能正确结束或恢复。
        try (Cursor cursor = getReadableDatabase().query(TABLE,
                new String[]{"date", "recorded_at", "height", "weight", "age", "gender", "bmi"},
                // 功能：按日期从早到晚排列，保证历史列表和折线图使用一致的时间顺序。
                null, null, null, null, "date ASC")) {
            // 功能：移动到查询结果的下一行，循环中逐条还原测量记录。
            while (cursor.moveToNext()) {
                // 功能：按查询列的顺序取回字段；下标和读取类型必须与查询列对应。
                records.add(new BmiRecord(cursor.getString(0), cursor.getLong(1),
                        // 功能：按查询列的顺序取回字段；下标和读取类型必须与查询列对应。
                        cursor.getDouble(2), cursor.getDouble(3), cursor.getInt(4),
                        // 功能：按查询列的顺序取回字段；下标和读取类型必须与查询列对应。
                        cursor.getString(5), cursor.getDouble(6)));
            }
        }
        // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
        return records;
    }
}
