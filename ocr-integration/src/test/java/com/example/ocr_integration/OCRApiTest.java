package com.example.ocr_integration;

import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.FormData;
import com.microsoft.playwright.options.RequestOptions;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

public class OCRApiTest {

    Playwright playwright;
    APIRequestContext request;

    @BeforeClass
    public void setup() {

        playwright = Playwright.create();

        request = playwright.request().newContext(
                new APIRequest.NewContextOptions()
                        .setBaseURL("http://localhost:8080")
        );
    }

    @Test
    public void testOCRExtractAPI() {

       // Path filePath = Paths.get("C:\\Users\\Admin\\Downloads\\sample_ocr_form.pdf");

        Path filePath = Paths.get("C:\\Users\\Admin\\Downloads\\WhatsApp Image 2026-03-09 at 4.21.52 PM.jpeg");

        FormData formData = FormData.create();
        formData.set("file", filePath);

        APIResponse response = request.post(
                "/api/ocr/extract",
                RequestOptions.create()
                        .setMultipart((FormData) formData)
        );

        System.out.println("Status Code: " + response.status());
        System.out.println("Response Body: " + response.text());

        Assert.assertEquals(response.status(), 200);
    }

    @AfterClass
    public void teardown() {

        request.dispose();
        playwright.close();
    }
}