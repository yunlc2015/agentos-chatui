// package com.yunlc.ai.impl;

// import java.io.IOException;
// import java.util.ArrayList;
// import java.util.HashMap;
// import java.util.List;
// import java.util.Map;
// import java.util.Objects;

// import org.slf4j.Logger;
// import org.slf4j.LoggerFactory;
// import org.springframework.ai.chat.model.ChatModel;
// import org.springframework.ai.chat.observation.ChatModelObservationConvention;
// import org.springframework.ai.document.MetadataMode;
// import org.springframework.ai.embedding.EmbeddingModel;
// import org.springframework.ai.model.SimpleApiKey;
// import org.springframework.ai.model.tool.DefaultToolExecutionEligibilityPredicate;
// import org.springframework.ai.model.tool.ToolCallingManager;
// import org.springframework.ai.model.tool.ToolExecutionEligibilityPredicate;
// import org.springframework.ai.openai.OpenAiChatModel;
// import org.springframework.ai.openai.OpenAiChatOptions;
// import org.springframework.ai.openai.OpenAiEmbeddingModel;
// import org.springframework.ai.openai.OpenAiEmbeddingOptions;
// import org.springframework.ai.openai.api.OpenAiApi;
// import org.springframework.ai.openai.api.OpenAiApi.FunctionTool;
// import org.springframework.ai.tool.definition.DefaultToolDefinition;
// import org.springframework.ai.tool.definition.ToolDefinition;
// import org.springframework.beans.factory.ObjectProvider;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.retry.support.RetryTemplate;
// import org.springframework.stereotype.Service;
// import org.springframework.web.client.ResponseErrorHandler;
// import org.springframework.web.client.RestClient;
// import org.springframework.web.reactive.function.client.WebClient;

// import com.fasterxml.jackson.databind.ObjectMapper;
// import com.yunlc.ai.LlmService;
// import com.yunlc.baas.model.LlmProvider;

// import io.micrometer.observation.ObservationRegistry;

// @Service
// public class OpenAiService implements LlmService {
    
//     private static final Logger log = LoggerFactory.getLogger(OpenAiService.class);
    
//     private Map<String, EmbeddingModel> embeddingModelMap = new HashMap<>();

//     @Autowired
//     ObjectProvider<RestClient.Builder> restClientBuilderProvider; 
//     @Autowired
//     ObjectProvider<WebClient.Builder> webClientBuilderProvider; 
//     @Autowired
//     ToolCallingManager toolCallingManager; 
//     @Autowired
//     RetryTemplate retryTemplate; 
//     @Autowired
//     ResponseErrorHandler responseErrorHandler; 
//     @Autowired
//     ObjectProvider<ObservationRegistry> observationRegistry; 
//     @Autowired
//     ObjectProvider<ChatModelObservationConvention> observationConvention; 
//     @Autowired
//     ObjectProvider<ToolExecutionEligibilityPredicate> deepseekToolExecutionEligibilityPredicate;
//     @Autowired
//     private ObjectMapper jsonMapper;

//     @Override
//     public ChatModelWrapper getChatModel(int appId, LlmProvider provider, Map<String, Object> settingsMap) {
       
//         OpenAiApi openAiApi = OpenAiApi.builder()
//              .baseUrl(provider.getBaseUrl())
//              .apiKey(new SimpleApiKey((String)settingsMap.get("api-key")))
//              .completionsPath(provider.getCompletionsPath())
//              .restClientBuilder((RestClient.Builder)restClientBuilderProvider.getIfAvailable(RestClient::builder))
//              .webClientBuilder((WebClient.Builder)webClientBuilderProvider.getIfAvailable(WebClient::builder))
//              .responseErrorHandler(responseErrorHandler)
//              .build();

//         OpenAiChatOptions.Builder optionBuilder = OpenAiChatOptions.builder()
//             .model((String)settingsMap.get("model"))
//             .maxTokens(Integer.parseInt(settingsMap.get("max-tokens").toString()));
//         if (settingsMap.containsKey("max-completion-tokens")) {
//             optionBuilder.maxCompletionTokens(Integer.parseInt(settingsMap.get("max-completion-tokens").toString()));
//         }
//         if (settingsMap.containsKey("tool-choice")) {
//             optionBuilder.toolChoice(settingsMap.get("tool-choice"));
//         }

//         List<FunctionTool> toolList = null;
//         if (settingsMap.containsKey("tools")) {
//             // 工具处理
//             List<Map<String, Object>> toolMapList = (List<Map<String, Object>>)settingsMap.get("tools");
//             toolList = new ArrayList<>();
//             for (Map<String, Object> toolMap : toolMapList) {
//                 String type = (String)toolMap.get("type");
//                 if (type.equalsIgnoreCase("function")) {
//                     try {
//                         Map<String, String> funcMap = (Map<String, String>)toolMap.get("function");
//                         String name = funcMap.get("name");
//                         String description = funcMap.get("description");
//                         String inputSchema = jsonMapper.writeValueAsString(funcMap.get("parameters"));
//                         FunctionTool.Function func = new FunctionTool.Function(description, name, inputSchema);
//                         toolList.add(new FunctionTool(func));
//                     } catch (IOException ex) {
//                         log.error(ex.getMessage(), ex);
//                     }
//                 }
//             }
//             if (!toolList.isEmpty()) {
//                 optionBuilder.tools(toolList);
//             }
//         }

//         OpenAiChatOptions chatOptions = optionBuilder.build();

//         OpenAiChatModel openAiChatModel = OpenAiChatModel.builder()
//                  .openAiApi(openAiApi)
//                  .defaultOptions(chatOptions)
//                  .toolCallingManager(toolCallingManager)
//                  .toolExecutionEligibilityPredicate((ToolExecutionEligibilityPredicate)deepseekToolExecutionEligibilityPredicate.getIfUnique(DefaultToolExecutionEligibilityPredicate::new))
//                  .retryTemplate(retryTemplate)
//                  .observationRegistry((ObservationRegistry)observationRegistry.getIfUnique(() -> ObservationRegistry.NOOP))
//                  .build();
//         Objects.requireNonNull(openAiChatModel);
//         observationConvention.ifAvailable(openAiChatModel::setObservationConvention);

//         return new ChatModelWrapper(openAiChatModel, toolList);
//     }

//     @Override
//     public EmbeddingModel getEmbeddingModel(int appId, LlmProvider provider, Map<String, Object> settingsMap) {
//         String key = "embeddingmodel_" + appId;
//         if (embeddingModelMap.containsKey(key)) {
//             return embeddingModelMap.get(key);
//         }

//         OpenAiApi openAiApi = OpenAiApi.builder()
//             .baseUrl(provider.getBaseUrl())
//             .embeddingsPath(provider.getEmbeddingPath())
//             .apiKey((String)settingsMap.get("api-key"))
//             .build();

//         OpenAiEmbeddingOptions options = OpenAiEmbeddingOptions.builder()
//             .model((String)settingsMap.get("model"))  // from knowledge
//             .dimensions((Integer)settingsMap.get("dimensions"))
//             .build();

//         OpenAiEmbeddingModel model = new OpenAiEmbeddingModel(openAiApi, MetadataMode.ALL, options);
        
//         embeddingModelMap.put(key, model);
//         return model;
//     }

// }
