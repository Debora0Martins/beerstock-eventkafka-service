package com.dsa.beerstock.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class StockConsumer {

    @KafkaListener(topics = "beer-stock-alerts", groupId = "beer-stock-group")
    public void listenAlerts(String message) {
        System.out.println("📩 [KAFKA] Alerta recebido: " + message);
    }
}
