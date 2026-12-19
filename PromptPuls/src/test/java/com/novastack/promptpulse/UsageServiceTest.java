package com.novastack.promptpulse;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.novastack.promptpulse.model.UsageLog;
import com.novastack.promptpulse.service.UsageService;

@SpringBootTest
class UsageServiceTest {

    @Autowired
    private UsageService usageService;

    @Test
    void testRecordUsage() {

        UsageLog log = usageService.recordUsage(
            1L,
            1L,
            500,
            200,
            "Testing"
        );

        assertNotNull(log.getId());
        assertEquals(500, log.getInputTokens());
        assertEquals(200, log.getOutputTokens());

        System.out.println("Usage enregistré avec succès !");
    }
    @Test
    void testNegativeTokens() {

        assertThrows(IllegalArgumentException.class, () -> {
            usageService.recordUsage(
                1L,
                1L,
                -100,
                200,
                "Invalid test"
            );
        });

        System.out.println("Les tokens négatifs sont refusés !");
    }
    @Test
    void testEngineerNotFound() {

        assertThrows(IllegalArgumentException.class, () -> {
            usageService.recordUsage(
                999L,
                1L,
                100,
                200,
                "Testing"
            );
        });

        System.out.println("Un ingénieur inexistant est refusé !");
    }
    @Test
    void testModelNotFound() {

        assertThrows(IllegalArgumentException.class, () -> {
            usageService.recordUsage(
                1L,
                999L,
                100,
                200,
                "Testing"
            );
        });

        System.out.println("Un modèle inexistant est refusé !");
    }
    @Test
    void testInactiveEngineer() {

        assertThrows(IllegalArgumentException.class, () -> {
            usageService.recordUsage(
                1L,
                1L,
                100,
                200,
                "Testing"
            );
        });

        System.out.println("Un ingénieur inactif est refusé !");
    }
    @Test
    void testNullTokens() {

        assertThrows(IllegalArgumentException.class, () -> {
            usageService.recordUsage(
                1L,
                1L,
                null,
                200,
                "Testing"
            );
        });
    }
}