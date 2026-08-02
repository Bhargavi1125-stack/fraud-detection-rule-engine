package com.company.fraud_detection_rule_engine.strategy;

import com.company.fraud_detection_rule_engine.entity.Transaction;

public interface FraudDetectionStrategy {
	 boolean evaluate(Transaction transaction);

	   
	    String getReasonCode();

}
