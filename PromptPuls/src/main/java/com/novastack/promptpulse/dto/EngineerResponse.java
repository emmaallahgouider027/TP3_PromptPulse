package com.novastack.promptpulse.dto;

import com.novastack.promptpulse.model.Engineer;

public class EngineerResponse {

    private Long id;
    private String fullName;
    private String team;
    private Integer monthlyTokenLimit;
    private boolean active;

    public EngineerResponse(Engineer engineer) {
        this.id = engineer.getId();
        this.fullName = engineer.getFullName();
        this.team = engineer.getTeam();
        this.monthlyTokenLimit = engineer.getMonthlyTokenLimit();
        this.active = engineer.isActive();
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getTeam() {
        return team;
    }

    public Integer getMonthlyTokenLimit() {
        return monthlyTokenLimit;
    }

    public boolean isActive() {
        return active;
    }
}