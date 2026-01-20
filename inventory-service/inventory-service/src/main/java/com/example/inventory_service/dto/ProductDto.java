package com.example.inventory_service.dto;

import lombok.Data;


public class ProductDto {

    private String title;
    private Double price;
    private Integer Stock;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getStock() {
        return Stock;
    }

    public void setStock(Integer stock) {
        Stock = stock;
    }

    @Override
    public String toString() {
        return "ProductDto{" +
                "title='" + title + '\'' +
                ", price=" + price +
                ", Stock=" + Stock +
                '}';
    }
}
