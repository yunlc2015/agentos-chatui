package com.yunlc.wss.impl;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.yunlc.JsonResult;
import com.yunlc.ai.ChatResponse;
import com.yunlc.ai.ChatService;
import com.yunlc.ai.EmbeddingService;
import com.yunlc.ai.VectorService;
import com.yunlc.baas.model.AppProject;
import com.yunlc.baas.model.Knowledge;
import com.yunlc.baas.model.LlmProviderService;
import com.yunlc.baas.model.LlmTokenUsage;
import com.yunlc.baas.model.UserAiSettings;
import com.yunlc.baas.service.AiService;
import com.yunlc.baas.service.KnowledgeService;
import com.yunlc.baas.service.V1ServiceSettings;
import com.yunlc.baas.util.StrUtil;

/**
 * 问答应用服务实现
 */
public class QAServiceInstance {
    
    private static final Logger log = LoggerFactory.getLogger(QAServiceInstance.class);

    private static final String CHAT_SERVICE = "chat";
    private static final String EMBEDDING_SERVICE = "embedding";

    @Autowired
    private ObjectMapper jsonMapper;

    @Autowired
    private AiService aiService;
    @Autowired
    private KnowledgeService knowledgeService;
    @Autowired
    private ApplicationContext appContext;
    @Autowired
    private VectorService vectorService;

    private AppProject project;
    private String custId;

    private String chatProviderName;
    private LlmProviderService chatProviderService;
    private ChatService chatService;  // 对话服务
    private Map<String, Object> chatOptionsMap;
    private Knowledge knowledge;  // 知识库
    private VectorStore vectorStore;  // 向量存储
    private List<Map<String, Object>> messageList = new ArrayList<>();
    private String user_md;
    private String soul_md;

    public QAServiceInstance(AppProject project, String custId) {
        this.project = project;
        this.custId = custId;
    }

    public void init() {

        V1ServiceSettings chatSettings = null;
        JavaType javaType = jsonMapper.getTypeFactory().constructParametricType(List.class, V1ServiceSettings.class);

        //获取项目chat服务配置（用户级）
        if (StrUtil.isEmpty(project.getServiceSettings())) {
            log.warn("项目【{}】的 {} 服务未配置，使用应用的默认配置。", project.getName(), CHAT_SERVICE);
            return;
        }
        try {
            List<V1ServiceSettings> projSettingsList = jsonMapper.readValue(project.getServiceSettings(), javaType);
            Optional<V1ServiceSettings> op = projSettingsList.stream().filter(item->item.getService().equalsIgnoreCase(CHAT_SERVICE)).findFirst();
            if (op.isPresent()) chatSettings = op.get();
        } catch (IOException ex) {
            log.warn("项目【{}】的 {} 服务配置出错, Message: {}。", project.getName(), CHAT_SERVICE, ex.getMessage());
            return;
        }

        // if (chatSettings==null) {
        //     if (StrUtil.isNotEmpty(app.getServiceConfig())) {
        //         // 获取默认配置（应用级）
        //         List<V1ServiceSettings> appSettingsList = jsonMapper.readValue(app.getServiceConfig(), javaType);
        //         Optional<V1ServiceSettings> op = appSettingsList.stream().filter(item->item.getService().equalsIgnoreCase(CHAT_SERVICE)).findFirst();
        //         if (op.isPresent()) chatSettings = op.get();
        //     } else {
        //         log.warn("应用【{}】的 {} 服务未配置，无法进行服务调用。", app.getName(), CHAT_SERVICE);
        //     }
        // }

        if (chatSettings==null) {
            log.error("项目【{}】的 {} 服务设置读取失败，请检查。", project.getName(), CHAT_SERVICE);
            return;
        }

        //======== 取得AI设置 ========
        chatProviderName = (String)chatSettings.getSettings().get("provider");
        String apiKey = (String)chatSettings.getSettings().get("apiKey");
        UserAiSettings aiSettings = null; // 先在此处声明，后面知识库的代码可能会用到，
        if (StrUtil.isEmpty(apiKey)) {
            // 用默认的key
            aiSettings = aiService.selectUserAiSettingsByProvider(project.getUserId(), chatProviderName);
            if (aiSettings!=null) {
                apiKey = aiSettings.getApiKey();
            }
        }
        String model = (String)chatSettings.getSettings().get("model");
        int maxTokens = 1024;
        if (chatSettings.getSettings().containsKey("maxTokens")) {
            maxTokens = Integer.parseInt(chatSettings.getSettings().get("maxTokens").toString());
        }

        chatOptionsMap = new HashMap<>();
        chatOptionsMap.put("api_key", apiKey);
        chatOptionsMap.put("model", model);
        chatOptionsMap.put("max_tokens", maxTokens);

        //======== 取得ChatService ====
        chatProviderService = aiService.selectLlmProviderServiceByNameAndKind(chatProviderName, CHAT_SERVICE);
        Class<ChatService> chatClazz = null;
        try {
            chatClazz = (Class<ChatService>)Class.forName(chatProviderService.getServiceClazz());
        } catch (ClassNotFoundException ex) {
            log.error(ex.getMessage(), ex);
            return;
        }
        chatService = appContext.getBean(chatClazz);

        //======== 查关联知识库 ========
        Knowledge knowledge = knowledgeService.selectKnowledgeByProjectIdAndUserId(project.getId(), project.getUserId());
        if (knowledge != null) {
            try {
                V1ServiceSettings settings = jsonMapper.readValue(knowledge.getServiceSettings(), V1ServiceSettings.class);
                String embeddingProviderName = (String)settings.getSettings().get("provider");
                LlmProviderService embeddingProviderService = aiService.selectLlmProviderServiceByNameAndKind(embeddingProviderName, EMBEDDING_SERVICE);
                Class<EmbeddingService> embeddingClazz = null;
                embeddingClazz = (Class<EmbeddingService>)Class.forName(embeddingProviderService.getServiceClazz());
            
                EmbeddingService embeddingService = appContext.getBean(embeddingClazz);

                Map<String, Object> settingsMap = settings.getSettings();
                String embeddingApiKey = (String)settingsMap.get("apiKey");
                if (StrUtil.isEmpty(embeddingApiKey)) {
                    // 使用默认设置
                    if (aiSettings!=null && aiSettings.getProvider().equalsIgnoreCase(embeddingProviderName)) {
                        // 与对话补全是同一供应商，复用
                        settingsMap.put("api_key", aiSettings.getApiKey());
                    } else {
                        aiSettings = aiService.selectUserAiSettingsByProvider(project.getUserId(), embeddingProviderName);
                        if (aiSettings != null) {
                            settingsMap.put("api_key", aiSettings.getApiKey());
                        } else {
                            log.warn("未找到 {} 服务的设置", EMBEDDING_SERVICE);
                        }
                    }
                } else {
                    settingsMap.put("api_key", embeddingApiKey);
                }

                vectorStore = vectorService.getVectorStore(knowledge, 
                    embeddingService.getEmbeddingModel(embeddingProviderService, settingsMap), 
                    settingsMap);
            
            } catch (ClassNotFoundException | IOException ex) {
                log.error(ex.getMessage(), ex);
            }
        }

        // 获取提示词
        if (StrUtil.isNotEmpty(project.getUserSettings())) {
            try {
                Map<String, Object> settingsMap = (Map<String, Object>)jsonMapper.readValue(project.getUserSettings(), Map.class);
                user_md = settingsMap.getOrDefault("user.md", "").toString();
                soul_md = settingsMap.getOrDefault("soul_md", "").toString();
            } catch (IOException ex) {
                log.error(ex.getMessage(), ex);
            }
        }

        // 获取用户历史对话
    }

