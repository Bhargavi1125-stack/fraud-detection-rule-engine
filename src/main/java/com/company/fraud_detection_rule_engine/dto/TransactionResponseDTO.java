package com.company.fraud_detection_rule_engine.dto;

import com.company.fraud_detection_rule_engine.enums.FraudStatus;
import com.company.fraud_detection_rule_engine.enums.TransactionStatus;

public class TransactionResponseDTO {


    private String transactionId;

    private TransactionStatus status;

    private String message;
    private FraudStatus fraudStatus;


    public String getTransactionId() {
        return transactionId;
    }


    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }


    public FraudStatus getFraudStatus() {
		return fraudStatus;
	}


	public void setFraudStatus(FraudStatus fraudStatus) {
		this.fraudStatus = fraudStatus;
	}


	public TransactionStatus getStatus() {
        return status;
    }


    public void setStatus(TransactionStatus status) {
        this.status = status;
    }


    public String getMessage() {
        return message;
    }


    public void setMessage(String message) {
        this.message = message;
    }
}