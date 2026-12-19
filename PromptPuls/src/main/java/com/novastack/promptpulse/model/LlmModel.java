
package com.novastack.promptpulse.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.OneToMany;
import java.util.List;
import java.util.ArrayList;
import jakarta.persistence.ManyToMany;

@Entity
@Table(name = "llm_models")
public class LlmModel {
	@ManyToMany(mappedBy = "accessibleModels")
	private List<Engineer> engineers = new ArrayList<>();
	@OneToMany(mappedBy = "model")
	private List<UsageLog> usageLogs = new ArrayList<>();

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String provider;

    @Column(name = "model_name")
    private String modelName;

    private boolean active;

    // Constructeur sans paramètres
    public LlmModel() {
    }

    // Constructeur avec paramètres
    public LlmModel(String provider, String modelName, boolean active) {
        this.provider = provider;
        this.modelName = modelName;
        this.active = active;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProvider() {
        return provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
