
package com.boot.services;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

import javax.imageio.ImageIO;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import net.sourceforge.tess4j.ITesseract;
import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;
import net.sourceforge.tess4j.util.LoadLibs;

@Service
public class ExtractMedicineInfo {

    public String extractText(MultipartFile image) {

        if (image == null || image.isEmpty()) {
            throw new IllegalArgumentException("Medicine image cannot be empty.");
        }

        try (InputStream inputStream = image.getInputStream()) {

            BufferedImage bufferedImage = ImageIO.read(inputStream);

            if (bufferedImage == null) {
                throw new IllegalArgumentException(
                        "Unable to read image. Please upload a valid PNG or JPEG image.");
            }

            ITesseract tesseract = new Tesseract();

            // Load the English language data bundled with Tess4J.
            tesseract.setDatapath(
                    LoadLibs.extractTessResources("tessdata").getAbsolutePath()
            );

            tesseract.setLanguage("eng");

            String extractedText = tesseract.doOCR(bufferedImage);

            if (extractedText == null || extractedText.isBlank()) {
                throw new IllegalStateException(
                        "OCR could not recognize any text in the image.");
            }

            return extractedText.trim();

        } catch (IOException | TesseractException e) {

            throw new IllegalStateException(
                    "Medicine image text extraction failed: " + e.getMessage(), e);
        }
    }
}
