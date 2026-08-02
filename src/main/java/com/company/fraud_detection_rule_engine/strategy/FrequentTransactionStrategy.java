package com.company.fraud_detection_rule_engine.strategy;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Component;

import com.company.fraud_detection_rule_engine.entity.Transaction;
import com.company.fraud_detection_rule_engine.repository.TransactionRepository;

@Component
public class FrequentTransactionStrategy 
        implements FraudDetectionStrategy {


    private final TransactionRepository transactionRepository;


    public FrequentTransactionStrategy(
            TransactionRepository transactionRepository) {

        this.transactionRepository = transactionRepository;
    }


    @Override
    public boolean evaluate(Transaction transaction) {


        LocalDateTime time =
                LocalDateTime.now()
                .minusMinutes(1);


        List<Transaction> transactions =
                transactionRepository
                .findByCustomerIdAndTimestampAfter(
                        transaction.getCustomerId(),
                        time);


        return transactions.size() > 5;
    }


    @Override
    public String getReasonCode() {

        return "FREQUENT_TRANSACTION";
    }
}