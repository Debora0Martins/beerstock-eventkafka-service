package com.dsa.beerstock.stock;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StockService {

    private final StockRepository repository;

    public StockService(StockRepository repository) {
        this.repository = repository;
    }

    public List<Stock> getAll() {
        return repository.findAll();
    }

    public Stock save(Stock stock) {
        return repository.save(stock);
    }
}
