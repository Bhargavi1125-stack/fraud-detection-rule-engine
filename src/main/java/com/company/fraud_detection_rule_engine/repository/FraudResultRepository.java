package com.company.fraud_detection_rule_engine.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.company.fraud_detection_rule_engine.entity.FraudResult;
@Repository
public interface FraudResultRepository  extends JpaRepository<FraudResult, Long> {


    Optional<FraudResult> findByTransactionId(Long transactionId);


}
