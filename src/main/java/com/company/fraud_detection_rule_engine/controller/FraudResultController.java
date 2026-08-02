package com.company.fraud_detection_rule_engine.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.company.fraud_detection_rule_engine.dto.FraudResultResponseDTO;
import com.company.fraud_detection_rule_engine.service.FraudResultService;

@RestController
@RequestMapping("/api/fraud-results")
public class FraudResultController {

    private final FraudResultService fraudResultService;

    public FraudResultController(
            FraudResultService fraudResultService) {

        this.fraudResultService = fraudResultService;
    }

    @GetMapping("/{transactionId}")
    public ResponseEntity<FraudResultResponseDTO> getFraudResult(
            @PathVariable Long transactionId) {

        return ResponseEntity.ok(
                fraudResultService.getFraudResult(transactionId));
    }
}