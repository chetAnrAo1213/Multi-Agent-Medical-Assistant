
package com.boot.services;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.boot.lcj.agents.Agent;

@Service
public class MedGemmaService {

    private final Agent medicalAgent;
    private final ExtractMedicineInfo extractMedicineInfo;

    public MedGemmaService(
            Agent medicalAgent,
            ExtractMedicineInfo extractMedicineInfo) {

        this.medicalAgent = medicalAgent;
        this.extractMedicineInfo = extractMedicineInfo;
    }

    // Existing raw-text workflow
    public String handleMedicalRequest(String request) {

        if (request == null || request.isBlank()) {
            throw new IllegalArgumentException(
                    "Medical request cannot be empty.");
        }

        long startTime = System.currentTimeMillis();

        System.out.println("===== MEDICAL WORKFLOW STARTED =====");

        String report = medicalAgent.handleMedicalRequest(request);

        if (report == null || report.isBlank()) {
            throw new IllegalStateException(
                    "MedGemma returned an empty medical report.");
        }

        System.out.println("===== MEDICAL WORKFLOW COMPLETED =====");
        System.out.println("Execution Time: "
                + (System.currentTimeMillis() - startTime) + " ms");

        return report;
    }

    // New image-based workflow
    public String handleMedicalImage(MultipartFile image) {

        long startTime = System.currentTimeMillis();

        System.out.println("===== MEDICINE IMAGE PROCESSING STARTED =====");

        // Step 1: Extract text using OCR
        String extractedText = extractMedicineInfo.extractText(image);

        // Step 2: Display extracted information for inspection
        System.out.println("\n========== OCR EXTRACTED TEXT ==========");
        System.out.println(extractedText);
        System.out.println("========================================\n");

        System.out.println("OCR Execution Time: "
                + (System.currentTimeMillis() - startTime) + " ms");

        // Step 3: Send extracted text to the existing MedGemma workflow
        return handleMedicalRequest(extractedText);
    }
}
