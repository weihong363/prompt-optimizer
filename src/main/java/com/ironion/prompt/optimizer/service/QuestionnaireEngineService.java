package com.ironion.prompt.optimizer.service;

import com.ironion.prompt.optimizer.dto.QuestionnaireRequest;

public interface QuestionnaireEngineService {


    /**
     * 丰富提示词
     * @param request
     * @return
     */
    String enrichPrompt(QuestionnaireRequest request);
}
