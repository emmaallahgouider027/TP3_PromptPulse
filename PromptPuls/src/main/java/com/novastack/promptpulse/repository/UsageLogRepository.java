package com.novastack.promptpulse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.novastack.promptpulse.model.UsageLog;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
public interface UsageLogRepository
        extends JpaRepository<UsageLog, Long> {
	@Query("""
		    SELECT COALESCE(SUM(u.inputTokens + u.outputTokens), 0)
		    FROM UsageLog u
		    WHERE u.engineer.id = :engineerId
		    AND YEAR(u.usedAt) = YEAR(CURRENT_DATE)
		    AND MONTH(u.usedAt) = MONTH(CURRENT_DATE)
		""")
		Long calculateMonthlyTokens(@Param("engineerId") Long engineerId);

}