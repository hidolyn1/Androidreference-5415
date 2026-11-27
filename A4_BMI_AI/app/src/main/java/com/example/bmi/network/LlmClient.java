/*
 * 中文阅读说明：组织 AI 提问、创建网络客户端、发送请求并回调成功或失败；发布参考资料时密钥为空。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.bmi.network;

// 功能：导入 Log，用于记录调试或失败信息，不负责显示页面提示；导入本身不会执行该操作。
import android.util.Log;
// 功能：导入 BuildConfig，用于访问构建生成的常量，本资料不携带真实密钥；导入本身不会执行该操作。
import com.example.bmi.BuildConfig;
// 功能：导入 Arrays，用于当前文件下面明确调用的 Arrays 类型操作；导入本身不会执行该操作。
import java.util.Arrays;
// 功能：导入 Locale，用于决定数字、日期和语言相关的格式；导入本身不会执行该操作。
import java.util.Locale;
// 功能：导入 TimeUnit，用于为超时配置提供秒等时间单位；导入本身不会执行该操作。
import java.util.concurrent.TimeUnit;
// 功能：导入 OkHttpClient，用于处理网络连接与超时；导入本身不会执行该操作。
import okhttp3.OkHttpClient;
// 功能：导入 Call，用于表示一次可异步发送的网络请求；导入本身不会执行该操作。
import retrofit2.Call;
// 功能：导入 Callback，用于接收网络请求完成或失败通知；导入本身不会执行该操作。
import retrofit2.Callback;
// 功能：导入 Response，用于读取网络状态码与响应对象；导入本身不会执行该操作。
import retrofit2.Response;
// 功能：导入 Retrofit，用于按照接口声明组织 HTTP 请求；导入本身不会执行该操作。
import retrofit2.Retrofit;
// 功能：导入 GsonConverterFactory，用于在 Java 对象和 JSON 请求响应之间转换；导入本身不会执行该操作。
import retrofit2.converter.gson.GsonConverterFactory;

// 功能：组织 AI 提问、创建网络客户端、发送请求并回调成功或失败；发布参考资料时密钥为空。
public class LlmClient {
    // 功能：声明或准备 apiService，供本组件后续读取、显示或计算使用。
    private static LlmApiService apiService;
    // 功能：声明或准备 TAG，供本组件后续读取、显示或计算使用。
    private static final String TAG = "LlmClient";

    // 功能：声明异步任务完成时要通知调用方的方法，成功和失败分别进入不同回调。
    public interface CallbackResult {
        // 功能：在接口中约定 onSuccess 能力：接收异步操作成功通知，继续显示数据或执行页面跳转；具体实现写在对应类中。
        void onSuccess(String advice);
        // 功能：在接口中约定 onFailure 能力：处理网络连接或传输失败，向调用者报告错误；具体实现写在对应类中。
        void onFailure(String error);
    }

    // 功能：创建并复用 Retrofit 接口对象及网络超时设置。
    private static LlmApiService getService() {
        // 功能：根据括号条件决定是否执行下面的处理分支；条件中的字段属于当前业务规则。
        if (apiService == null) {
            // 功能：声明或准备 client，供本组件后续读取、显示或计算使用。
            OkHttpClient client = new OkHttpClient.Builder()
                    // 功能：限制建立网络连接最多等待多少时间，避免一直卡在连接阶段。
                    .connectTimeout(20, TimeUnit.SECONDS)
                    // 功能：限制等待网络返回数据的最长时间，超时进入请求失败处理。
                    .readTimeout(20, TimeUnit.SECONDS)
                    // 功能：继续上一行的配置、判断或数据组合；这些参数与上一行共同实现同一项操作。
                    .build();

            // 功能：声明或准备 retrofit，供本组件后续读取、显示或计算使用。
            Retrofit retrofit = new Retrofit.Builder()
                    // 功能：指定网络服务根地址；更换服务时需与接口路径和协议一起核对。
                    .baseUrl("https://api.siliconflow.cn/")
                    // 功能：让 Retrofit 使用前面配置好超时的 OkHttp 网络客户端。
                    .client(client)
                    // 功能：注册 JSON 转换器，使请求和响应按数据类字段自动编码与解析。
                    .addConverterFactory(GsonConverterFactory.create())
                    // 功能：继续上一行的配置、判断或数据组合；这些参数与上一行共同实现同一项操作。
                    .build();
            // 功能：更新 apiService，使后续操作使用这里确定的新值。
            apiService = retrofit.create(LlmApiService.class);
        }
        // 功能：把当前表达式的结果交回调用者；调用者使用这个值继续当前文件的功能流程。
        return apiService;
    }

    // 功能：把 BMI 等资料组织成提问，发送 AI 请求并等待回调；空密钥时直接通知失败。
    public static void getHealthAdvice(double bmi, String gender, int age, CallbackResult callback) {
        // 功能：读取当前系统语言，选择建议或文字需要使用的语言。
        String langTag = Locale.getDefault().getLanguage();
        // 功能：将系统语言映射为发送给 AI 的目标语言名称。
        String targetLanguage = langTag.equals("zh") ? "Simplified Chinese" : "English";

        // 功能：使用下面的格式模板组合年龄、性别、BMI 和目标语言，形成发给 AI 的提问。
        String prompt = String.format(Locale.US,
                "I am a %d year old %s. My BMI is %.1f. Please provide a brief, friendly, and professional health suggestion in %s. Maximum 50 words.",
                age, gender, bmi, targetLanguage);

        // 功能：声明或准备 request，供本组件后续读取、显示或计算使用。
        ChatRequest request = new ChatRequest(Arrays.asList(
                // 功能：创建约定服务角色的 system 消息，作为聊天请求的一部分。
                new ChatRequest.Message("system", "You are a professional health assistant."),
                // 功能：创建包含本次提问内容的 user 消息，作为聊天请求的一部分。
                new ChatRequest.Message("user", prompt)
        ));

        // 功能：指定此示例请求使用的模型标识；它必须是服务支持的名称。
        request.model = "deepseek-ai/DeepSeek-V4-Flash";

        // 功能：密钥在公开参考资料中留空，避免把真实授权凭据提交到 GitHub。
        String key = "";
        // 功能：没有配置密钥时进入失败回调并结束，不发出真实 AI 请求。
        if (key.trim().isEmpty()) {
            // 功能：执行本组件的 callback.onFailure 操作；其参数来自当前处理的数据和页面状态。
            callback.onFailure("AI key is not configured for this reference project.");
            // 功能：结束当前方法，阻止错误输入继续执行后面的跳转、保存或计算。
            return;
        }
        // 功能：按接口要求拼接 Authorization 请求头；本资料在空密钥时不会执行到这里。
        String auth = "Bearer " + key;

        // 功能：执行本组件的 Log.d 操作；其参数来自当前处理的数据和页面状态。
        Log.d(TAG, "Starting API request. Model: " + request.model);

        // 功能：异步发送网络请求；不会在这里立即得到回答，完成后进入回调。
        getService().getChatCompletion(auth, request).enqueue(new Callback<ChatResponse>() {
            // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
            @Override
            // 功能：处理收到的 HTTP 响应，检查成功状态与回答数据再通知调用者。
            public void onResponse(Call<ChatResponse> call, Response<ChatResponse> response) {
                // 功能：检查输入或集合是否为空；此处空值分支与后面的提示、返回共同阻止无效操作。
                if (response.isSuccessful() && response.body() != null && !response.body().choices.isEmpty()) {
                    // 功能：执行本组件的 Log.d 操作；其参数来自当前处理的数据和页面状态。
                    Log.d(TAG, "Request successful");
                    // 功能：读取转换后的响应对象；必须先判断是否为 null。
                    callback.onSuccess(response.body().choices.get(0).message.content.trim());
                } else {
                    // 功能：声明或准备 errorMsg，供本组件后续读取、显示或计算使用。
                    String errorMsg = "API Error: " + response.code();
                    // 功能：读取转换后的响应对象；必须先判断是否为 null。
                    if (response.body() != null && response.body().error != null) {
                        // 功能：读取转换后的响应对象；必须先判断是否为 null。
                        errorMsg += " - " + response.body().error.message;
                    }
                    // 功能：执行本组件的 Log.e 操作；其参数来自当前处理的数据和页面状态。
                    Log.e(TAG, errorMsg);
                    // 功能：执行本组件的 callback.onFailure 操作；其参数来自当前处理的数据和页面状态。
                    callback.onFailure(errorMsg);
                }
            }

            // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
            @Override
            // 功能：处理网络连接或传输失败，向调用者报告错误。
            public void onFailure(Call<ChatResponse> call, Throwable t) {
                // 功能：执行本组件的 Log.e 操作；其参数来自当前处理的数据和页面状态。
                Log.e(TAG, "Network failure: " + t.getMessage(), t);
                // 功能：执行本组件的 callback.onFailure 操作；其参数来自当前处理的数据和页面状态。
                callback.onFailure("Network failure: " + t.getMessage());
            }
        });
    }
}
