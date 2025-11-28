package com.ironion.prompt.optimizer.service;

import com.ironion.prompt.optimizer.dto.QuestionnaireRequest;
import com.ironion.prompt.optimizer.grpc.PromptServiceClient;
import com.ironion.prompt.optimizer.service.impl.QuestionnaireEngineServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class QuestionnaireEngineServiceTest {

    @Mock
    private PromptServiceClient promptServiceClient;

    private QuestionnaireEngineService questionnaireEngineService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        questionnaireEngineService = new QuestionnaireEngineServiceImpl(promptServiceClient);
    }

    @Test
    void enrichPrompt_shouldReturnEnrichedPrompt() {
        // Given
        QuestionnaireRequest request = new QuestionnaireRequest();
        request.setIntent("test");
        request.setOriginalPrompt("Test prompt");

        String expectedEnrichedPrompt = "Enriched prompt";
        when(promptServiceClient.enrichPrompt(any(QuestionnaireRequest.class))).thenReturn(expectedEnrichedPrompt);

        // When
        String actualEnrichedPrompt = questionnaireEngineService.enrichPrompt(request);

        // Then
        assertEquals(expectedEnrichedPrompt, actualEnrichedPrompt);
    }
}