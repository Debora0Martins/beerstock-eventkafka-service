package com.dsa.beerstock.stock;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
public class Stock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonProperty("productName")
    private String productName;

    @JsonProperty("quantity")
    private Integer quantity;

    @JsonProperty("location")
    private String location;

    // 🔔 Novos campos para limites mínimos de alerta
    @JsonProperty("minThresholdLoja")
    private Integer minThresholdLoja;

    @JsonProperty("minThresholdDeposito")
    private Integer minThresholdDeposito;

    public Stock() {}

    public Stock(String productName, Integer quantity, String location) {
        this.productName = productName;
        this.quantity = quantity;
        this.location = location;
    }

    public Long getId() {
        return id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Integer getMinThresholdLoja() {
        return minThresholdLoja;
    }

    public void setMinThresholdLoja(Integer minThresholdLoja) {
        this.minThresholdLoja = minThresholdLoja;
    }

    public Integer getMinThresholdDeposito() {
        return minThresholdDeposito;
    }

    public void setMinThresholdDeposito(Integer minThresholdDeposito) {
        this.minThresholdDeposito = minThresholdDeposito;
    }
}


