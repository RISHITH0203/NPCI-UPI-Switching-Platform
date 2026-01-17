package com.example.upi_app_service.controller;

import com.example.upi_app_service.dto.PSPRequest;
import com.example.upi_app_service.service.PSPService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/app/pay")
public class UpiAppController {
   @Autowired
   private PSPService service;

    @PostMapping
    public ResponseEntity<?> npciPay(@RequestBody PSPRequest requestBody) {
        return ResponseEntity.ok(service.pay(requestBody));

    }
}
