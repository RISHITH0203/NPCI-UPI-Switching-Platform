package com.example.npci_switch_service.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.npci_switch_service.dto.PaymentRequest;
import com.example.npci_switch_service.service.NPCIService;

@RestController
@RequestMapping("api/npci")
public class NPCIController {
	@Autowired
	private NPCIService nPCIService;
	@PostMapping("/pay")
	public ResponseEntity<Map<String, Object>> payNow(
	        @RequestBody PaymentRequest request) {
	    return ResponseEntity.ok(nPCIService.payNow(request));
	}
}
