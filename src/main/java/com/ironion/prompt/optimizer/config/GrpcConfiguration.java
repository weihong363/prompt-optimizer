package com.ironion.prompt.optimizer.config;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.Server;
import io.grpc.ServerBuilder;
import io.grpc.stub.StreamObserver;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import prompt.PromptServiceGrpc;
import prompt.PromptServiceOuterClass;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import java.io.IOException;

@Configuration
public class GrpcConfiguration {

    @Value("${grpc.server.port:50051}")
    private int serverPort;

    @Value("${grpc.client.host:localhost}")
    private String clientHost;

    @Value("${grpc.client.port:50051}")
    private int clientPort;

    private Server server;

    @PostConstruct
    public void startInProcessServer() throws IOException {
        // 启动一个进程内服务器用于测试和开发
        server = ServerBuilder.forPort(serverPort)
            .addService(new PromptServiceImpl())
            .build()
            .start();

        // 添加关闭钩子
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            if (server != null) {
                server.shutdown();
            }
        }));
    }

    @PreDestroy
    public void stopServer() {
        if (server != null) {
            server.shutdown();
        }
    }

    @Bean
    public ManagedChannel promptServiceChannel() {
        // 连接到进程内服务器
        return ManagedChannelBuilder
                .forAddress(clientHost, clientPort)
                .usePlaintext()
                .build();
    }

    // 内置的gRPC服务实现，用于开发和测试
    static class PromptServiceImpl extends PromptServiceGrpc.PromptServiceImplBase {
        
        @Override
        public void optimizePrompt(PromptServiceOuterClass.OptimizePromptRequest request,
                                  StreamObserver<PromptServiceOuterClass.OptimizePromptResponse> responseObserver) {
            PromptServiceOuterClass.OptimizePromptResponse response = 
                PromptServiceOuterClass.OptimizePromptResponse.newBuilder()
                    .setOriginalPrompt(request.getPrompt())
                    .setOptimizedPrompt("Optimized: " + request.getPrompt())
                    .setDetectedIntent("test_intent")
                    .setConfidence(0.9f)
                    .setTargetPlatform(request.getPlatform())
                    .setKeyInformation(PromptServiceOuterClass.KeyInformation.newBuilder()
                        .setIntent("test_intent")
                        .setOriginalPrompt(request.getPrompt())
                        .addEntities("test_entity")
                        .addKeywords("test_keyword")
                        .setTaskDescription("Test task")
                        .build())
                    .build();
            
            responseObserver.onNext(response);
            responseObserver.onCompleted();
        }

        @Override
        public void detectIntent(PromptServiceOuterClass.DetectIntentRequest request,
                                StreamObserver<PromptServiceOuterClass.DetectIntentResponse> responseObserver) {
            PromptServiceOuterClass.DetectIntentResponse response = 
                PromptServiceOuterClass.DetectIntentResponse.newBuilder()
                    .setPrompt(request.getPrompt())
                    .setIntent("test_intent")
                    .setConfidence(0.8f)
                    .setKeyInformation(PromptServiceOuterClass.KeyInformation.newBuilder()
                        .setIntent("test_intent")
                        .setOriginalPrompt(request.getPrompt())
                        .addEntities("test_entity")
                        .addKeywords("test_keyword")
                        .setTaskDescription("Test task")
                        .build())
                    .build();
            
            responseObserver.onNext(response);
            responseObserver.onCompleted();
        }

        @Override
        public void enrichPrompt(PromptServiceOuterClass.EnrichPromptRequest request,
                                StreamObserver<PromptServiceOuterClass.EnrichPromptResponse> responseObserver) {
            PromptServiceOuterClass.EnrichPromptResponse response = 
                PromptServiceOuterClass.EnrichPromptResponse.newBuilder()
                    .setEnrichedPrompt("Enriched: " + request.getOriginalPrompt())
                    .build();
            
            responseObserver.onNext(response);
            responseObserver.onCompleted();
        }
    }
}
