package com.shopflow.order.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEntityEventConsumer {

    @KafkaListener(
        topics = "payment-success",
        groupId = "order-service-group"
    )
    public void consume(String message) {
        System.out.println("[Kafka] order-service received: " + message);
    }
}
