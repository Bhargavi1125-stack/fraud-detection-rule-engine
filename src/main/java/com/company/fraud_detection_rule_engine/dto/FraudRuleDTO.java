package com.company.fraud_detection_rule_engine.dto;

import java.math.BigDecimal;

import com.company.fraud_detection_rule_engine.enums.RuleType;

public class FraudRuleDTO {


    private RuleType ruleType;

    private BigDecimal threshold;

    private Boolean enabled;

    private String description;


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