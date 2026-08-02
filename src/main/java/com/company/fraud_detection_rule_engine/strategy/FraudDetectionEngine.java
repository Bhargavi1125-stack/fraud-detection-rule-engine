package com.company.fraud_detection_rule_engine.strategy;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.company.fraud_detection_rule_engine.entity.Transaction;

@Component
public class FraudDetectionEngine {

    private final List<FraudDetectionStrategy> strategies;

    public FraudDetectionEngine(List<FraudDetectionStrategy> strategies) {
        this.strategies = strategies;
    }

    public List<String> evaluate(Transaction transaction) {

        List<String> reasonCodes = new ArrayList<>();

        for (FraudDetectionStrategy strategy : strategies) {

            if (strategy.evaluate(transaction)) {
                reasonCodes.add(strategy.getReasonCode());
            }
        }

        return reasonCodes;
    }

}