package com.novastack.promptpulse.dto;

import com.novastack.promptpulse.model.LlmModel;

public class ModelResponse {

    private Long id;
    private String provider;
    private String modelName;
    private boolean active;

    public ModelResponse(LlmModel model) {
        this.id = model.getId();
        this.provider = model.getProvider();
        this.modelName = model.getModelName();
        this.active = model.isActive();
    }

    public Long getId() {
        return id;
    }

    public String getProvider() {
        return provider;
    }

    public String getModelName() {
        return modelName;
    }

    public boolean isActive() {
        return active;
    }
}