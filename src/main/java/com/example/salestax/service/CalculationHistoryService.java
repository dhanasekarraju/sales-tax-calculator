package com.example.salestax.service;

import com.example.salestax.entity.CalculationHistory;
import com.example.salestax.repository.CalculationHistoryRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@Slf4j
public class CalculationHistoryService {

    private final CalculationHistoryRepository repository;
    private final ObjectMapper objectMapper;

    @Autowired
    public CalculationHistoryService(CalculationHistoryRepository repository, ObjectMapper objectMapper) {
        this.repository = repository;
        this.objectMapper = objectMapper;
    }

    public void saveCalculation(Object request, BigDecimal totalTax, BigDecimal totalCost, String calculationType) {
        try {
            String requestData = objectMapper.writeValueAsString(request);
            CalculationHistory history = new CalculationHistory(requestData, totalTax, totalCost, calculationType);
            repository.save(history);
        } catch (JsonProcessingException e) {
            log.error("Failed to save calculation history: {}", e.getMessage());
        }
    }
}
