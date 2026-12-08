# Multi-Agent-Medical-Assistant
A multi-agent medical information assistant built with **Java, Spring Boot, LangChain4j, and MedGemma via vLLM **, with Groq GPT-OSS 120B for second-opinion verification. The system combines five agents with an optional GPT-OSS second-opinion mechanism to generate structured medical information reports.

**Disclaimer:** This project is intended for educational and informational purposes. It is not a substitute for professional medical advice, diagnosis, or treatment.

---

## Overview

Understanding a medicine involves more than knowing its name or purpose. Its chemical composition, potential side effects, mechanism of action, benefits, contraindications, and patient suitability must all be considered.
MedGemma acts as the primary intelligence behind the system, while Groq-hosted GPT-OSS 120B provides an optional second-opinion capability.

## Architecture

The application follows a multi-agent architecture with five specialized agents.

### 1. Chemical Composition Agent
### 2. Side Effects Agent
### 3. Advantages and Disadvantages Agent
### 4. Mechanism of Action and Alternatives Agent
### 5. Patient Suitability and Dosage Agent

---

## How It Works

The application processes a medical request through the following workflow:

**1. User Input**
The user submits a medicine-related query through the Spring Boot backend.

**2. Agent Orchestration**
LangChain4j Agentic coordinates the agents.

**3. Parallel Analysis**
Each specialist receives the medical request and performs its assigned analysis independently.

**4. AI Reasoning**
MedGemma processes the requests through a vLLM-hosted inference server running on Kaggle GPU infrastructure.

**5. Second Opinion**
When needed, the agents can invoke the Second Opinion tool, which uses Groq-hosted GPT-OSS 120B to independently review medical information and provide an additional perspective.

**6. Report Assembly**
The outputs of the five specialists are collected and assembled into a structured medical information report.

**7. Result Delivery**
The completed report is returned through the Spring Boot application.

---

## Technology Stack

| Component | Technology |
|---|---|
| Backend | Java |
| Application Framework | Spring Boot |
| Agent Orchestration | LangChain4j Agentic |
| Primary AI Model | Google MedGemma 2 E4B IT |
| Model Serving | vLLM |
| GPU Infrastructure | Kaggle – 2× NVIDIA Tesla T4 |
| Secondary AI Model | GPT-OSS 120B |
| Secondary Model Provider | Groq API |
| Model Communication | OpenAI-compatible API |

---

*Built with Java, Spring Boot, LangChain4j, MedGemma, and vLLM.*
