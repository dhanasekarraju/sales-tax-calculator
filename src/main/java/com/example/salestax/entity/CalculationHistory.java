package com.example.salestax.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "calculation_history")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CalculationHistory {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "request_data", columnDefinition = "TEXT")
    private String requestData;
    
    @Column(name = "total_tax", precision = 10, scale = 2)
    private BigDecimal totalTax;
    
    @Column(name = "total_cost", precision = 10, scale = 2)
    private BigDecimal totalCost;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "calculation_type")
    private String calculationType;

    public CalculationHistory(String requestData, BigDecimal totalTax, BigDecimal totalCost, String calculationType) {
        this.requestData = requestData;
        this.totalTax = totalTax;
        this.totalCost = totalCost;
        this.calculationType = calculationType;
        this.createdAt = LocalDateTime.now();
    }
}
