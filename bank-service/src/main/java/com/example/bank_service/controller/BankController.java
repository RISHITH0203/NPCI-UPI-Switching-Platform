package com.example.bank_service.controller;





import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ch.qos.logback.classic.Logger;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
@RestController
@RequestMapping("api/bank")
public class BankController {

    private static final Logger log =
            (Logger) LoggerFactory.getLogger(BankController.class);
    private final Random random = new Random();
    @Value("${app.name}")
    String instance ;

    @PostMapping("/debit")
    public Map<String, String> debit() throws InterruptedException {
    	int choice = random.nextInt(100); // 0,1

        log.info("Debit request received. Choice={}", choice);
        Map<String,String> debit = new HashMap<>();
        
        

            if(choice<50) {
                log.info("Debit SUCCESS");
                debit.put("status", "SUCCESS");
                debit.put("bankRef","ICICI98349832");
                debit.put("instance", instance);
                return debit;
            }

            else if (choice<80) {
                log.error("Debit FAILED - throwing exception");
                Thread.sleep(3000);
                debit.put("status", "DELAYED-SUCCESS");
                debit.put("bankRef","ICICI98349832");
                debit.put("instance", instance);
                return debit;
                
            }
            else {
            	log.error("Debit FAILED - throwing exception");
            	debit.put("status", "FAILED");
                debit.put("reason", "Bank service failure");
                debit.put("instance", instance);
                return debit;
            }
                
    

    }
}
