package com.example.upi_app_service.service;

import java.util.HashMap;
import java.util.Map;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.upi_app_service.dto.PSPRequest;

@Service
public class PSPService {
	
	@Autowired
    private RestTemplate restTemplate;

	public Map<String, Object> pay(PSPRequest request) {
		String URL = "http://NPCI-SWITCH-SERVICE/api/npci/pay";
		Map<String, Object> url =
                restTemplate.postForObject(URL, request, Map.class);
		
		
		Map<String, Object> response = new HashMap<>();
        response.put("status", url.get("status"));
        response.put("amount", request.getAmount());
        response.put("bankRef", url.get("bankRef"));
        response.put("processedBy", url.get("processedBy"));

        return response;
		
	}
	

}
