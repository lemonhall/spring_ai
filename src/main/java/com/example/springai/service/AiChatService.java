package com.example.springai.service;

import org.springframework.ai.chat.ChatClient;
import org.springframework.ai.chat.ChatResponse;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatClient;
import org.springframework.ai.ollama.OllamaChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

/**
 * AI聊天服务类
 * 提供各种AI相关功能
 */
@Service
public class AiChatService {

    private static final Logger logger = LoggerFactory.getLogger(AiChatService.class);

    @Autowired(required = false)
    private OpenAiChatClient openAiChatClient;
    
    @Autowired(required = false)
    private OllamaChatClient ollamaChatClient;

    /**
     * 简单聊天功能
     */
    public String simpleChat(String userMessage) {
        try {
            ChatClient chatClient = getChatClient();
            if (chatClient == null) {
                return "抱歉，AI服务暂时不可用。请检查配置。";
            }

            ChatResponse response = chatClient.call(new Prompt(List.of(new UserMessage(userMessage))));
            return response.getResult().getOutput().getContent();
        } catch (Exception e) {
            logger.error("聊天过程中发生错误: ", e);
            return "抱歉，处理您的消息时发生了错误：" + e.getMessage();
        }
    }

    /**
     * 代码生成功能
     */
    public String generateCode(String description, String language) {
        try {
            ChatClient chatClient = getChatClient();
            if (chatClient == null) {
                return "抱歉，AI服务暂时不可用。请检查配置。";
            }

            String prompt = String.format(
                "请根据以下描述生成%s代码：%s\n\n要求：\n1. 代码要简洁明了\n2. 添加必要的注释\n3. 遵循最佳实践",
                language, description
            );

            ChatResponse response = chatClient.call(new Prompt(List.of(new UserMessage(prompt))));
            return response.getResult().getOutput().getContent();
        } catch (Exception e) {
            logger.error("代码生成过程中发生错误: ", e);
            return "抱歉，代码生成时发生了错误：" + e.getMessage();
        }
    }

    /**
     * 文本总结功能
     */
    public String summarizeText(String text) {
        try {
            ChatClient chatClient = getChatClient();
            if (chatClient == null) {
                return "抱歉，AI服务暂时不可用。请检查配置。";
            }

            String prompt = "请对以下文本进行总结，要求简洁明了，突出重点：\n\n" + text;

            ChatResponse response = chatClient.call(new Prompt(List.of(new UserMessage(prompt))));
            return response.getResult().getOutput().getContent();
        } catch (Exception e) {
            logger.error("文本总结过程中发生错误: ", e);
            return "抱歉，文本总结时发生了错误：" + e.getMessage();
        }
    }

    /**
     * 语言翻译功能
     */
    public String translateText(String text, String targetLanguage) {
        try {
            ChatClient chatClient = getChatClient();
            if (chatClient == null) {
                return "抱歉，AI服务暂时不可用。请检查配置。";
            }

            String prompt = String.format("请将以下文本翻译成%s：\n\n%s", targetLanguage, text);

            ChatResponse response = chatClient.call(new Prompt(List.of(new UserMessage(prompt))));
            return response.getResult().getOutput().getContent();
        } catch (Exception e) {
            logger.error("翻译过程中发生错误: ", e);
            return "抱歉，翻译时发生了错误：" + e.getMessage();
        }
    }

    /**
     * 获取可用的聊天客户端
     * 优先使用OpenAI，如果不可用则使用Ollama
     */
    private ChatClient getChatClient() {
        if (openAiChatClient != null) {
            logger.info("使用OpenAI聊天客户端");
            return openAiChatClient;
        } else if (ollamaChatClient != null) {
            logger.info("使用Ollama聊天客户端");
            return ollamaChatClient;
        } else {
            logger.warn("没有可用的聊天客户端");
            return null;
        }
    }

    /**
     * 检查AI服务是否可用
     */
    public boolean isAiServiceAvailable() {
        return getChatClient() != null;
    }

    /**
     * 获取当前使用的AI服务类型
     */
    public String getAiServiceType() {
        if (openAiChatClient != null) {
            return "OpenAI";
        } else if (ollamaChatClient != null) {
            return "Ollama (本地)";
        } else {
            return "无";
        }
    }
}