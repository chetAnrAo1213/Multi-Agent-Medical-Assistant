
package com.boot.lcj.agents;

import dev.langchain4j.agentic.declarative.Output;
import dev.langchain4j.agentic.scope.AgenticScope;
import dev.langchain4j.service.V;

public interface Agent {

	@dev.langchain4j.agentic.Agent
	String handleMedicalRequest(@V("request") String request);

	static String assembleMedicalReport(AgenticScope scope) {

		String[] keys = { "chemicalComposition", "sideEffects", "advantagesDisadvantages",
				"medicineMechanismAndAlternatives", "patientSuitabilityAndDosageInfo" };

		System.out.println("\n========== AGENT OUTPUT DIAGNOSTICS ==========");

		for (String key : keys) {
			System.out.println(key + " : " + scope.hasState(key));
		}

		System.out.println("==============================================\n");

		return """
				# MEDICAL INFORMATION REPORT

				## 1. Chemical Composition

				%s

				## 2. Side Effects and Precautions

				%s

				## 3. Advantages and Disadvantages

				%s

				## 4. Mechanism of Action and Alternatives

				%s

				## 5. Patient Suitability and Dosage Information

				%s

				---

				This report provides general medical information.
				It is not a diagnosis or a substitute for professional
				medical advice.
				""".formatted(scope.readState("chemicalComposition", "SECTION UNAVAILABLE"),
				scope.readState("sideEffects", "SECTION UNAVAILABLE"),
				scope.readState("advantagesDisadvantages", "SECTION UNAVAILABLE"),
				scope.readState("medicineMechanismAndAlternatives", "SECTION UNAVAILABLE"),
				scope.readState("patientSuitabilityAndDosageInfo", "SECTION UNAVAILABLE"));
	}
}
