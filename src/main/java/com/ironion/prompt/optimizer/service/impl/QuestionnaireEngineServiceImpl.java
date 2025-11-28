package com.ironion.prompt.optimizer.service.impl;

import com.ironion.prompt.optimizer.dto.QuestionnaireRequest;
import com.ironion.prompt.optimizer.grpc.PromptServiceClient;
import com.ironion.prompt.optimizer.service.QuestionnaireEngineService;
import org.springframework.stereotype.Service;

@Service
public class QuestionnaireEngineServiceImpl implements QuestionnaireEngineService {

    private final PromptServiceClient promptServiceClient;

    public QuestionnaireEngineServiceImpl(PromptServiceClient promptServiceClient) {
        this.promptServiceClient = promptServiceClient;
    }

    /**
     * 根据用户输入的缺失信息和关键词，结合原始提示词和意图类型重新生成丰富过的提示词
     * @param request 问卷请求对象
     * @return 丰富后的提示词
     */
    @Override
    public String enrichPrompt(QuestionnaireRequest request) {
        return promptServiceClient.enrichPrompt(request);
    }
}
