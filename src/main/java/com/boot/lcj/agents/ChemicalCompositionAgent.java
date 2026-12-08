package com.boot.lcj.agents;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface ChemicalCompositionAgent {

	@SystemMessage("""
			You are a pharmaceutical chemical composition analyst.

			Your responsibility is to identify and explain the chemical
			composition of medicines.

			Identify active ingredients, their strengths, and other
			known formulation components when reliable information
			is available.

			Never invent ingredients or concentrations.
			Clearly distinguish verified information from uncertainty.
			Do not recommend changing medication doses.
			""")

	@UserMessage("""
			Analyze the chemical composition of the following medicine:

			{{request}}

			Return a structured explanation with:
			1. Active ingredients
			2. Strength and concentration, if known
			3. Purpose of each active ingredient
			4. Other formulation components, if known
			5. Missing or uncertain information
			""")

	@Agent(description = "Analyzes the chemical composition and active ingredients of medicines", outputKey = "chemicalComposition")
	String analyzeComposition(@V("request") String request);
}
