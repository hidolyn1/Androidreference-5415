/*
 * 中文阅读说明：定义 AI 服务返回的数据结构，让 Gson 将 JSON 转成可读取的回答或错误对象。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.bmi.network;

// 功能：导入 List，用于保存有序的消息或历史记录集合；导入本身不会执行该操作。
import java.util.List;

// 功能：定义 AI 服务返回的数据结构，让 Gson 将 JSON 转成可读取的回答或错误对象。
public class ChatResponse {
    // 功能：声明或准备 choices，供本组件后续读取、显示或计算使用。
    public List<Choice> choices;
    // 功能：声明或准备 error，供本组件后续读取、显示或计算使用。
    public Error error;

    // 功能：定义 AI 服务返回的数据结构，让 Gson 将 JSON 转成可读取的回答或错误对象。
    public static class Choice {
        // 功能：声明或准备 message，供本组件后续读取、显示或计算使用。
        public Message message;
    }

    // 功能：定义 AI 服务返回的数据结构，让 Gson 将 JSON 转成可读取的回答或错误对象。
    public static class Message {
        // 功能：声明或准备 content，供本组件后续读取、显示或计算使用。
        public String content;
    }

    // 功能：定义 AI 服务返回的数据结构，让 Gson 将 JSON 转成可读取的回答或错误对象。
    public static class Error {
        // 功能：声明或准备 message，供本组件后续读取、显示或计算使用。
        public String message;
    }
}
