package com.company.fraud_detection_rule_engine.strategy;


import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Component;

import com.company.fraud_detection_rule_engine.entity.Transaction;
import com.company.fraud_detection_rule_engine.enums.TransactionStatus;
import com.company.fraud_detection_rule_engine.repository.TransactionRepository;


@Component
public class RepeatedFailureStrategy 
        implements FraudDetectionStrategy {


    private final TransactionRepository transactionRepository;


    public RepeatedFailureStrategy(
            TransactionRepository transactionRepository) {

        this.transactionRepository = transactionRepository;
    }


    @Override
    public boolean evaluate(Transaction transaction) {


        LocalDateTime time =
                LocalDateTime.now()
                .minusMinutes(10);


        List<Transaction> failedTransactions =
                transactionRepository
                .findByCustomerIdAndStatusAndTimestampAfter(
                        transaction.getCustomerId(),
                        TransactionStatus.FAILED,
                        time);


        return failedTransactions.size() >= 3;
    }


    @Override
    public String getReasonCode() {

        return "REPEATED_FAILURE";
    }
}