    public JsonResult<Map<String, Object>> completions(String content) {

        if (chatService == null) {
            log.error("ChatService 为空。");
            return JsonResult.fail(-1, "未知的错误。");
        }

        Map<String, Object> msgMap = new HashMap<>();
        msgMap.put("role", "user");
        msgMap.put("content", content);
        messageList.add(msgMap);

        // 使用RAG
        if (vectorStore != null) {
            // 问题：查知识库之前是否先推理有工具调用？

            List<Document> doc = vectorStore.similaritySearch(SearchRequest.builder()
                            .query(content).topK(1).build());
            if (doc.size()>0) {
                String prompt = """
                        你是一个智能助手，你可以根据下面搜索到的内容回复用户
                        ### 用户的问题是
                        %s
                        ### 具体内容
                        %s
                        """;
                Map<String, Object> questionAnswerMessage = new HashMap<>();
                questionAnswerMessage.put("role", "user");
                questionAnswerMessage.put("content", String.format(prompt, content, doc.get(0).getText()));

                messageList.add(questionAnswerMessage);
            } else {
                log.info("在知识库 {} 中未找到匹配 {} 文档。", knowledge.getId(), content);
            }
        }

        Map<String, Object> respData;
        String completionContent="";
        String reasoningContent="";
        try {
        // 调用AI
            if (!StrUtil.isEmpty(user_md) || !StrUtil.isEmpty(soul_md)) {
                Map<String, Object> systemMsg = new HashMap<>();
                systemMsg.put("role", "system");
                systemMsg.put("content", user_md + "\r\n\r\n" + soul_md);
                messageList.add(0, systemMsg);
            }

            ChatResponse chatResp = chatService.chatCompletions(chatProviderService, chatOptionsMap, messageList, null);
            if (chatResp.getCode() != 200) {
                return JsonResult.fail(-1,"出现错误，请稍后再试。");
            }
            ChatResponse.Choice choice = chatResp.getChoices().get(0);
            
            Map<String, Object> messageBody = new HashMap<>();
            messageBody.put("content", choice.getMessageContent());
            messageBody.put("reasoning_content", choice.getReasoningContent());
            if (choice.getToolCalls()!=null) {
                messageBody.put("tool_calls", choice.getToolCalls());
            }
            respData = new HashMap<>();
            respData.put("finish_reason", choice.getFinishReason());
            respData.put("message", messageBody);

            log.debug("LLM调用响应：{}", jsonMapper.writeValueAsString(respData));
            completionContent = choice.getMessageContent();

            // 用量记录
            LlmTokenUsage tokenUsage = chatResp.getTokenUsage();
            tokenUsage.setUserId(project.getUserId());
            tokenUsage.setAppId(project.getAppId());
            tokenUsage.setProjectId(project.getId());
            tokenUsage.setProvider(chatProviderName);
            tokenUsage.setKind("chat");  // 对话
            tokenUsage.setAddTime(new Date());

            aiService.insertLlmTokenUsage(tokenUsage);

        } catch (Exception ex) {
            log.error(ex.getMessage(), ex);
            return JsonResult.fail(-1, "出现错误，请稍后重试。");
        }

        // 查询记录入库

        // 更新历史
        Map<String, Object> assMsg = new HashMap<>();
        assMsg.put("role", "assistant");
        assMsg.put("content", completionContent);
        assMsg.put("reasoning_content", reasoningContent);
        messageList.add(assMsg);

        return JsonResult.ok(respData);
    }

}
