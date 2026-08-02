package com.company.fraud_detection_rule_engine.strategy;


import java.util.Optional;

import org.springframework.stereotype.Component;

import com.company.fraud_detection_rule_engine.entity.Transaction;
import com.company.fraud_detection_rule_engine.repository.TransactionRepository;


@Component
public class GeoAnomalyStrategy 
        implements FraudDetectionStrategy {


    private final TransactionRepository transactionRepository;


    public GeoAnomalyStrategy(
            TransactionRepository transactionRepository) {

        this.transactionRepository = transactionRepository;
    }


    @Override
    public boolean evaluate(Transaction transaction) {


        Optional<Transaction> previousTransaction =
                transactionRepository
                .findTopByCustomerIdOrderByTimestampDesc(
                        transaction.getCustomerId());


        if(previousTransaction.isPresent()) {


            Transaction previous =
                    previousTransaction.get();


            return !previous.getCountry()
                    .equalsIgnoreCase(
                    transaction.getCountry());
        }


        return false;
    }


    @Override
    public String getReasonCode() {

        return "GEO_ANOMALY";
    }
}