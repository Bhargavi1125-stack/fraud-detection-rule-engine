package com.company.fraud_detection_rule_engine.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.company.fraud_detection_rule_engine.dto.FraudRuleDTO;
import com.company.fraud_detection_rule_engine.service.FraudRuleService;

@RestController
@RequestMapping("/api/rules")
public class FraudRuleController {

	private final FraudRuleService fraudRuleService;

	public FraudRuleController(FraudRuleService fraudRuleService) {
		this.fraudRuleService = fraudRuleService;
	}

	@PostMapping
	public ResponseEntity<FraudRuleDTO> createRule(@RequestBody FraudRuleDTO dto) {

		return ResponseEntity.ok(fraudRuleService.createRule(dto));
	}

	@GetMapping
	public ResponseEntity<List<FraudRuleDTO>> getAllRules() {

		return ResponseEntity.ok(fraudRuleService.getAllRules());
	}

	@PutMapping("/{id}")
	public ResponseEntity<FraudRuleDTO> updateRule(@PathVariable Long id, @RequestBody FraudRuleDTO dto) {

		return ResponseEntity.ok(fraudRuleService.updateRule(id, dto));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteRule(@PathVariable Long id) {

		fraudRuleService.deleteRule(id);

		return ResponseEntity.noContent().build();
	}
}