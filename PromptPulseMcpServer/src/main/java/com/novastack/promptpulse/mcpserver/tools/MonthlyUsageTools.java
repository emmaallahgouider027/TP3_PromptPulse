package com.novastack.promptpulse.mcpserver.tools;

import org.springframework.stereotype.Component;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;

import com.novastack.promptpulse.mcpserver.model.Engineer;
import com.novastack.promptpulse.mcpserver.repository.EngineerRepository;
import com.novastack.promptpulse.mcpserver.repository.UsageLogRepository;

@Component
public class MonthlyUsageTools {

    private final EngineerRepository engineerRepository;
    private final UsageLogRepository usageLogRepository;

    public MonthlyUsageTools(
            EngineerRepository engineerRepository,
            UsageLogRepository usageLogRepository) {

        this.engineerRepository = engineerRepository;
        this.usageLogRepository = usageLogRepository;
    }

    @McpTool(
        name = "getMonthlyUsage",
        description = "Get the current month's token consumption, quota, remaining tokens and status for an engineer."
    )
    public String getMonthlyUsage(
            @McpToolParam(
                description = "The engineer's full name",
                required = true
            )
            String fullName) {

        Engineer engineer = engineerRepository.findByFullName(fullName)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Engineer not found: " + fullName));

        Long consumed = usageLogRepository.calculateMonthlyTokens(
                engineer.getId());

        Long quota = engineer.getMonthlyTokenLimit();

        Long remaining = Math.max(0L, quota - consumed);

        double percentage = quota > 0
                ? (consumed * 100.0) / quota
                : 0.0;

        String status;

        if (percentage >= 100) {
            status = "Quota reached";
        } else if (percentage >= 80) {
            status = "Near limit";
        } else {
            status = "Normal";
        }

        return String.format(
                "Engineer: %s%n" +
                "Consumed tokens this month: %d%n" +
                "Monthly quota: %d%n" +
                "Remaining tokens: %d%n" +
                "Usage percentage: %.2f%%%n" +
                "Status: %s",
                engineer.getFullName(),
                consumed,
                quota,
                remaining,
                percentage,
                status
        );
    }
}