package com.ironion.prompt.optimizer.dto;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DetectIntentRequestTest {

    @Test
    void detectIntentRequest_shouldSetAndGetPrompt() {
        // Given
        DetectIntentRequest request = new DetectIntentRequest();
        String prompt = "Test prompt";

        // When
        request.setPrompt(prompt);

        // Then
        assertEquals(prompt, request.getPrompt());
    }
}

class DetectIntentResponseTest {

    @Test
    void detectIntentResponse_shouldSetAndGetFields() {
        // Given
        DetectIntentResponse response = new DetectIntentResponse();
        String prompt = "Test prompt";
        String intent = "Test intent";
        float confidence = 0.9f;

        // When
        response.setPrompt(prompt);
        response.setIntent(intent);
        response.setConfidence(confidence);

        // Then
        assertEquals(prompt, response.getPrompt());
        assertEquals(intent, response.getIntent());
        assertEquals(confidence, response.getConfidence(), 0.01);
    }
}

class OptimizePromptRequestTest {

    @Test
    void optimizePromptRequest_shouldSetAndGetFields() {
        // Given
        OptimizePromptRequest request = new OptimizePromptRequest();
        String prompt = "Test prompt";
        String platform = "Test platform";

        // When
        request.setPrompt(prompt);
        request.setPlatform(platform);

        // Then
        assertEquals(prompt, request.getPrompt());
        assertEquals(platform, request.getPlatform());
    }
}

class OptimizePromptResponseTest {

    @Test
    void optimizePromptResponse_shouldSetAndGetFields() {
        // Given
        OptimizePromptResponse response = new OptimizePromptResponse();
        String originalPrompt = "Original prompt";
        String optimizedPrompt = "Optimized prompt";
        String detectedIntent = "Detected intent";
        float confidence = 0.9f;
        String targetPlatform = "Target platform";

        // When
        response.setOriginalPrompt(originalPrompt);
        response.setOptimizedPrompt(optimizedPrompt);
        response.setDetectedIntent(detectedIntent);
        response.setConfidence(confidence);
        response.setTargetPlatform(targetPlatform);

        // Then
        assertEquals(originalPrompt, response.getOriginalPrompt());
        assertEquals(optimizedPrompt, response.getOptimizedPrompt());
        assertEquals(detectedIntent, response.getDetectedIntent());
        assertEquals(confidence, response.getConfidence(), 0.01);
        assertEquals(targetPlatform, response.getTargetPlatform());
    }
}

class QuestionnaireRequestTest {

    @Test
    void questionnaireRequest_shouldSetAndGetFields() {
        // Given
        QuestionnaireRequest request = new QuestionnaireRequest();
        String intent = "Test intent";
        String originalPrompt = "Original prompt";
        java.util.List<String> keywords = Arrays.asList("keyword1", "keyword2");

        // When
        request.setIntent(intent);
        request.setOriginalPrompt(originalPrompt);
        request.setKeywords(keywords);

        // Then
        assertEquals(intent, request.getIntent());
        assertEquals(originalPrompt, request.getOriginalPrompt());
        assertEquals(keywords, request.getKeywords());
    }
}
