package com.example.springai.controller;

import com.example.springai.service.AiChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * AI聊天控制器
 * 提供REST API和Web页面
 */
@Controller
public class AiChatController {

    @Autowired
    private AiChatService aiChatService;

    /**
     * 首页
     */
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("aiServiceAvailable", aiChatService.isAiServiceAvailable());
        model.addAttribute("aiServiceType", aiChatService.getAiServiceType());
        return "index";
    }

    /**
     * 聊天页面
     */
    @GetMapping("/chat")
    public String chatPage(Model model) {
        model.addAttribute("aiServiceAvailable", aiChatService.isAiServiceAvailable());
        model.addAttribute("aiServiceType", aiChatService.getAiServiceType());
        return "chat";
    }

    /**
     * 简单聊天API
     */
    @PostMapping("/api/chat")
    @ResponseBody
    public ResponseEntity<ChatResponse> chat(@RequestBody ChatRequest request) {
        try {
            String response = aiChatService.simpleChat(request.getMessage());
            return ResponseEntity.ok(new ChatResponse(response, true, null));
        } catch (Exception e) {
            return ResponseEntity.ok(new ChatResponse(null, false, e.getMessage()));
        }
    }

    /**
     * 代码生成API
     */
    @PostMapping("/api/generate-code")
    @ResponseBody
    public ResponseEntity<ChatResponse> generateCode(@RequestBody CodeGenerationRequest request) {
        try {
            String response = aiChatService.generateCode(request.getDescription(), request.getLanguage());
            return ResponseEntity.ok(new ChatResponse(response, true, null));
        } catch (Exception e) {
            return ResponseEntity.ok(new ChatResponse(null, false, e.getMessage()));
        }
    }

    /**
     * 文本总结API
     */
    @PostMapping("/api/summarize")
    @ResponseBody
    public ResponseEntity<ChatResponse> summarize(@RequestBody SummarizeRequest request) {
        try {
            String response = aiChatService.summarizeText(request.getText());
            return ResponseEntity.ok(new ChatResponse(response, true, null));
        } catch (Exception e) {
            return ResponseEntity.ok(new ChatResponse(null, false, e.getMessage()));
        }
    }

    /**
     * 翻译API
     */
    @PostMapping("/api/translate")
    @ResponseBody
    public ResponseEntity<ChatResponse> translate(@RequestBody TranslateRequest request) {
        try {
            String response = aiChatService.translateText(request.getText(), request.getTargetLanguage());
            return ResponseEntity.ok(new ChatResponse(response, true, null));
        } catch (Exception e) {
            return ResponseEntity.ok(new ChatResponse(null, false, e.getMessage()));
        }
    }

    /**
     * 检查AI服务状态API
     */
    @GetMapping("/api/status")
    @ResponseBody
    public ResponseEntity<ServiceStatus> getStatus() {
        return ResponseEntity.ok(new ServiceStatus(
            aiChatService.isAiServiceAvailable(),
            aiChatService.getAiServiceType()
        ));
    }

    // 请求和响应类
    public static class ChatRequest {
        private String message;

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }
    }

    public static class CodeGenerationRequest {
        private String description;
        private String language;

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getLanguage() {
            return language;
        }

        public void setLanguage(String language) {
            this.language = language;
        }
    }

    public static class SummarizeRequest {
        private String text;

        public String getText() {
            return text;
        }

        public void setText(String text) {
            this.text = text;
        }
    }

    public static class TranslateRequest {
        private String text;
        private String targetLanguage;

        public String getText() {
            return text;
        }

        public void setText(String text) {
            this.text = text;
        }

        public String getTargetLanguage() {
            return targetLanguage;
        }

        public void setTargetLanguage(String targetLanguage) {
            this.targetLanguage = targetLanguage;
        }
    }

    public static class ChatResponse {
        private String content;
        private boolean success;
        private String error;

        public ChatResponse(String content, boolean success, String error) {
            this.content = content;
            this.success = success;
            this.error = error;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public boolean isSuccess() {
            return success;
        }

        public void setSuccess(boolean success) {
            this.success = success;
        }

        public String getError() {
            return error;
        }

        public void setError(String error) {
            this.error = error;
        }
    }

    public static class ServiceStatus {
        private boolean available;
        private String serviceType;

        public ServiceStatus(boolean available, String serviceType) {
            this.available = available;
            this.serviceType = serviceType;
        }

        public boolean isAvailable() {
            return available;
        }

        public void setAvailable(boolean available) {
            this.available = available;
        }

        public String getServiceType() {
            return serviceType;
        }

        public void setServiceType(String serviceType) {
            this.serviceType = serviceType;
        }
    }
}