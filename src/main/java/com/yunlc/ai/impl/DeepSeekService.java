package com.yunlc.ai.impl;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.yunlc.ai.ChatResponse;
import com.yunlc.ai.ChatService;
import com.yunlc.ai.ChatResponse.Choice;
import com.yunlc.ai.ChatResponse.ToolCall;
import com.yunlc.baas.model.LlmProvider;
import com.yunlc.baas.model.LlmProviderService;
import com.yunlc.baas.model.LlmTokenUsage;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/**
 * DeepSeek
 */
@Service
public class DeepSeekService implements ChatService {
    
    private static final Logger log = LoggerFactory.getLogger(DeepSeekService.class);
    
    @Autowired
    private ObjectMapper jsonMapper;

    /**
     * 对话补全
     * API文档：https://api-docs.deepseek.com/zh-cn/api/create-chat-completion
     */
    @Override
    public ChatResponse chatCompletions(LlmProviderService service, Map<String, Object> optionMap, 
            List<Map<String, Object>> messageList, List<Map<String, Object>> toolList) throws Exception {
        
        //========== 1.准备请求数据 ============================
        //Map<String, String> thinkingMap = new HashMap<>() {{ put("type", "enabled"); }};
        Map<String, String> formatMap = new HashMap<>() {{ put("type", "text"); }};

        Map<String, Object> reqMap = new HashMap<>();
        reqMap.put("messages", messageList);
        reqMap.put("model", optionMap.get("model"));
        //reqMap.put("thinking", thinkingMap);
        reqMap.put("reasoning_effort", "high");
        reqMap.put("response_format", formatMap);
        reqMap.put("stop", null);
        reqMap.put("stream", false);
        reqMap.put("stream_options", null);
        reqMap.put("top_p", 1);
        reqMap.put("logprobs", false);
        reqMap.put("top_logprobs", null);
        
        if (optionMap.containsKey("max_tokens")) {
            reqMap.put("max_tokens", Integer.parseInt(optionMap.get("max_tokens").toString()));
        } else {
            reqMap.put("max_token", 1024);
        }
        if (optionMap.containsKey("temperature")) {
            reqMap.put("temperature", Float.parseFloat(optionMap.get("temperature").toString()));
        } else {
            reqMap.put("temperature", 1);
        }
        if (toolList!=null) {
            reqMap.put("tools", toolList);
        }
        if (optionMap.containsKey("tool_choice")) {
            reqMap.put("tool_choice", optionMap.get("tool_choice"));
        } else {
            reqMap.put("tool_choice", toolList!=null&&!toolList.isEmpty() ? "auto" : "none");
        }

        String reqBody = jsonMapper.writeValueAsString(reqMap);

        //============= 2.调用API =================================
        OkHttpClient client = new OkHttpClient().newBuilder().build();
        MediaType mediaType = MediaType.parse("application/json");
        RequestBody body = RequestBody.create(reqBody, mediaType);
        Request request = new Request.Builder()
            .url(service.getBaseUrl() + service.getServicePath())
            .method("POST", body)
            .addHeader("Content-Type", "application/json")
            .addHeader("Accept", "application/json")
            .addHeader("Authorization", "Bearer " + optionMap.get("api_key"))
            .build();
        Response response = client.newCall(request).execute();

        //========= 3.解析响应 =====================
        Map<String, Object> respMap = jsonMapper.readValue(response.body().string(), Map.class);
        if (response.code() != 200) {
            ChatResponse cr = new ChatResponse();
            cr.setCode(response.code());
            Map<String, String> errorMap = (Map<String, String>)respMap.get("error");
            if (errorMap!=null) {
                log.error("Chat completions error, code:{}, message:{}", errorMap.get("code"), errorMap.get("message"));
                cr.setMessage(errorMap.get("message"));
            }
            return cr;
        }

        ChatResponse chatResp = new ChatResponse();
        chatResp.setCode(200);
        chatResp.setId((String)respMap.get("id"));

        List<Choice> choiceList = new ArrayList<>();
        // 模型生成的 completion 的选择列表。
        List<Map<String, Object>> choiceMapList = (List<Map<String, Object>>)respMap.get("choices");
        for (Map<String, Object> choiceMap : choiceMapList) {
            ChatResponse.Choice choice = new ChatResponse.Choice();
            choice.setFinishReason((String)choiceMap.get("finish_reason"));

            Map<String, Object> messageMap = (Map<String, Object>)choiceMap.get("message");
            choice.setMessageRole((String)messageMap.get("role"));
            choice.setMessageContent((String)messageMap.get("content"));
            choice.setReasoningContent((String)messageMap.get("reasoning_content"));

            if (messageMap.containsKey("tool_calls")) {
                List<ToolCall> toolCallList = new ArrayList<>();
                List<Map<String, Object>> toolMapList = (List<Map<String, Object>>)messageMap.get("tool_calls");
                for (Map<String, Object> toolMap : toolMapList) {
                    ChatResponse.ToolCall toolCall = new ChatResponse.ToolCall();
                    toolCall.setId((String)toolMap.get("id"));
                    toolCall.setType((String)toolMap.get("type"));
                    if ("function".equalsIgnoreCase(toolCall.getType())) {
                        toolCall.setFunction((Map<String, String>)toolMap.get("function"));
                    }
                    toolCallList.add(toolCall);
                }
                
                choice.setToolCalls(toolCallList);
            }

            choiceList.add(choice);
        }
        chatResp.setChoices(choiceList);

        //该对话补全请求的用量信息。
        Map<String, Object> usageMap = (Map<String, Object>)respMap.get("usage");
        if (usageMap!=null) {
            LlmTokenUsage tokenUsage = new LlmTokenUsage();
            //模型 completion 产生的 token 数。
            if (usageMap.containsKey("completion_tokens")) {
                tokenUsage.setCompletionsTokens((Integer)usageMap.get("completion_tokens")); 
            }
            // 用户 prompt 所包含的 token 数。该值等于 prompt_cache_hit_tokens + prompt_cache_miss_tokens
            if (usageMap.containsKey("prompt_tokens")) {
                tokenUsage.setPromptTokens((Integer)usageMap.get("prompt_tokens")); 
            }
            //用户 prompt 中，命中上下文缓存的 token 数。
            if (usageMap.containsKey("prompt_cache_hit_tokens")) {
                tokenUsage.setPromptCacheHitTokens((Integer)usageMap.get("prompt_cache_hit_tokens"));
            }
            //该请求中，所有 token 的数量（prompt + completion）。
            if (usageMap.containsKey("total_tokens")) {
                tokenUsage.setTotalTokens((Integer)usageMap.get("total_tokens"));
            }
            chatResp.setTokenUsage(tokenUsage);
        }

        return chatResp;
    }

}
