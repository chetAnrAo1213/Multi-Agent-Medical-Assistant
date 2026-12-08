
package com.boot.tools;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.agent.tool.P;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;

@Service
public class SecondOpinionTool {

    private static final Logger log =
            LoggerFactory.getLogger(SecondOpinionTool.class);

    private final ChatModel gptOssModel;

    public SecondOpinionTool(
            @Qualifier("gptOssModel") ChatModel gptOssModel) {
        this.gptOssModel = gptOssModel;
    }

    @Tool("Independently fact-checks medical information and returns a corrected version.")
    public String verifyMedicalInformation(
            @P("Medical information containing medicine details and medical claims to verify.")
            String medicalData) {

        long start = System.currentTimeMillis();

        log.info("========== SECOND OPINION TOOL INVOKED ==========");
        log.info("Sending medical information to GPT-OSS 120B");

        if (medicalData == null || medicalData.isBlank()) {
            throw new IllegalArgumentException(
                    "Medical data cannot be empty.");
        }

        String prompt = """
                You are an independent medical fact-checking engine.

                TASK:
                Fact-check the medical information provided below.

                MEDICAL INFORMATION:
                %s

                INSTRUCTIONS:

                1. Verify every medical claim as accurately as possible.
                2. Preserve information that is factually correct.
                3. Correct information that is factually incorrect.
                4. Complete important missing medical information when
                   it can be established reliably.
                5. Remove or correct unsupported medical claims.
                6. Never invent active ingredients, strengths,
                   formulations, interactions or medical facts.
                7. If a fact cannot be verified, explicitly mark it
                   as UNVERIFIED.
                8. Distinguish established facts from uncertain evidence.
                9. Preserve relevant safety warnings.
                10. Do not provide a diagnosis or prescribe treatment.

                OUTPUT:

                Return the corrected medical information in a clear,
                structured format.

                Do not describe your internal reasoning.
                Do not discuss where the input originated.
                Do not refer to another AI model.
                Do not merely summarize the input.
                """.formatted(medicalData);

        try {
            ChatResponse response =
                    gptOssModel.chat(UserMessage.from(prompt));

            if (response == null
                    || response.aiMessage() == null
                    || response.aiMessage().text() == null
                    || response.aiMessage().text().isBlank()) {

                throw new IllegalStateException(
                        "GPT-OSS returned an empty medical verification.");
            }

            String result = response.aiMessage().text();

            log.info("GPT-OSS returned its second opinion successfully.");
            log.info("Response length: {} characters", result.length());
            log.info("Second Opinion execution time: {} ms",
                    System.currentTimeMillis() - start);
            log.info("========== SECOND OPINION TOOL COMPLETED ==========");

            return result;

        } catch (Exception e) {
            log.error("Second Opinion tool execution failed: {}",
                    e.getMessage());
            throw e;
        }
    }
}
