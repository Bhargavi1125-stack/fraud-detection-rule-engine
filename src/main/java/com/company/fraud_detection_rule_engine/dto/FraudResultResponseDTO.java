package com.company.fraud_detection_rule_engine.dto;

import com.company.fraud_detection_rule_engine.enums.FraudStatus;

public class FraudResultResponseDTO {


    private String transactionId;

    private FraudStatus fraudStatus;

    private String reasonCode;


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


    public String getReasonCode() {
        return reasonCode;
    }


    public void setReasonCode(String reasonCode) {
        this.reasonCode = reasonCode;
    }
}