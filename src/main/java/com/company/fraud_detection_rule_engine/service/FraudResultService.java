package com.company.fraud_detection_rule_engine.service;

import com.company.fraud_detection_rule_engine.dto.FraudResultResponseDTO;

public interface FraudResultService {
	 FraudResultResponseDTO getFraudResult(Long transactionId);

}
