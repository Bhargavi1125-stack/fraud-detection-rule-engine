package com.company.fraud_detection_rule_engine.entity;

import java.time.LocalDateTime;

import com.company.fraud_detection_rule_engine.enums.FraudStatus;

import jakarta.persistence.*;

@Entity
@Table(
    name = "fraud_results",
    indexes = {
        @Index(name = "idx_transaction", columnList = "transaction_id")
    }
)
public class FraudResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @OneToOne
    @JoinColumn(name = "transaction_id", nullable = false)
    private Transaction transaction;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FraudStatus fraudStatus;


    @Column(nullable = false)
    private String reasonCode;


    @Column(nullable = false)
    private LocalDateTime processedAt;


    public FraudResult() {
    }


    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }


    public Transaction getTransaction() {
        return transaction;
    }


    public void setTransaction(Transaction transaction) {
        this.transaction = transaction;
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


    public LocalDateTime getProcessedAt() {
        return processedAt;
    }


    public void setProcessedAt(LocalDateTime processedAt) {
        this.processedAt = processedAt;
    }
}