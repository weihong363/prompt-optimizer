package com.ironion.prompt.optimizer.grpc;

import com.google.gson.Gson;
import com.ironion.prompt.optimizer.dto.DetectIntentRequest;
import com.ironion.prompt.optimizer.dto.DetectIntentResponse;
import com.ironion.prompt.optimizer.dto.OptimizePromptRequest;
import com.ironion.prompt.optimizer.dto.OptimizePromptResponse;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;
import prompt.PromptServiceGrpc;
import prompt.PromptServiceOuterClass;

import java.util.stream.Collectors;

@Service
public class PromptServiceClient {

    @GrpcClient("prompt-service")
    private PromptServiceGrpc.PromptServiceBlockingStub promptServiceBlockingStub;

    private final Gson gson = new Gson();

    public OptimizePromptResponse optimizePrompt(OptimizePromptRequest request) {
        try {
            // DTO转gRPC对象
            PromptServiceOuterClass.OptimizePromptRequest grpcRequest = PromptServiceOuterClass.OptimizePromptRequest.newBuilder()
                    .setPrompt(request.getPrompt())
                    .setPlatform(request.getPlatform())
                    .build();

            // 调用gRPC服务
            PromptServiceOuterClass.OptimizePromptResponse grpcResponse = promptServiceBlockingStub.optimizePrompt(grpcRequest);

            // gRPC对象转DTO
            return gson.fromJson(gson.toJson(grpcResponse), OptimizePromptResponse.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to optimize prompt via gRPC", e);
        }
    }

    public DetectIntentResponse detectIntent(DetectIntentRequest request) {
        try {
            // DTO转gRPC对象
            PromptServiceOuterClass.DetectIntentRequest grpcRequest = PromptServiceOuterClass.DetectIntentRequest.newBuilder()
                    .setPrompt(request.getPrompt())
                    .build();

            // 调用gRPC服务
            PromptServiceOuterClass.DetectIntentResponse grpcResponse = promptServiceBlockingStub.detectIntent(grpcRequest);

            // gRPC对象转DTO
            return gson.fromJson(gson.toJson(grpcResponse), DetectIntentResponse.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to detect intent via gRPC", e);
        }
    }

    public String enrichPrompt(com.ironion.prompt.optimizer.dto.QuestionnaireRequest request) {
        try {
            // DTO转gRPC对象
            PromptServiceOuterClass.EnrichPromptRequest.Builder builder = PromptServiceOuterClass.EnrichPromptRequest.newBuilder()
                    .setIntent(request.getIntent() != null ? request.getIntent() : "")
                    .setOriginalPrompt(request.getOriginalPrompt() != null ? request.getOriginalPrompt() : "")
                    .addAllKeywords(request.getKeywords() != null ? request.getKeywords() : java.util.Collections.emptyList());

            // Convert MissingInformation list
            if (request.getMissingInfos() != null) {
                builder.addAllMissingInfos(
                    request.getMissingInfos().stream()
                        .map(missingInfo -> PromptServiceOuterClass.MissingInformation.newBuilder()
                            .setQuestion(missingInfo.getQuestion() != null ? missingInfo.getQuestion() : "")
                            .setAnswer(missingInfo.getAnswer() != null ? missingInfo.getAnswer() : "")
                            .build())
                        .collect(Collectors.toList())
                );
            }

            PromptServiceOuterClass.EnrichPromptRequest grpcRequest = builder.build();

            // 调用gRPC服务
            PromptServiceOuterClass.EnrichPromptResponse grpcResponse = promptServiceBlockingStub.enrichPrompt(grpcRequest);

            // 返回丰富后的提示词
            return grpcResponse.getEnrichedPrompt();
        } catch (Exception e) {
            throw new RuntimeException("Failed to enrich prompt via gRPC", e);
        }
    }
}
