package com.littlezhou.PickWish.config;

import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.V;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LlmConfig {
    @Value("${ai.dashscope.api-key}")
    private String apiKey;

    @Value("${ai.dashscope.chat-model-name}")
    private String chatModelName;

    @Value("${ai.dashscope.temperature}")
    private Double temperature;

    @Bean
    public OpenAiChatModel qwenChatModel(){
        return OpenAiChatModel.builder()
                .apiKey(apiKey)
                .modelName(chatModelName)
                .temperature(temperature)
                .baseUrl("https://dashscope.aliyuncs.com/compatible-mode/v1")
                .build();
    }

}
