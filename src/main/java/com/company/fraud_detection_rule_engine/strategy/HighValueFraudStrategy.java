package com.company.fraud_detection_rule_engine.strategy;



import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.company.fraud_detection_rule_engine.entity.Transaction;

@Component
public class HighValueFraudStrategy implements FraudDetectionStrategy {
	private static final BigDecimal LIMIT = new BigDecimal("100000");

	@Override
	public boolean evaluate(Transaction transaction) {

		return transaction.getAmount().compareTo(LIMIT) > 0;
	}

	@Override
	public String getReasonCode() {

		return "HIGH_VALUE";
	}

}
