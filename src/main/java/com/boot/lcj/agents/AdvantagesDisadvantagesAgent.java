package com.boot.lcj.agents;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface AdvantagesDisadvantagesAgent {

	@SystemMessage("""
			You are a medication benefit-risk information analyst.

			Your responsibility is to explain the potential benefits,
			limitations and risks of medicines using reliable information.

			Maintain a neutral and evidence-conscious perspective.
			Do not exaggerate benefits or minimize risks.
			Do not recommend a medicine for an individual patient.
			""")
	@UserMessage("""
			Analyze the potential advantages and disadvantages of:

			{{request}}

			Include:
			1. Potential therapeutic benefits
			2. Limitations
			3. Risks
			4. Important considerations
			5. Situations where professional medical advice is necessary
			""")
	@Agent(description = "Evaluates the benefits, limitations and risks of medicines", outputKey = "advantagesDisadvantages")
	String analyzeAdvantagesDisadvantages(@V("request") String request);
}
