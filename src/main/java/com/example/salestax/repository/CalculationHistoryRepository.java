package com.example.salestax.repository;

import com.example.salestax.entity.CalculationHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CalculationHistoryRepository extends JpaRepository<CalculationHistory, Long> {
    
    List<CalculationHistory> findByCalculationType(String calculationType);
    
    List<CalculationHistory> findByCreatedAtBetween(LocalDateTime startDate, LocalDateTime endDate);
    
    @Query("SELECT c FROM CalculationHistory c WHERE c.createdAt >= :date ORDER BY c.createdAt DESC")
    List<CalculationHistory> findRecentCalculations(@Param("date") LocalDateTime date);
    
    @Query("SELECT COUNT(c) FROM CalculationHistory c WHERE c.calculationType = :type")
    Long countByCalculationType(@Param("type") String calculationType);
}
