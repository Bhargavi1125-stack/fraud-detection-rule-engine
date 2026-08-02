package com.company.fraud_detection_rule_engine.entity;

import java.math.BigDecimal;

import com.company.fraud_detection_rule_engine.enums.RuleType;

import jakarta.persistence.*;

@Entity
@Table(
    name = "fraud_rules",
    indexes = {
        @Index(name = "idx_rule_type", columnList = "rule_type")
    }
)
public class FraudRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RuleType ruleType;


    @Column(nullable = false)
    private BigDecimal threshold;


    @Column(nullable = false)
    private Boolean enabled;


    private String description;


    public FraudRule() {
    }


    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }


    public RuleType getRuleType() {
        return ruleType;
    }


    public void setRuleType(RuleType ruleType) {
        this.ruleType = ruleType;
    }


    public BigDecimal getThreshold() {
        return threshold;
    }


    public void setThreshold(BigDecimal threshold) {
        this.threshold = threshold;
    }


    public Boolean getEnabled() {
        return enabled;
    }


    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }


    public String getDescription() {
        return description;
    }


    public void setDescription(String description) {
        this.description = description;
    }
}