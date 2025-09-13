package com.insta.auth_service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@Slf4j
public class AuthServiceApplication {

	public static void main(String[] args) {
		log.info("Starting Auth Service Application...");
		SpringApplication.run(AuthServiceApplication.class, args);
		log.info("Auth Service Application started successfully");
	}

}
