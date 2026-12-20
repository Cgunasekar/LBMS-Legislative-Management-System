package com.lbms.employee_service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.lbms.employee_service.event.EmployeeEvent;

@Service
public class EmployeeEventProducer {
	private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public EmployeeEventProducer(
            KafkaTemplate<String, String> kafkaTemplate,
            ObjectMapper objectMapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }

    public void sendEmployeeEvent(EmployeeEvent event) {

        try {
            String message = objectMapper.writeValueAsString(event);

            kafkaTemplate.send("employee-events", message);

            System.out.println("Employee event sent to Kafka!");

        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to convert employee event", e);
        }
    }
}
