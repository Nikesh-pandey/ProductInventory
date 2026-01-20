package com.example.inventory.DTOS;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class ProductRequestDto {
    @NotBlank(message = "Product name is required")
    private String p_name;
    @Min(value = 0, message = "Stock cannot be negative")
    private int stock_quantity;
    @Min(value = 0, message = "Price cannot be negative")
    private int price;
public ProductRequestDto(){};



    public String getP_name() {
        return p_name;
    }

    public int getStock_quantity() {
        return stock_quantity;
    }

    public int getPrice() {
        return price;
    }

    public void setP_name(String p_name) {
        this.p_name = p_name;
    }

    public void setStock_quantity(int stock_quantity) {
        this.stock_quantity = stock_quantity;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}
