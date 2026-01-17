package com.example.upi_app_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class UpiAppServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(UpiAppServiceApplication.class, args);
	}

}
