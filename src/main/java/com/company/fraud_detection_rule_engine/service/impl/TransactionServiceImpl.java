package com.company.fraud_detection_rule_engine.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.company.fraud_detection_rule_engine.dto.TransactionRequestDTO;
import com.company.fraud_detection_rule_engine.dto.TransactionResponseDTO;
import com.company.fraud_detection_rule_engine.entity.FraudResult;
import com.company.fraud_detection_rule_engine.entity.Transaction;
import com.company.fraud_detection_rule_engine.enums.FraudStatus;
import com.company.fraud_detection_rule_engine.enums.TransactionStatus;
import com.company.fraud_detection_rule_engine.exception.ResourceNotFoundException;
import com.company.fraud_detection_rule_engine.repository.FraudResultRepository;
import com.company.fraud_detection_rule_engine.repository.TransactionRepository;
import com.company.fraud_detection_rule_engine.service.TransactionService;
import com.company.fraud_detection_rule_engine.strategy.FraudDetectionEngine;

@Service
@Transactional
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final FraudResultRepository fraudResultRepository;
    private final FraudDetectionEngine fraudDetectionEngine;

    public TransactionServiceImpl(TransactionRepository transactionRepository,
                                  FraudResultRepository fraudResultRepository,
                                  FraudDetectionEngine fraudDetectionEngine) {

        this.transactionRepository = transactionRepository;
        this.fraudResultRepository = fraudResultRepository;
        this.fraudDetectionEngine = fraudDetectionEngine;
    }

    @Override
    public TransactionResponseDTO processTransaction(TransactionRequestDTO request) {

        // Step 1: Check duplicate transaction (Idempotency)
        Optional<Transaction> existingTransaction =
                transactionRepository.findByTransactionId(request.getTransactionId());

        if (existingTransaction.isPresent()) {

            Transaction transaction = existingTransaction.get();

            TransactionResponseDTO response = new TransactionResponseDTO();
            response.setTransactionId(transaction.getTransactionId());
            response.setStatus(transaction.getStatus());
            response.setMessage("Duplicate transaction. Already processed.");
            

            return response;
        }

        // Step 2: Convert DTO to Entity
        Transaction transaction = new Transaction();

        transaction.setTransactionId(request.getTransactionId());
        transaction.setCustomerId(request.getCustomerId());
        transaction.setMerchantId(request.getMerchantId());
        transaction.setAmount(request.getAmount());
        transaction.setCurrency(request.getCurrency());
        transaction.setCountry(request.getCountry());

        transaction.setStatus(TransactionStatus.SUCCESS);
        transaction.setTimestamp(LocalDateTime.now());

        // Step 3: Save Transaction
        transaction = transactionRepository.save(transaction);

        // Step 4: Execute Fraud Detection
        List<String> reasonCodes =
                fraudDetectionEngine.evaluate(transaction);

        // Step 5: Decide Fraud Status
        FraudStatus fraudStatus;

        if (reasonCodes.isEmpty()) {

            fraudStatus = FraudStatus.SAFE;

        } else if (reasonCodes.size() == 1) {

            fraudStatus = FraudStatus.SUSPICIOUS;

        } else {

            fraudStatus = FraudStatus.FRAUD;
        }

        // Step 6: Save Fraud Result
        FraudResult fraudResult = new FraudResult();

        fraudResult.setTransaction(transaction);
        fraudResult.setFraudStatus(fraudStatus);
        fraudResult.setReasonCode(String.join(", ", reasonCodes));
        fraudResult.setProcessedAt(LocalDateTime.now());

        fraudResultRepository.save(fraudResult);

        // Step 7: Prepare Response
        TransactionResponseDTO response = new TransactionResponseDTO();

        response.setTransactionId(transaction.getTransactionId());
        response.setStatus(transaction.getStatus());
        response.setFraudStatus(fraudStatus);
        response.setMessage("Transaction processed successfully.");

        return response;
    }

    @Override
    public TransactionResponseDTO getTransactionById(Long id) {

        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Transaction not found with id : " + id));

        TransactionResponseDTO response = new TransactionResponseDTO();

        response.setTransactionId(transaction.getTransactionId());
        response.setStatus(transaction.getStatus());
        response.setMessage("Transaction retrieved successfully.");

        return response;
    }

}