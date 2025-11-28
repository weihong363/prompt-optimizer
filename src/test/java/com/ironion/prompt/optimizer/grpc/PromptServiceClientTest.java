package com.ironion.prompt.optimizer.grpc;

import com.google.gson.Gson;
import com.ironion.prompt.optimizer.dto.DetectIntentRequest;
import com.ironion.prompt.optimizer.dto.DetectIntentResponse;
import com.ironion.prompt.optimizer.dto.OptimizePromptRequest;
import com.ironion.prompt.optimizer.dto.OptimizePromptResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import prompt.PromptServiceGrpc;
import prompt.PromptServiceOuterClass;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class PromptServiceClientTest {

    @Mock
    private PromptServiceGrpc.PromptServiceBlockingStub promptServiceBlockingStub;

    private PromptServiceClient promptServiceClient;
    private final Gson gson = new Gson();

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        promptServiceClient = new PromptServiceClient();
        // 使用反射设置私有字段
        try {
            java.lang.reflect.Field field = PromptServiceClient.class.getDeclaredField("promptServiceBlockingStub");
            field.setAccessible(true);
            field.set(promptServiceClient, promptServiceBlockingStub);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void optimizePrompt_withValidRequest_shouldReturnResponse() {
        // Given
        OptimizePromptRequest request = new OptimizePromptRequest();
        request.setPrompt("Test prompt");
        request.setPlatform("test");

        // 创建一个模拟的gRPC响应
        PromptServiceOuterClass.OptimizePromptResponse grpcResponse = PromptServiceOuterClass.OptimizePromptResponse.newBuilder()
                .setOriginalPrompt("Test prompt")
                .setOptimizedPrompt("Optimized prompt")
                .setDetectedIntent("Test intent")
                .setConfidence(0.9f)
                .setTargetPlatform("test")
                .setKeyInformation(PromptServiceOuterClass.KeyInformation.newBuilder()
                        .setIntent("Test intent")
                        .setOriginalPrompt("Test prompt")
                        .addAllEntities(Collections.singletonList("entity"))
                        .addAllKeywords(Collections.singletonList("keyword"))
                        .setTaskDescription("Task description")
                        .addAllSpecificRequirements(Collections.emptyList())
                        .addAllMissingInformation(Collections.emptyList())
                        .build())
                .build();

        when(promptServiceBlockingStub.optimizePrompt(any(PromptServiceOuterClass.OptimizePromptRequest.class)))
                .thenReturn(grpcResponse);

        // When
        OptimizePromptResponse response = promptServiceClient.optimizePrompt(request);

        // Then
        assertNotNull(response);
        assertEquals("Test prompt", response.getOriginalPrompt());
        assertEquals("Optimized prompt", response.getOptimizedPrompt());
        assertEquals("Test intent", response.getDetectedIntent());
        assertEquals(0.9f, response.getConfidence(), 0.01);
        assertEquals("test", response.getTargetPlatform());
        assertNotNull(response.getKeyInformation());
    }

    @Test
    void detectIntent_withValidRequest_shouldReturnResponse() {
        // Given
        DetectIntentRequest request = new DetectIntentRequest();
        request.setPrompt("Test prompt");

        // 创建一个模拟的gRPC响应
        PromptServiceOuterClass.DetectIntentResponse grpcResponse = PromptServiceOuterClass.DetectIntentResponse.newBuilder()
                .setPrompt("Test prompt")
                .setIntent("Test intent")
                .setConfidence(0.8f)
                .setKeyInformation(PromptServiceOuterClass.KeyInformation.newBuilder()
                        .setIntent("Test intent")
                        .setOriginalPrompt("Test prompt")
                        .addAllEntities(Collections.singletonList("entity"))
                        .addAllKeywords(Collections.singletonList("keyword"))
                        .setTaskDescription("Task description")
                        .addAllSpecificRequirements(Collections.emptyList())
                        .addAllMissingInformation(Collections.emptyList())
                        .build())
                .build();

        when(promptServiceBlockingStub.detectIntent(any(PromptServiceOuterClass.DetectIntentRequest.class)))
                .thenReturn(grpcResponse);

        // When
        DetectIntentResponse response = promptServiceClient.detectIntent(request);

        // Then
        assertNotNull(response);
        assertEquals("Test prompt", response.getPrompt());
        assertEquals("Test intent", response.getIntent());
        assertEquals(0.8f, response.getConfidence(), 0.01);
        assertNotNull(response.getKeyInformation());
    }

    @Test
    void enrichPrompt_withValidRequest_shouldReturnEnrichedPrompt() {
        // Given
        com.ironion.prompt.optimizer.dto.QuestionnaireRequest request = 
            new com.ironion.prompt.optimizer.dto.QuestionnaireRequest();
        request.setIntent("test");
        request.setOriginalPrompt("Test prompt");
        request.setKeywords(Collections.singletonList("keyword"));

        // 创建一个模拟的gRPC响应
        PromptServiceOuterClass.EnrichPromptResponse grpcResponse = PromptServiceOuterClass.EnrichPromptResponse.newBuilder()
                .setEnrichedPrompt("Enriched prompt")
                .build();

        when(promptServiceBlockingStub.enrichPrompt(any(PromptServiceOuterClass.EnrichPromptRequest.class)))
                .thenReturn(grpcResponse);

        // When
        String enrichedPrompt = promptServiceClient.enrichPrompt(request);

        // Then
        assertEquals("Enriched prompt", enrichedPrompt);
    }

    @Test
    void optimizePrompt_withGrpcException_shouldThrowRuntimeException() {
        // Given
        OptimizePromptRequest request = new OptimizePromptRequest();
        request.setPrompt("Test prompt");

        when(promptServiceBlockingStub.optimizePrompt(any(PromptServiceOuterClass.OptimizePromptRequest.class)))
                .thenThrow(new RuntimeException("gRPC error"));

        // When & Then
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            promptServiceClient.optimizePrompt(request);
        });
        
        assertTrue(exception.getMessage().contains("Failed to optimize prompt via gRPC"));
    }

    @Test
    void detectIntent_withGrpcException_shouldThrowRuntimeException() {
        // Given
        DetectIntentRequest request = new DetectIntentRequest();
        request.setPrompt("Test prompt");

        when(promptServiceBlockingStub.detectIntent(any(PromptServiceOuterClass.DetectIntentRequest.class)))
                .thenThrow(new RuntimeException("gRPC error"));

        // When & Then
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            promptServiceClient.detectIntent(request);
        });
        
        assertTrue(exception.getMessage().contains("Failed to detect intent via gRPC"));
    }

    @Test
    void constructor_shouldCreateInstance() {
        // When
        PromptServiceClient client = new PromptServiceClient();

        // Then
        assertNotNull(client);
    }
}
