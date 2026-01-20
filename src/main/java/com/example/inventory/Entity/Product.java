package com.example.inventory.Entity;


import com.example.inventory.Enums.Availabity;
import jakarta.persistence.*;

@Table(name="Product_Table")
@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
private String p_name;
    @Column(nullable = false)
    private int stock_quantity;
@Enumerated(EnumType.STRING)
    private Availabity availabity;
@Column(nullable = false)
    private int price;
public Product(){};
    public Product(String p_name, int stock_quantity,  int price) {
        this.p_name = p_name;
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

    public void setP_name(String p_name) {
        this.p_name = p_name;
    }

    public void setStock_quantity(int stock_quantity) {
        this.stock_quantity = stock_quantity;
    }

    public void setAvailabity(Availabity availabity) {
        this.availabity = availabity;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}
