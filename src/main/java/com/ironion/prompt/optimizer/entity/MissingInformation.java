package com.ironion.prompt.optimizer.entity;

import lombok.Data;

@Data
public class MissingInformation {
    
    /**
     * 问题
     */
    private String question;
    
    /**
     * 回答
     */
    private String answer;
}
