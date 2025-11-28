package com.ironion.prompt.optimizer.dto;

import com.ironion.prompt.optimizer.entity.MissingInformation;
import lombok.Data;

import java.util.List;

@Data
public class QuestionnaireRequest {
    
    /**
     * 意图类型
     */
    private String intent;

    /**
     * 补充的信息列表
     */
    private List<MissingInformation> missingInfos;
    
    /**
     * 原始提示词
     */
    private String originalPrompt;

    /**
     * 关键词列表
     */
    private List<String> keywords;
}
