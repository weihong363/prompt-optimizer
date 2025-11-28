package com.ironion.prompt.optimizer.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.google.gson.annotations.SerializedName;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class OptimizePromptResponse {
    @SerializedName("originalPrompt_")
    private String originalPrompt;

    @SerializedName("optimizedPrompt_")
    private String optimizedPrompt;

    @SerializedName("detectedIntent_")
    private String detectedIntent;

    @SerializedName("confidence_")
    private float confidence;

    @SerializedName("targetPlatform_")
    private String targetPlatform;

    @SerializedName("keyInformation_")
    private KeyInformation keyInformation;
}
