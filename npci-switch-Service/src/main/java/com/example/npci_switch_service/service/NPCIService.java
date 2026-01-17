package com.example.npci_switch_service.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.npci_switch_service.dto.PaymentRequest;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;

@Service
public class NPCIService {

    @Autowired
    private RestTemplate restTemplate;

    @CircuitBreaker(name = "bankService", fallbackMethod = "payFallback")
    @Retry(name = "bankService")
    public Map<String, Object> payNow(PaymentRequest request) {

        
        String userURL = "http://USER-PROFILE-SERVICE/api/user/" + request.getUserId();
        Map<String, Object> user =
                restTemplate.getForObject(userURL, Map.class);

        
        String bankUrl = "http://BANK-SERVICE/api/bank/debit";

        Map<String, Object> bankRequest = new HashMap<>();
        bankRequest.put("userId", request.getUserId());
        bankRequest.put("amount", request.getAmount());

        ResponseEntity<Map> bankResponse =
                restTemplate.postForEntity(bankUrl, bankRequest, Map.class);

        Map<String, Object> bank = bankResponse.getBody();

        
        Map<String, Object> response = new HashMap<>();
        response.put("status", bank.get("status"));
        response.put("amount", request.getAmount());
        response.put("bankRef", bank.get("bankRef"));
        response.put("processedBy", bank.get("instance"));

        return response;
    }

    
    public Map<String, Object> payFallback(
            PaymentRequest request, Throwable ex) {

        Map<String, Object> response = new HashMap<>();
        response.put("status", "PENDING");
        response.put("message", "Bank is temporarily unavailable. We will retry shortly.");
        response.put("fallback", true);
       



        return response;
    }
}
