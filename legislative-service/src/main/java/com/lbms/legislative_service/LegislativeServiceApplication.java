package com.lbms.legislative_service;

import org.springframework.boot.SpringApplication;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;
@SpringBootApplication
@EnableKafka
public class LegislativeServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(LegislativeServiceApplication.class, args);
	}

}
