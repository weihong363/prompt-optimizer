package com.ironion.prompt.optimizer.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.google.gson.annotations.SerializedName;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class KeyInformation {
    @SerializedName("intent_")
    private String intent;

    @SerializedName("originalPrompt_")
    private String originalPrompt;

    @SerializedName("entities_")
    private List<String> entities;

    @SerializedName("keywords_")
    private List<String> keywords;

    @SerializedName("taskDescription_")
    private String taskDescription;

    @SerializedName("specificRequirements_")
    private List<String> specificRequirements;

    @SerializedName("missingInformation_")
    private List<String> missingInformation;
}

