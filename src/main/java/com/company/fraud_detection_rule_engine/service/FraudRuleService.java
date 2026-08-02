package com.company.fraud_detection_rule_engine.service;

import java.util.List;

import com.company.fraud_detection_rule_engine.dto.FraudRuleDTO;

public interface FraudRuleService {
	 FraudRuleDTO createRule(FraudRuleDTO fraudRuleDTO);

	    List<FraudRuleDTO> getAllRules();

	    FraudRuleDTO updateRule(Long id, FraudRuleDTO fraudRuleDTO);

	    void deleteRule(Long id);

}
