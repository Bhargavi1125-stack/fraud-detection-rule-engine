package com.company.fraud_detection_rule_engine.service;

import com.company.fraud_detection_rule_engine.dto.TransactionRequestDTO;
import com.company.fraud_detection_rule_engine.dto.TransactionResponseDTO;

public interface TransactionService {
	 TransactionResponseDTO processTransaction(TransactionRequestDTO request);

	    TransactionResponseDTO getTransactionById(Long id);

}
