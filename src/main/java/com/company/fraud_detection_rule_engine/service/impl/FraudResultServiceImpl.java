package com.company.fraud_detection_rule_engine.service.impl;

import org.springframework.stereotype.Service;

import com.company.fraud_detection_rule_engine.dto.FraudResultResponseDTO;
import com.company.fraud_detection_rule_engine.entity.FraudResult;
import com.company.fraud_detection_rule_engine.repository.FraudResultRepository;
import com.company.fraud_detection_rule_engine.service.FraudResultService;


@Service
public class FraudResultServiceImpl implements FraudResultService {


    private final FraudResultRepository fraudResultRepository;


    public FraudResultServiceImpl(FraudResultRepository fraudResultRepository) {

        this.fraudResultRepository = fraudResultRepository;
    }


    @Override
    public FraudResultResponseDTO getFraudResult(Long transactionId) {


        // Step 1: Find fraud result by transaction id

        FraudResult fraudResult =
                fraudResultRepository.findByTransactionId(transactionId)
                .orElseThrow(() ->
                        new RuntimeException(
                        "Fraud result not found for transaction id: "
                        + transactionId));


        // Step 2: Convert Entity to DTO

        FraudResultResponseDTO response =
                new FraudResultResponseDTO();


        response.setTransactionId(
                fraudResult.getTransaction()
                .getTransactionId());


        response.setFraudStatus(
                fraudResult.getFraudStatus());


        response.setReasonCode(
                fraudResult.getReasonCode());


        // Step 3: Return response

        return response;
    }

}