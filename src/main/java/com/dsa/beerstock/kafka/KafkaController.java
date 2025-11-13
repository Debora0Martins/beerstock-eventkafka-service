package com.dsa.beerstock.kafka;

import com.dsa.beerstock.kafka.StockProducer;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

@RestController
@RequestMapping("/api/kafka")
public class KafkaController {

    private final StockProducer producer;
    private final List<Map<String, String>> mensagens = new CopyOnWriteArrayList<>();

    public KafkaController(StockProducer producer) {
        this.producer = producer;
    }

    // ENVIAR MENSAGEM
    @PostMapping("/send")
    public String sendMessage(@RequestParam String msg) {
        producer.sendMessage(msg);
        return "Mensagem enviada: " + msg;
    }

    // LISTAR MENSAGENS RECEBIDAS
    @GetMapping("/messages")
    public List<Map<String, String>> getMessages() {
        return mensagens;
    }

    // LIMPAR
    @DeleteMapping("/messages")
    public String clearMessages() {
        mensagens.clear();
        return "Mensagens limpas.";
    }
}
