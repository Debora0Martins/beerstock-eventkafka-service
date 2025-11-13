package com.dsa.beerstock.stock;

import java.util.Optional;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockRepository extends JpaRepository<Stock, Long> {

    // Busca pelo nome do produto (parcial, sem diferenciar maiúsculas/minúsculas)
    List<Stock> findByProductNameContainingIgnoreCase(String name);

    // Busca pelo nome e pela localização (ex: loja, depósito)
    List<Stock> findByProductNameContainingIgnoreCaseAndLocation(String name, String location);

    // --- 🔔 Novos métodos para alertas automáticos ---
    // Buscar todos os itens de um local específico (loja ou depósito)
    List<Stock> findByLocationIgnoreCase(String location);

    // Buscar itens de um local com quantidade menor ou igual ao limite definido
    List<Stock> findByLocationAndQuantityLessThanEqual(String location, Integer quantity);

    Optional<Stock> findByProductNameAndLocation(String productName, String location);
}


