
package com.boot.controllers;

import com.boot.services.MedGemmaService;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/MedApp/api")
public class AppController {

	private final MedGemmaService mgs;

	public AppController(MedGemmaService mgs) {
		this.mgs = mgs;
	}

	// Existing text-based medical analysis
	@PostMapping("/medical/analyze")
	public ResponseEntity<String> analyzeMedicalRequest(@RequestBody MedicalRequest request) {

		String report = mgs.handleMedicalRequest(request.request());

		return ResponseEntity.ok(report);
	}

	// New image-based medical analysis
	@PostMapping(value = "/medical/analyze-image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<String> analyzeMedicalImage(@RequestParam("image") MultipartFile image) {

		String report = mgs.handleMedicalImage(image);

		return ResponseEntity.ok(report);
	}

	public record MedicalRequest(String request) {
	}
}
