package com.example.inventory.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.inventory.Entity.Product;
public interface ProductRepository extends JpaRepository<Product, Long> {

}
