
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
import jakarta.persistence.JoinTable;
import jakarta.persistence.JoinColumn;

@Entity
@Table(name = "engineers")
public class Engineer {
	@ManyToMany
	@JoinTable(
	    name = "engineer_models",
	    joinColumns = @JoinColumn(name = "engineer_id"),
	    inverseJoinColumns = @JoinColumn(name = "model_id")
	)
	private List<LlmModel> accessibleModels = new ArrayList<>();
	@OneToMany(mappedBy = "engineer")
	private List<UsageLog> usageLogs = new ArrayList<>();

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    private String team;

    @Column(name = "monthly_token_limit")
    private Integer monthlyTokenLimit;

    private boolean active;

    // Constructeur sans paramètres
    public Engineer() {
    }

    // Constructeur avec paramètres
    public Engineer(String fullName, String team,
                    Integer monthlyTokenLimit, boolean active) {
        this.fullName = fullName;
        this.team = team;
        this.monthlyTokenLimit = monthlyTokenLimit;
        this.active = active;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getTeam() {
        return team;
    }

    public void setTeam(String team) {
        this.team = team;
    }

    public Integer getMonthlyTokenLimit() {
        return monthlyTokenLimit;
    }

    public void setMonthlyTokenLimit(Integer monthlyTokenLimit) {
        this.monthlyTokenLimit = monthlyTokenLimit;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
