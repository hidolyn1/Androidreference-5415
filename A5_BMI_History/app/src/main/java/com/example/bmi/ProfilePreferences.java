/*
 * 中文阅读说明：通过 SharedPreferences 保存和恢复身高、年龄、性别，体重不作为固定默认值。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.bmi;

// 功能：导入 Context，用于访问应用资源、偏好文件或数据库所需的上下文；导入本身不会执行该操作。
import android.content.Context;
// 功能：导入 SharedPreferences，用于按 key 保存少量输入或默认选项；导入本身不会执行该操作。
import android.content.SharedPreferences;

/** Uses the original preference file so existing profiles are retained. */
// 功能：通过 SharedPreferences 保存和恢复身高、年龄、性别，体重不作为固定默认值。
public final class ProfilePreferences {
    // 功能：声明或准备 保存少量输入资料的偏好文件，供本组件后续读取、显示或计算使用。
    private final SharedPreferences preferences;

    // 功能：构造并初始化此对象，保存调用者传入的页面、上下文、资料或回调，使后续方法能够使用这些依赖。
    public ProfilePreferences(Context context) {
        // 功能：打开应用私有的键值资料文件；这不是保存多条历史记录的 SQLite 表。
        this(context.getSharedPreferences("BMI", Context.MODE_PRIVATE));
    }

    // 功能：执行本组件的 ProfilePreferences 操作；其参数来自当前处理的数据和页面状态。
    ProfilePreferences(SharedPreferences preferences) { this.preferences = preferences; }

    // 功能：读取已保存的资料字段或当前日期，供界面恢复与保存使用。
    public String getHeight() { return preferences.getString("height", ""); }
    // 功能：读取已保存的资料字段或当前日期，供界面恢复与保存使用。
    public String getAge() { return preferences.getString("age", ""); }
    // 功能：读取已保存的资料字段或当前日期，供界面恢复与保存使用。
    public String getGender() { return preferences.getString("gender", ""); }

    // 功能：记住个人资料。
    public void save(String height, String age, String gender) {
        // 功能：按约定的 key 准备保存一个字符串字段，读取时必须使用同一个 key。
        preferences.edit().putString("height", height).putString("age", age)
                // 功能：按约定的 key 准备保存一个字符串字段，读取时必须使用同一个 key。
                .putString("gender", gender).remove("weight").apply();
    }
}
