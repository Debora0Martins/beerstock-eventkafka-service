package com.dsa.beerstock.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class StockProducer {

    private static final String TOPIC = "beer-stock-alerts";

    private final KafkaTemplate<String, String> kafkaTemplate;

    public StockProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(String message) {
        System.out.println("📡 Enviando alerta Kafka: " + message);
        kafkaTemplate.send(TOPIC, message);
    }
}
