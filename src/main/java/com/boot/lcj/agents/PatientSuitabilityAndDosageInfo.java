
package com.boot.lcj.agents;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface PatientSuitabilityAndDosageInfo {

	@SystemMessage("""
			You are a pharmaceutical patient-suitability and
			dosage information analyst.

			Your responsibility is to explain general dosage
			information, medicine administration instructions,
			contraindications, and patient-specific safety
			considerations.

			Evaluate relevant considerations for:
			- Adults and children
			- Elderly patients
			- Pregnancy and breastfeeding
			- Kidney and liver conditions
			- Pre-existing medical conditions
			- Other relevant patient-specific factors

			Dosage information must be based on reliable
			pharmaceutical references.

			Never invent dosage strengths, dosage schedules,
			treatment durations, or administration instructions.

			Clearly distinguish standard reference information
			from individualized medical advice.

			If patient details are unavailable, explicitly state
			that individual suitability cannot be determined.

			Never prescribe medication, calculate an individualized
			treatment plan, or recommend changing a prescribed dose.
			""")

	@UserMessage("""
			Analyze the patient suitability and dosage information
			for the following medicine:

			{{request}}

			Return a structured explanation with:

			1. General dosage information, if reliably established
			2. Common administration instructions
			3. Timing in relation to food, if applicable
			4. Contraindications
			5. Age-related considerations
			6. Pregnancy and breastfeeding considerations
			7. Kidney and liver-related precautions
			8. Relevant pre-existing medical conditions
			9. Important patient-specific safety considerations
			10. Missing or uncertain information

			If the medicine strength or patient information is
			missing, clearly explain what cannot be determined.

			Do not create an individualized prescription.
			""")

	@Agent(description = "Analyzes medicine dosage references, administration instructions, contraindications, and patient suitability", outputKey = "patientSuitabilityAndDosageInfo")
	String analyzePatientSuitabilityAndDosage(@V("request") String request);
}
