package com.novastack.promptpulse.service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.novastack.promptpulse.exception.ResourceNotFoundException;
import com.novastack.promptpulse.dto.EngineerResponse;
import com.novastack.promptpulse.model.Engineer;
import com.novastack.promptpulse.repository.EngineerRepository;
import com.novastack.promptpulse.dto.QuotaResponse;
import com.novastack.promptpulse.repository.UsageLogRepository;
@Service
public class EngineerService {
	private final UsageLogRepository usageLogRepository;

    private final EngineerRepository engineerRepository;

    public EngineerService(EngineerRepository engineerRepository,
            UsageLogRepository usageLogRepository) {

this.engineerRepository = engineerRepository;
this.usageLogRepository = usageLogRepository;
}

    public List<EngineerResponse> getAllEngineers() {

        List<Engineer> engineers = engineerRepository.findAll();

        return engineers.stream()
                .map(EngineerResponse::new)
                .toList();
    }

public QuotaResponse getEngineerQuota(Long engineerId) {

    // 1. Récupérer l'ingénieur
	Engineer engineer = engineerRepository.findById(engineerId)
	        .orElseThrow(() ->
	                new ResourceNotFoundException("Engineer not found"));

    // 2. Calculer les tokens consommés ce mois
    Long consumed = usageLogRepository.calculateMonthlyTokens(engineerId);

    // 3. Récupérer le quota mensuel
    Long quota = engineer.getMonthlyTokenLimit().longValue();

    // 4. Calculer le quota restant
    Long remaining = Math.max(0L, quota - consumed);

    // 5. Calculer le pourcentage utilisé
    double percentage = (consumed * 100.0) / quota;

    // 6. Déterminer le statut
    String status;

    if (percentage >= 100) {
        status = "Quota reached";
    } else if (percentage >= 80) {
        status = "Near limit";
    } else {
        status = "Normal";
    }

    // 7. Retourner le résultat
    return new QuotaResponse(
            consumed,
            remaining,
            percentage,
            status
    );
}

}