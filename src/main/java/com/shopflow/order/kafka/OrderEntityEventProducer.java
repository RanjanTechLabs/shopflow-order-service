package com.shopflow.order.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class OrderEntityEventProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public OrderEntityEventProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendEvent(String message) {
        kafkaTemplate.send("order-created", message);
    }
}
