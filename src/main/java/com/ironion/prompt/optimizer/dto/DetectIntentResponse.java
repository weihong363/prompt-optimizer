package com.ironion.prompt.optimizer.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.google.gson.annotations.SerializedName;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class DetectIntentResponse {
    @SerializedName("prompt_")
    private String prompt;

    @SerializedName("intent_")
    private String intent;

    @SerializedName("confidence_")
    private float confidence;

    @SerializedName("keyInformation_")
    private KeyInformation keyInformation;
}
