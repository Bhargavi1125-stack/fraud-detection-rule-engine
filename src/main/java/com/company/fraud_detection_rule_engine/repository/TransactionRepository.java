package com.company.fraud_detection_rule_engine.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.company.fraud_detection_rule_engine.entity.Transaction;
import com.company.fraud_detection_rule_engine.enums.TransactionStatus;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

	Optional<Transaction> findByTransactionId(String transactionId);

	List<Transaction> findByCustomerIdAndTimestampAfter(Long customerId, LocalDateTime timestamp);

	Optional<Transaction> findTopByCustomerIdOrderByTimestampDesc(Long customerId);
	List<Transaction> findByCustomerIdAndStatusAndTimestampAfter(
	        Long customerId,
	        TransactionStatus status,
	        LocalDateTime timestamp);

}
