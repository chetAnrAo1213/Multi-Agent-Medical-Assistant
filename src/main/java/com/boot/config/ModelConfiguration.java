
package com.boot.config;

import java.time.Duration;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelConfiguration {

    private static final String BASE_URL =
        "https://candle-stitch-july.ngrok-free.dev/v1";

    private static final String MODEL_NAME =
        "google/medgemma-2-E4B-it";

    private ChatModel createModel(
            int maxTokens,
            Duration timeout) {

        return OpenAiChatModel.builder()
            .baseUrl(BASE_URL)
            .apiKey("EMPTY")
            .modelName(MODEL_NAME)
            .temperature(0.2)
            .maxTokens(maxTokens)
            .timeout(timeout)
            .build();
    }

    @Bean("chemicalCompositionModel")
    public ChatModel chemicalCompositionModel() {
        return createModel(2048, Duration.ofSeconds(180));
    }

    @Bean("sideEffectsModel")
    public ChatModel sideEffectsModel() {
        return createModel(2048, Duration.ofSeconds(180));
    }

    @Bean("advantagesDisadvantagesModel")
    public ChatModel advantagesDisadvantagesModel() {
        return createModel(2048, Duration.ofSeconds(180));
    }

    @Bean("mechanismAlternativesModel")
    public ChatModel mechanismAlternativesModel() {
        return createModel(2048, Duration.ofSeconds(180));
    }

    @Bean("patientSuitabilityModel")
    public ChatModel patientSuitabilityModel() {
        return createModel(2048, Duration.ofSeconds(180));
    }

    // Retained for compatibility with any existing injections.
    @Bean("medGemmaModel")
    public ChatModel medGemmaModel() {
        return createModel(2048, Duration.ofSeconds(180));
    }
}
