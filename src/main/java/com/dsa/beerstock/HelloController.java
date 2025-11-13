package com.dsa.beerstock;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "🍺 BeerStock API está funcionando com sucesso!";
    }
}
