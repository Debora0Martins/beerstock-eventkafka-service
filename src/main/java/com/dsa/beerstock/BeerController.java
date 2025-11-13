package com.dsa.beerstock;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/beers")
public class BeerController {

    @Autowired
    private BeerService beerService;

    @GetMapping
    public List<Beer> getAllBeers() {
        return beerService.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Beer> getBeerById(@PathVariable Long id) {
        return beerService.findById(id);
    }

    @PostMapping
    public Beer addBeer(@RequestBody Beer beer) {
        return beerService.save(beer);
    }

    @DeleteMapping("/{id}")
    public void deleteBeer(@PathVariable Long id) {
        beerService.delete(id);
    }
}
