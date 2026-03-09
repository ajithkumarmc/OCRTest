package com.example.ocr_integration.controller;

import com.example.ocr_integration.entity.OcrData;
import com.example.ocr_integration.service.OcrService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileOutputStream;

@RestController
@RequestMapping("/api/ocr")
public class OcrController {

    private final OcrService ocrService;

    public OcrController(OcrService ocrService) {
        this.ocrService = ocrService;
    }

    @GetMapping("/health")
    public String check() {
        return "OCR Service Working";
    }

    @PostMapping("/extract")
    public OcrData extractAndSave(@RequestParam("file") MultipartFile file) {

        try {
            File convFile = new File(System.getProperty("java.io.tmpdir")
                    + file.getOriginalFilename());

            FileOutputStream fos = new FileOutputStream(convFile);
            fos.write(file.getBytes());
            fos.close();

            return ocrService.extractAndSave(convFile);

        } catch (Exception e) {
            throw new RuntimeException("File Processing Failed", e);
        }
    }
}