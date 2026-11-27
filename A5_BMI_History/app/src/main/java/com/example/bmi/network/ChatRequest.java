/*
 * 中文阅读说明：定义发送给 AI 服务的模型名称和消息列表，让 Gson 将对象转换成 JSON。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.bmi.network;

// 功能：导入 List，用于保存有序的消息或历史记录集合；导入本身不会执行该操作。
import java.util.List;

// 功能：定义发送给 AI 服务的模型名称和消息列表，让 Gson 将对象转换成 JSON。
public class ChatRequest {
    // 功能：声明或准备 model，供本组件后续读取、显示或计算使用。
    public String model;
    // 功能：声明或准备 messages，供本组件后续读取、显示或计算使用。
    public List<Message> messages;

    // 功能：构造并初始化此对象，保存调用者传入的页面、上下文、资料或回调，使后续方法能够使用这些依赖。
    public ChatRequest(List<Message> messages) {
        // 功能：更新 messages，使后续操作使用这里确定的新值。
        this.messages = messages;
    }

    // 功能：定义发送给 AI 服务的模型名称和消息列表，让 Gson 将对象转换成 JSON。
    public static class Message {
        // 功能：声明或准备 role，供本组件后续读取、显示或计算使用。
        public String role;
        // 功能：声明或准备 content，供本组件后续读取、显示或计算使用。
        public String content;

        // 功能：实现 定义发送给 AI 服务的模型名称和消息列表，让 Gson 将对象转换成 JSON 所需的 Message 操作；调用方必须与其参数、返回类型保持一致。
        public Message(String role, String content) {
            // 功能：更新 role，使后续操作使用这里确定的新值。
            this.role = role;
            // 功能：更新 content，使后续操作使用这里确定的新值。
            this.content = content;
        }
    }
}
