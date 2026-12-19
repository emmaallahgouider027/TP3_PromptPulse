
package com.novastack.promptpulse.dto;

public class QuotaResponse {

    private Long consumedTokens;
    private Long remainingQuota;
    private double usagePercentage;
    private String status;

    public QuotaResponse(Long consumedTokens,
                         Long remainingQuota,
                         double usagePercentage,
                         String status) {

        this.consumedTokens = consumedTokens;
        this.remainingQuota = remainingQuota;
        this.usagePercentage = usagePercentage;
        this.status = status;
    }

    public Long getConsumedTokens() {
        return consumedTokens;
    }

    public Long getRemainingQuota() {
        return remainingQuota;
    }

    public double getUsagePercentage() {
        return usagePercentage;
    }

    public String getStatus() {
        return status;
    }
}
