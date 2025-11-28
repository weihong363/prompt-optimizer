package com.ironion.prompt.optimizer.controller;

import com.ironion.prompt.optimizer.dto.*;
import com.ironion.prompt.optimizer.grpc.PromptServiceClient;
import com.ironion.prompt.optimizer.service.QuestionnaireEngineService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/prompt")
@Tag(name = "Prompt Interpreter", description = "API for interpreting user prompts and generating questionnaires")
public class PromptOptimizerController {

    private final QuestionnaireEngineService questionnaireEngineService;
    private final PromptServiceClient promptServiceClient;

    public PromptOptimizerController(
            QuestionnaireEngineService questionnaireEngineService, PromptServiceClient promptServiceClient) {
        this.questionnaireEngineService = questionnaireEngineService;
        this.promptServiceClient = promptServiceClient;
    }

    /**
     * 通过gRPC客户端优化提示词
     *
     * @param request 优化请求
     * @return 优化响应
     */
    @PostMapping("/optimize")
    @Operation(
            summary = "优化提示词",
            description = "通过gRPC客户端调用服务来优化用户提供的提示词"
    )
    @ApiResponse(responseCode = "200", description = "成功优化提示词",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = OptimizePromptResponse.class)))
    public OptimizePromptResponse optimizePrompt(
            @Parameter(description = "优化提示词请求参数")
            @RequestBody OptimizePromptRequest request) {
        return promptServiceClient.optimizePrompt(request);
    }

    /**
     * 通过gRPC客户端检测意图
     *
     * @param request 检测意图请求
     * @return 检测意图响应
     */
    @PostMapping("/detect-intent")
    @Operation(
            summary = "检测意图",
            description = "通过gRPC客户端调用服务来检测用户输入的意图"
    )
    @ApiResponse(responseCode = "200", description = "成功检测意图",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = DetectIntentResponse.class)))
    public DetectIntentResponse detectIntent(
            @Parameter(description = "检测意图请求参数")
            @RequestBody DetectIntentRequest request) {
        return promptServiceClient.detectIntent(request);
    }

    /**
     * 丰富提示词（通过本地服务）
     *
     * @param questionnaireRequest 问卷请求对象
     * @return 丰富后的提示词
     */
    @PostMapping("/enrich")
    @Operation(
        summary = "丰富提示词",
        description = "根据用户输入的缺失信息和关键词，结合原始提示词和意图类型重新生成丰富过的提示词"
    )
    @ApiResponse(responseCode = "200", description = "成功丰富提示词", 
        content = @Content(mediaType = "application/json", 
            schema = @Schema(implementation = String.class)))
    public String enrichPrompt(
        @Parameter(description = "问卷请求对象") 
        @RequestBody QuestionnaireRequest questionnaireRequest) {
        return questionnaireEngineService.enrichPrompt(questionnaireRequest);
    }
}
