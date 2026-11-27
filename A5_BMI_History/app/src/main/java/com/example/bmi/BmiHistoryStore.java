/*
 * 中文阅读说明：声明历史记录的保存、读取方法及成功失败回调，供 Presenter 使用。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.bmi;

// 功能：导入 List，用于保存有序的消息或历史记录集合；导入本身不会执行该操作。
import java.util.List;

// 功能：声明历史记录的保存、读取方法及成功失败回调，供 Presenter 使用。
public interface BmiHistoryStore {
    // 功能：声明异步任务完成时要通知调用方的方法，成功和失败分别进入不同回调。
    interface Callback<T> {
        // 功能：在接口中约定 onSuccess 能力：接收异步操作成功通知，继续显示数据或执行页面跳转；具体实现写在对应类中。
        void onSuccess(T result);
        // 功能：在接口中约定 onError 能力：接收异步存储失败通知并让页面显示错误；具体实现写在对应类中。
        void onError();
    }
    // 功能：在接口中约定 save 能力：将记录写入数据库，或提交给后台仓库保存；具体实现写在对应类中。
    void save(BmiRecord record, Callback<Void> callback);
    // 功能：在接口中约定 load 能力：请求读取历史；结果通过 onSuccess 或 onError 返回；具体实现写在对应类中。
    void load(Callback<List<BmiRecord>> callback);
}
