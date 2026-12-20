package com.lbms.department_service.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class EmployeeEventConsumer {

    @KafkaListener(
        topics = "employee-events",
        groupId = "department-group"
    )
    public void consumeEmployeeEvent(String message) {

        System.out.println("Employee Event Received from Kafka:");
        System.out.println(message);
    }
}
