package com.example.ocr_integration.service;

import com.example.ocr_integration.entity.OcrData;
import com.example.ocr_integration.repository.OcrDataRepository;
import net.sourceforge.tess4j.ITesseract;
import net.sourceforge.tess4j.Tesseract;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class OcrService {

    @Value("${tesseract.datapath}")
    private String datapath;

    private final OcrDataRepository ocrDataRepository;

    public OcrService(OcrDataRepository ocrDataRepository) {
        this.ocrDataRepository = ocrDataRepository;
    }

    public Map<String, String> extractSpecificData(File file) {
        try {
            ITesseract tesseract = new Tesseract();
            tesseract.setDatapath(datapath);
            tesseract.setLanguage("eng+hin");

            String rawText = tesseract.doOCR(file);

            return parseFields(rawText);

        } catch (Exception e) {
            throw new RuntimeException("OCR Failed", e);
        }
    }

    public OcrData extractAndSave(File file) {

        Map<String, String> extractedData = extractSpecificData(file);

        OcrData data = new OcrData();
        data.setName(extractedData.get("Name"));
        data.setAge(extractedData.get("Age"));
        data.setDob(extractedData.get("DOB"));

        return ocrDataRepository.save(data);
    }

    private Map<String, String> parseFields(String text) {
        Map<String, String> extractedData = new HashMap<>();
        Pattern namePattern = Pattern.compile("Name\\s*[:\\-]?\\s*(.*)");
        Matcher nameMatcher = namePattern.matcher(text);
        if (nameMatcher.find()) {
            extractedData.put("Name", nameMatcher.group(1));
        }
        Pattern agePattern = Pattern.compile("Age\\s*[:\\-]?\\s*(\\d+)");
        Matcher ageMatcher = agePattern.matcher(text);
        if (ageMatcher.find()) {
            extractedData.put("Age", ageMatcher.group(1));
        }
        Pattern dobPattern = Pattern.compile("DOB\\s*[:\\-]?\\s*(.*)");
        Matcher dobMatcher = dobPattern.matcher(text);
        if (dobMatcher.find()) {
            extractedData.put("DOB", dobMatcher.group(1));
        }
        return extractedData;
    }
}