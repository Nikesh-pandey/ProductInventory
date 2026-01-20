package com.example.inventory.DTOS;

import com.example.inventory.Enums.Availabity;

public class ProductResponseDto {

    private Long id;
    private String p_name;
    private int stock_quantity;
    private Availabity availabity;
    private int price;

    public ProductResponseDto(){};

    public ProductResponseDto(Long id, String p_name, Availabity availabity, int stock_quantity, int price) {
        this.id = id;
        this.p_name = p_name;
        this.availabity = availabity;
        this.stock_quantity = stock_quantity;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public String getP_name() {
        return p_name;
    }

    public int getStock_quantity() {
        return stock_quantity;
    }

    public Availabity getAvailabity() {
        return availabity;
    }

    public int getPrice() {
        return price;
    }
}
