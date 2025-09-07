package com.example.demo_jenkens;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import jakarta.annotation.PostConstruct;

@SpringBootApplication
public class DemoJenkensApplication {
	
	public static Logger logger = LoggerFactory.getLogger(DemoJenkensApplication.class);
	
	@PostConstruct
	public void init() {
		logger.info("Applicaiton is started");
	}

	public static void main(String[] args) {
		
		logger.info("Applicaiton is executed");
		SpringApplication.run(DemoJenkensApplication.class, args);
	}

}
