package com.example.inventory.DTOS;

import org.springframework.beans.factory.annotation.Value;

public class StockUpdateDto {

    private int stock_quantity;
    private int price;

    public StockUpdateDto(){};

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getStock_quantity() {
        return stock_quantity;
    }

    public void setStock_quantity(int stock_quantity) {
        this.stock_quantity = stock_quantity;
    }
}
