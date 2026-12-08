
package com.boot.config;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import com.boot.lcj.agents.Agent;
import com.boot.lcj.agents.ChemicalCompositionAgent;
import com.boot.lcj.agents.SideEffectsAgent;
import com.boot.lcj.agents.AdvantagesDisadvantagesAgent;
import com.boot.lcj.agents.MedicineMechanismAndAlternatives;
import com.boot.lcj.agents.PatientSuitabilityAndDosageInfo;
import com.boot.tools.SecondOpinionTool;

import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.agentic.agent.ErrorContext;
import dev.langchain4j.agentic.agent.ErrorRecoveryResult;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.service.tool.ToolArgumentsErrorHandler;
import dev.langchain4j.service.tool.ToolExecutionErrorHandler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AgentConfiguration {

    private static final Logger log =
        LoggerFactory.getLogger(AgentConfiguration.class);

    private <T> T buildSpecialist(
            Class<T> agentType,
            ChatModel model,
            SecondOpinionTool secondOpinionTool) {

        return AgenticServices.agentBuilder(agentType)
            .chatModel(model)
            .tools(secondOpinionTool)
            .toolArgumentsErrorHandler(
                ToolArgumentsErrorHandler.sendExceptionMessageToLlm())
            .toolExecutionErrorHandler(
                ToolExecutionErrorHandler.failInvocationUnlessVisibleToLlm())
            .maxToolCallingRoundTrips(2)
            .build();
    }

    @Bean(destroyMethod = "shutdown")
    public ExecutorService medicalAgentExecutor() {
        return Executors.newFixedThreadPool(5);
    }

    @Bean
    public Agent masterMedicalAgent(

            @Qualifier("chemicalCompositionModel")
            ChatModel chemicalModel,

            @Qualifier("sideEffectsModel")
            ChatModel sideEffectsModel,

            @Qualifier("advantagesDisadvantagesModel")
            ChatModel advantagesModel,

            @Qualifier("mechanismAlternativesModel")
            ChatModel mechanismModel,

            @Qualifier("patientSuitabilityModel")
            ChatModel suitabilityModel,

            SecondOpinionTool secondOpinionTool,
            ExecutorService medicalAgentExecutor) {

        ChemicalCompositionAgent chemicalAgent =
            buildSpecialist(
                ChemicalCompositionAgent.class,
                chemicalModel,
                secondOpinionTool
            );

        SideEffectsAgent sideEffectsAgent =
            buildSpecialist(
                SideEffectsAgent.class,
                sideEffectsModel,
                secondOpinionTool
            );

        AdvantagesDisadvantagesAgent advantagesAgent =
            buildSpecialist(
                AdvantagesDisadvantagesAgent.class,
                advantagesModel,
                secondOpinionTool
            );

        MedicineMechanismAndAlternatives mechanismAgent =
            buildSpecialist(
                MedicineMechanismAndAlternatives.class,
                mechanismModel,
                secondOpinionTool
            );

        PatientSuitabilityAndDosageInfo suitabilityAgent =
            buildSpecialist(
                PatientSuitabilityAndDosageInfo.class,
                suitabilityModel,
                secondOpinionTool
            );

        return AgenticServices.parallelBuilder(Agent.class)

            .subAgents(
                chemicalAgent,
                sideEffectsAgent,
                advantagesAgent,
                mechanismAgent,
                suitabilityAgent
            )

            .executor(medicalAgentExecutor)

            .outputKey("medicalReport")

            .output(Agent::assembleMedicalReport)

            .errorHandler(this::handleAgentFailure)

            .build();
    }

    private ErrorRecoveryResult handleAgentFailure(
            ErrorContext context) {

        log.error(
            "Specialist agent '{}' failed. Returning fallback section.",
            context.agentName(),
            context.exception()
        );

        String message = """
            SECTION UNAVAILABLE

            This specialist could not complete its analysis.
            The remaining specialist analyses are still available.
            Please retry this section separately.
            """;

        return ErrorRecoveryResult.result(message);
    }
}
