package com.ironion.prompt.optimizer.controller;

import com.ironion.prompt.optimizer.dto.*;
import com.ironion.prompt.optimizer.grpc.PromptServiceClient;
import com.ironion.prompt.optimizer.service.QuestionnaireEngineService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * 测试PromptOptimizerController控制器类
 */
class PromptOptimizerControllerTest {

    private MockMvc mockMvc;

    @Mock
    private QuestionnaireEngineService questionnaireEngineService;

    @Mock
    private PromptServiceClient promptServiceClient;

    @InjectMocks
    private PromptOptimizerController promptOptimizerController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(promptOptimizerController).build();
    }

    @Test
    void constructor_shouldCreateInstance() {
        // When
        PromptOptimizerController controller = new PromptOptimizerController(
                questionnaireEngineService, promptServiceClient);

        // Then
        assertNotNull(controller);
    }

    @Test
    void optimizePrompt_shouldReturnOptimizePromptResponse() throws Exception {
        // Given
        OptimizePromptRequest request = new OptimizePromptRequest();
        request.setPrompt("Test prompt");
        request.setPlatform("test");

        OptimizePromptResponse response = new OptimizePromptResponse();
        response.setOptimizedPrompt("Optimized prompt");

        when(promptServiceClient.optimizePrompt(any(OptimizePromptRequest.class))).thenReturn(response);

        // When & Then
        mockMvc.perform(post("/prompt/optimize")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"prompt\":\"Test prompt\",\"platform\":\"test\"}"))
                .andExpect(status().isOk())
                .andExpect(content().json("{\"optimizedPrompt\":\"Optimized prompt\"}"));
    }

    @Test
    void detectIntent_shouldReturnDetectIntentResponse() throws Exception {
        // Given
        DetectIntentRequest request = new DetectIntentRequest();
        request.setPrompt("Test prompt");

        DetectIntentResponse response = new DetectIntentResponse();
        response.setIntent("Test intent");
        response.setConfidence(0.9f);

        when(promptServiceClient.detectIntent(any(DetectIntentRequest.class))).thenReturn(response);

        // When & Then
        mockMvc.perform(post("/prompt/detect-intent")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"prompt\":\"Test prompt\"}"))
                .andExpect(status().isOk())
                .andExpect(content().json("{\"intent\":\"Test intent\",\"confidence\":0.9}"));
    }

    @Test
    void enrichPrompt_shouldReturnEnrichedPrompt() throws Exception {
        // Given
        String enrichedPrompt = "Enriched prompt";
        when(questionnaireEngineService.enrichPrompt(any(QuestionnaireRequest.class))).thenReturn(enrichedPrompt);

        // When & Then
        mockMvc.perform(post("/prompt/enrich")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"intent\":\"test\",\"originalPrompt\":\"Test prompt\",\"keywords\":[\"test\"]}"))
                .andExpect(status().isOk())
                .andExpect(content().string("Enriched prompt"));
    }
}
