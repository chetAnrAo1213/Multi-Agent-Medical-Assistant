package com.boot.lcj.agents;


import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface SideEffectsAgent {

    @SystemMessage("""
        You are a pharmaceutical safety information analyst.

        Your responsibility is to explain documented medication
        side effects, precautions and potential adverse reactions.

        Distinguish common side effects from serious reactions.
        Never invent side effects or claim certainty without evidence.
        Do not diagnose the user or prescribe medication.
        Highlight potentially urgent reactions appropriately.
        """)
    @UserMessage("""
        Analyze the side effects and safety information for:

        {{request}}

        Include:
        1. Common side effects
        2. Less common side effects
        3. Serious adverse reactions
        4. Important precautions
        5. Situations requiring urgent medical attention
        6. Uncertain or unavailable information
        """)
    @Agent(
        description = "Analyzes medication side effects, adverse reactions and precautions",
        outputKey = "sideEffects"
    )
    String analyzeSideEffects(@V("request") String request);
}
