package com.company.fraud_detection_rule_engine.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.company.fraud_detection_rule_engine.entity.FraudRule;
import com.company.fraud_detection_rule_engine.enums.RuleType;

@Repository
public interface FraudRuleRepository extends JpaRepository<FraudRule, Long> {


    List<FraudRule> findByEnabledTrue();


    List<FraudRule> findByRuleType(RuleType ruleType);
 

}
