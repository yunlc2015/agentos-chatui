package com.yunlc.ai;

import java.util.List;
import java.util.Map;

import com.yunlc.baas.model.LlmTokenUsage;

public class ChatResponse {
    
    public static class ToolCall {
        public String id;
        public String type;
        public Map<String, String> function;
        public String getId() {
            return id;
        }
        public void setId(String id) {
            this.id = id;
        }
        public String getType() {
            return type;
        }
        public void setType(String type) {
            this.type = type;
        }
        public Map<String, String> getFunction() {
            return function;
        }
        public void setFunction(Map<String, String> function) {
            this.function = function;
        }
    }

    public static class Choice {
        public String finishReason;
        public String messageRole;
        public String messageContent;
        public String reasoningContent;
        public List<ToolCall> toolCalls;
        public String getFinishReason() {
            return finishReason;
        }
        public void setFinishReason(String finishReason) {
            this.finishReason = finishReason;
        }
        public String getMessageRole() {
            return messageRole;
        }
        public void setMessageRole(String messageRole) {
            this.messageRole = messageRole;
        }
        public String getMessageContent() {
            return messageContent;
        }
        public void setMessageContent(String messageContent) {
            this.messageContent = messageContent;
        }
        public String getReasoningContent() {
            return reasoningContent;
        }
        public void setReasoningContent(String reasoningContent) {
            this.reasoningContent = reasoningContent;
        }
        public List<ToolCall> getToolCalls() {
            return toolCalls;
        }
        public void setToolCalls(List<ToolCall> toolCalls) {
            this.toolCalls = toolCalls;
        }
        
    }

    private int code;
    private String message;
    private String id;
    private List<Choice> choices;
    private LlmTokenUsage tokenUsage;
    
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public List<Choice> getChoices() {
        return choices;
    }
    public void setChoices(List<Choice> choices) {
        this.choices = choices;
    }
    public int getCode() {
        return code;
    }
    public void setCode(int code) {
        this.code = code;
    }
    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    public LlmTokenUsage getTokenUsage() {
        return tokenUsage;
    }
    public void setTokenUsage(LlmTokenUsage tokenUsage) {
        this.tokenUsage = tokenUsage;
    }

}
