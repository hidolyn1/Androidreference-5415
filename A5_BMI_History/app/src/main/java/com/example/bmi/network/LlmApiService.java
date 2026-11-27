/*
 * 中文阅读说明：使用 Retrofit 注解声明 AI 接口的 POST 路径、Authorization 请求头及 JSON 请求体。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.bmi.network;

// 功能：导入 Call，用于表示一次可异步发送的网络请求；导入本身不会执行该操作。
import retrofit2.Call;
// 功能：导入 Body，用于当前文件下面明确调用的 Body 类型操作；导入本身不会执行该操作。
import retrofit2.http.Body;
// 功能：导入 Header，用于当前文件下面明确调用的 Header 类型操作；导入本身不会执行该操作。
import retrofit2.http.Header;
// 功能：导入 POST，用于当前文件下面明确调用的 POST 类型操作；导入本身不会执行该操作。
import retrofit2.http.POST;

// 功能：使用 Retrofit 注解声明 AI 接口的 POST 路径、Authorization 请求头及 JSON 请求体。
public interface LlmApiService {
    // 功能：声明 HTTP POST 接口的相对路径，与服务根地址拼成请求地址。
    @POST("v1/chat/completions")
    // 功能：执行本组件的 Call<ChatResponse> getChatCompletion 操作；其参数来自当前处理的数据和页面状态。
    Call<ChatResponse> getChatCompletion(
            // 功能：把调用时传入的授权文字放到指定 HTTP 请求头。
            @Header("Authorization") String authHeader,
            // 功能：把请求对象作为请求体，由转换器按协议编码为 JSON。
            @Body ChatRequest request
    );
}
