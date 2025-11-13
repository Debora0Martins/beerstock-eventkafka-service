package com.dsa.beerstock;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@EnableKafka
@SpringBootApplication(scanBasePackages = "com.dsa.beerstock")
public class BeerStockApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(BeerStockApiApplication.class, args);
        System.out.println("BeerStock API is running...");
    }
}
