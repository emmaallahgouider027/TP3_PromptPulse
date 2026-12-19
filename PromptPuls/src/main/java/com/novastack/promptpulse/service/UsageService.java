
package com.novastack.promptpulse.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.novastack.promptpulse.model.Engineer;
import com.novastack.promptpulse.model.LlmModel;
import com.novastack.promptpulse.model.UsageLog;

import com.novastack.promptpulse.repository.EngineerRepository;
import com.novastack.promptpulse.repository.LlmModelRepository;
import com.novastack.promptpulse.repository.UsageLogRepository;

import java.time.LocalDateTime;
import java.util.List;

import com.novastack.promptpulse.dto.UsageResponse;
import com.novastack.promptpulse.exception.ResourceNotFoundException;
@Service
public class UsageService {

    private final EngineerRepository engineerRepository;
    private final LlmModelRepository llmModelRepository;
    private final UsageLogRepository usageLogRepository;

    public UsageService(
            EngineerRepository engineerRepository,
            LlmModelRepository llmModelRepository,
            UsageLogRepository usageLogRepository) {

        this.engineerRepository = engineerRepository;
        this.llmModelRepository = llmModelRepository;
        this.usageLogRepository = usageLogRepository;
    }

    public List<UsageResponse> getAllUsages() {

        return usageLogRepository.findAll()
                .stream()
                .map(UsageResponse::new)
                .toList();
    }

@Transactional
public UsageLog recordUsage(
        Long engineerId,
        Long modelId,
        Integer inputTokens,
        Integer outputTokens,
        String purpose) {

    // 1. Vérifier l'existence de l'ingénieur
    Engineer engineer = engineerRepository.findById(engineerId)
    		.orElseThrow(() -> new ResourceNotFoundException("Engineer not found"));

    // 2. Vérifier l'existence du modèle
    LlmModel model = llmModelRepository.findById(modelId)
    		.orElseThrow(() -> new ResourceNotFoundException("Model not found"));
    // 3. Vérifier si l'ingénieur est actif
    if (!engineer.isActive()) {
        throw new IllegalArgumentException("Engineer is inactive");
    }

    // 4. Vérifier si le modèle est actif
    if (!model.isActive()) {
        throw new IllegalArgumentException("Model is inactive");
    }

    // 5. Vérifier les tokens
    if (inputTokens == null || outputTokens == null
            || inputTokens < 0 || outputTokens < 0) {
        throw new IllegalArgumentException("Tokens must be non-negative");
    }

    // 6. Créer le nouvel historique
    UsageLog usageLog = new UsageLog(
            inputTokens,
            outputTokens,
            purpose,
            LocalDateTime.now()
    );

    // 7. Associer l'ingénieur et le modèle
    usageLog.setEngineer(engineer);
    usageLog.setModel(model);

    // 8. Enregistrer dans la base de données
    return usageLogRepository.save(usageLog);
}


}
