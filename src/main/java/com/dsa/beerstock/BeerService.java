package com.dsa.beerstock;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;

@Service
public class BeerService {

    @Autowired
    private BeerRepository beerRepository;

    public List<Beer> findAll() {
        return beerRepository.findAll();
    }

    public Optional<Beer> findById(Long id) {
        return beerRepository.findById(id);
    }

    public Beer save(Beer beer) {
        return beerRepository.save(beer);
    }

    public void delete(Long id) {
        beerRepository.deleteById(id);
    }
}
