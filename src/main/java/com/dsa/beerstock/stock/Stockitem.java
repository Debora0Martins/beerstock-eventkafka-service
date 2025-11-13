package com.dsa.beerstock;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Stockitem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String productName;
    private int quantity;
    private String location; // loja ou deposito
}