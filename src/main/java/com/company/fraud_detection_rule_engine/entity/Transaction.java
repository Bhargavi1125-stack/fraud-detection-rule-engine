package com.company.fraud_detection_rule_engine.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.company.fraud_detection_rule_engine.enums.TransactionStatus;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
@Entity
@Table(
    name = "transactions",
    indexes = {
        @Index(name = "idx_transaction_id", columnList = "transaction_id"),
        @Index(name = "idx_customer_id", columnList = "customer_id"),
        @Index(name = "idx_timestamp", columnList = "timestamp")
    }
)
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @NotBlank
    @Column(name = "transaction_id", nullable = false, unique = true,updatable = false)
    private String transactionId;


    @NotNull
    @Column(name = "customer_id", nullable = false)
    private Long customerId;


    @NotNull
    @Column(name = "merchant_id", nullable = false)
    private Long merchantId;


    @Positive
    @Column(nullable = false)
    private BigDecimal amount;


    @Column(nullable = false)
    private String currency;


    @Column(nullable = false)
    private String country;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionStatus status;


    @Column(nullable = false)
    private LocalDateTime timestamp;


    public Transaction() {
    }


    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }


    public String getTransactionId() {
        return transactionId;
    }


    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }


    public Long getCustomerId() {
        return customerId;
    }


    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }


    public Long getMerchantId() {
        return merchantId;
    }


    public void setMerchantId(Long merchantId) {
        this.merchantId = merchantId;
    }


    public BigDecimal getAmount() {
        return amount;
    }


    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }


    public String getCurrency() {
        return currency;
    }


    public void setCurrency(String currency) {
        this.currency = currency;
    }


    public String getCountry() {
        return country;
    }


    public void setCountry(String country) {
        this.country = country;
    }


    public TransactionStatus getStatus() {
        return status;
    }


    public void setStatus(TransactionStatus status) {
        this.status = status;
    }


    public LocalDateTime getTimestamp() {
        return timestamp;
    }


    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}