package com.yunlc.ai;

import java.util.List;
import java.util.Map;

import com.yunlc.baas.model.LlmProviderService;

public interface ChatService {
    
    ChatResponse chatCompletions(LlmProviderService service, Map<String, Object> optionMap, 
        List<Map<String, Object>> messageList, List<Map<String, Object>> toolList) throws Exception;
    
}
