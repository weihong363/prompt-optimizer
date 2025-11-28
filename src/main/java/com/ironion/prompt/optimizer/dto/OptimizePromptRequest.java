package com.ironion.prompt.optimizer.dto;

import lombok.Data;

@Data
public class OptimizePromptRequest {
    private String prompt;
    private String platform = "";
}
