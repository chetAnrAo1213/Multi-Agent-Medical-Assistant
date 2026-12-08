
package com.boot.config;

import java.time.Duration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

@Configuration
public class GptOssConfiguration {

    private static final String BASE_URL = "https://api.groq.com/openai/v1";

    private static final String MODEL_NAME = "openai/gpt-oss-120b";

    
    private String apiKey = "";

    @Bean(name = "gptOssModel")
    public ChatModel gptOssModel() {

        return OpenAiChatModel.builder()
                .baseUrl(BASE_URL)
                .apiKey(apiKey)
                .modelName(MODEL_NAME)
                .maxCompletionTokens(2048)
                .timeout(Duration.ofSeconds(120))
                .build();
    }
}
