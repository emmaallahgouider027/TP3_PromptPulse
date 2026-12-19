package com.novastack.promptpulse.dto;

import java.time.LocalDateTime;
import java.util.List;
import com.novastack.promptpulse.model.UsageLog;
import com.novastack.promptpulse.dto.UsageResponse;
public class UsageResponse {

    private Long id;
    private String engineerName;
    private String modelName;
    private Integer inputTokens;
    private Integer outputTokens;
    private String purpose;
    private LocalDateTime usedAt;

    public UsageResponse(UsageLog usage) {
        this.id = usage.getId();
        this.engineerName = usage.getEngineer().getFullName();
        this.modelName = usage.getModel().getModelName();
        this.inputTokens = usage.getInputTokens();
        this.outputTokens = usage.getOutputTokens();
        this.purpose = usage.getPurpose();
        this.usedAt = usage.getUsedAt();
    }

    public Long getId() {
        return id;
    }

    public String getEngineerName() {
        return engineerName;
    }

    public String getModelName() {
        return modelName;
    }

    public Integer getInputTokens() {
        return inputTokens;
    }

    public Integer getOutputTokens() {
        return outputTokens;
    }

    public String getPurpose() {
        return purpose;
    }

    public LocalDateTime getUsedAt() {
        return usedAt;
    }
}
