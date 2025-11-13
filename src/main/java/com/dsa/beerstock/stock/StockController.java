package com.dsa.beerstock.stock;

import com.dsa.beerstock.kafka.StockProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

@RestController
@RequestMapping("/api/stock")
public class StockController {

    @Autowired
    private StockRepository stockRepository;

    @Autowired
    private StockProducer stockProducer;

    // ============================================================
    // CRIAR OU ATUALIZAR ESTOQUE
    // ============================================================
    @PostMapping
    public ResponseEntity<Stock> createOrUpdateStock(@RequestBody Stock stock) {

        Optional<Stock> existing = stockRepository.findByProductNameAndLocation(
                stock.getProductName(), stock.getLocation()
        );

        Stock saved;

        if (existing.isPresent()) {
            Stock current = existing.get();
            current.setQuantity(current.getQuantity() + stock.getQuantity());
            saved = stockRepository.save(current);
        } else {
            saved = stockRepository.save(stock);
        }

        // ============================================================
        // ALERTAS AUTOMÁTICOS (agora usando sendMessage)
        // ============================================================
        if (saved.getLocation().equalsIgnoreCase("loja") && saved.getQuantity() < 50) {
            String alerta = "Estoque baixo na loja: " + saved.getProductName() +
                    " (" + saved.getQuantity() + " unidades)";
            System.out.println(alerta);
            stockProducer.sendMessage(alerta);
        }

        if (saved.getLocation().equalsIgnoreCase("depósito") && saved.getQuantity() < 200) {
            String alerta = "Depósito com pouco estoque: " + saved.getProductName() +
                    " (" + saved.getQuantity() + " unidades)";
            System.out.println(alerta);
            stockProducer.sendMessage(alerta);
        }

        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // ============================================================
    // BUSCAR POR NOME E LOCALIZAÇÃO
    // ============================================================
    @GetMapping("/search")
    public List<Stock> searchStock(
            @RequestParam String q,
            @RequestParam(required = false) String location) {

        if (location == null || location.isBlank()) {
            return stockRepository.findByProductNameContainingIgnoreCase(q);
        } else {
            return stockRepository.findByProductNameContainingIgnoreCaseAndLocation(q, location);
        }
    }

    // ============================================================
    // DELETAR POR ID
    // ============================================================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStock(@PathVariable Long id) {
        if (stockRepository.existsById(id)) {
            stockRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // ============================================================
    // LISTAR TODOS OS ESTOQUES
    // ============================================================
    @GetMapping
    public List<Stock> listAll() {
        return stockRepository.findAll();
    }

    // ============================================================
    // LISTA DE ALERTAS (thresholds)
    // ============================================================
    @GetMapping("/alerts")
    public List<Stock> getAlerts() {
        int defaultDeposito = 200;
        int defaultLoja = 20;

        List<Stock> deposito = stockRepository.findByLocationIgnoreCase("deposito").stream()
                .filter(s -> {
                    int limite = s.getMinThresholdDeposito() != null
                            ? s.getMinThresholdDeposito()
                            : defaultDeposito;
                    return s.getQuantity() <= limite;
                })
                .toList();

        List<Stock> loja = stockRepository.findByLocationIgnoreCase("loja").stream()
                .filter(s -> {
                    int limite = s.getMinThresholdLoja() != null
                            ? s.getMinThresholdLoja()
                            : defaultLoja;
                    return s.getQuantity() <= limite;
                })
                .toList();

        return Stream.concat(deposito.stream(), loja.stream()).toList();
    }

    // ============================================================
    // ATUALIZAR THRESHOLD
    // ============================================================
    @PatchMapping("/{id}/thresholds")
    public ResponseEntity<Stock> updateThresholds(@PathVariable Long id,
                                                  @RequestBody ThresholdUpdate request) {
        return stockRepository.findById(id)
                .map(s -> {
                    if (request.loja() != null) s.setMinThresholdLoja(request.loja());
                    if (request.deposito() != null) s.setMinThresholdDeposito(request.deposito());
                    Stock updated = stockRepository.save(s);
                    return new ResponseEntity<>(updated, HttpStatus.OK);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    public record ThresholdUpdate(Integer loja, Integer deposito) {}
}
