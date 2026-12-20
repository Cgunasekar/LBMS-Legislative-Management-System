package com.lbms.legislative_service.kafka;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
@Component
public class EmployeeEventConsumer {

    @KafkaListener(
        topics = "employee-events",
        groupId = "legislative-group"
    )
    public void consume(String message) {

        System.out.println("Employee Event Received: " + message);

    }
}
