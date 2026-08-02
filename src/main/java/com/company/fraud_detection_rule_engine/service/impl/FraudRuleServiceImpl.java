package com.company.fraud_detection_rule_engine.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.company.fraud_detection_rule_engine.dto.FraudRuleDTO;
import com.company.fraud_detection_rule_engine.entity.FraudRule;
import com.company.fraud_detection_rule_engine.exception.ResourceNotFoundException;
import com.company.fraud_detection_rule_engine.repository.FraudRuleRepository;
import com.company.fraud_detection_rule_engine.service.FraudRuleService;
@Service
public class FraudRuleServiceImpl implements FraudRuleService {
	private final FraudRuleRepository fraudRuleRepository;
	public FraudRuleServiceImpl(FraudRuleRepository fraudRuleRepository) {
	    this.fraudRuleRepository = fraudRuleRepository;
	}
	  @Override
	    public FraudRuleDTO createRule(FraudRuleDTO fraudRuleDTO) {
		  FraudRule rule = new FraudRule();

		    rule.setRuleType(fraudRuleDTO.getRuleType());
		    rule.setThreshold(fraudRuleDTO.getThreshold());
		    rule.setEnabled(fraudRuleDTO.getEnabled());
		    rule.setDescription(fraudRuleDTO.getDescription());

		    FraudRule savedRule = fraudRuleRepository.save(rule);

		    FraudRuleDTO response = new FraudRuleDTO();

		    response.setRuleType(savedRule.getRuleType());
		    response.setThreshold(savedRule.getThreshold());
		    response.setEnabled(savedRule.getEnabled());
		    response.setDescription(savedRule.getDescription());

		    return response;
	    }

	  @Override
	  public List<FraudRuleDTO> getAllRules() {

	      List<FraudRule> rules = fraudRuleRepository.findAll();

	      List<FraudRuleDTO> response = new ArrayList<>();

	      for (FraudRule rule : rules) {

	          FraudRuleDTO dto = new FraudRuleDTO();

	          dto.setRuleType(rule.getRuleType());
	          dto.setThreshold(rule.getThreshold());
	          dto.setEnabled(rule.getEnabled());
	          dto.setDescription(rule.getDescription());

	          response.add(dto);
	      }

	      return response;
	  }

	    @Override
	    public FraudRuleDTO updateRule(Long id, FraudRuleDTO fraudRuleDTO) {
	    	 FraudRule rule = fraudRuleRepository.findById(id)
	    	            .orElseThrow(() ->
	    	                    new ResourceNotFoundException("Fraud Rule not found"));

	    	    rule.setRuleType(fraudRuleDTO.getRuleType());
	    	    rule.setThreshold(fraudRuleDTO.getThreshold());
	    	    rule.setEnabled(fraudRuleDTO.getEnabled());
	    	    rule.setDescription(fraudRuleDTO.getDescription());

	    	    FraudRule updatedRule = fraudRuleRepository.save(rule);

	    	    FraudRuleDTO response = new FraudRuleDTO();

	    	    response.setRuleType(updatedRule.getRuleType());
	    	    response.setThreshold(updatedRule.getThreshold());
	    	    response.setEnabled(updatedRule.getEnabled());
	    	    response.setDescription(updatedRule.getDescription());

	    	    return response;
	    }

	    @Override
	    public void deleteRule(Long id) {
	    	   FraudRule rule = fraudRuleRepository.findById(id)
	    	            .orElseThrow(() ->
	    	                    new ResourceNotFoundException("Fraud Rule not found"));

	    	    fraudRuleRepository.delete(rule);

	    }

}
