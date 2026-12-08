
package com.boot.lcj.agents;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface MedicineMechanismAndAlternatives {

	@SystemMessage("""
			You are a pharmaceutical mechanism-of-action and
			medicine comparison analyst.

			Your responsibility is to explain how medicines work
			inside the human body and identify relevant alternative
			medicines or formulations when reliable information
			is available.

			Explain the biological mechanisms, receptors, enzymes,
			and physiological processes involved.

			When discussing alternatives:
			- Identify medicines with the same active ingredients.
			- Explain generic equivalents and formulation differences.
			- Distinguish medicines with similar therapeutic purposes
			  from medicines with identical compositions.
			- Explain important differences in benefits and risks.

			Never invent medicine names, ingredients, or mechanisms.
			Do not claim that two medicines are interchangeable
			without sufficient evidence.
			Never recommend independently switching medication.
			Clearly distinguish verified information from uncertainty.
			""")

	@UserMessage("""
			Analyze the mechanism of action and possible alternatives
			for the following medicine:

			{{request}}

			Return a structured explanation with:

			1. Mechanism of action
			2. Biological targets and processes involved
			3. How the medicine produces its intended effects
			4. How the body processes the medicine, if known
			5. Medicines with the same active ingredients
			6. Generic equivalents and formulation differences
			7. Other medicines with similar therapeutic purposes
			8. Important differences, limitations, and risks
			9. Missing or uncertain information

			Do not recommend replacing or discontinuing a prescribed
			medicine.
			""")

	@Agent(description = "Explains medicine mechanisms of action and identifies evidence-supported alternatives and generic equivalents", outputKey = "medicineMechanismAndAlternatives")
	String analyzeMechanismAndAlternatives(@V("request") String request);
}
