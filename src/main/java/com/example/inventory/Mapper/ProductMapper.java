package com.example.inventory.Mapper;
import com.example.inventory.DTOS.ProductRequestDto;
import com.example.inventory.DTOS.ProductResponseDto;
import org.springframework.stereotype.Component;
import com.example.inventory.Entity.Product;

import java.util.ArrayList;
import java.util.List;

@Component
public class ProductMapper {
    //Copying value from RequestDTO to Entity
    public Product mapToProduct(ProductRequestDto productRequestDto){
        Product product= new Product(
                productRequestDto.getP_name(),
                productRequestDto.getStock_quantity(),
                productRequestDto.getPrice()
        );
        return product;
    }
//copying value from entity to DTO
 public ProductResponseDto mapTOEntity(Product product){
        ProductResponseDto productResponseDto= new ProductResponseDto(
                product.getId(),
                product.getP_name(),
                product.getAvailabity(),
                product.getStock_quantity(),
                product.getPrice()
        );
        return productResponseDto;
 }


 public List<ProductResponseDto> mapToGetAll(List<Product> product){
        List<ProductResponseDto> responseDtoList= new ArrayList<>();
        for(Product prd:product){
            ProductResponseDto productResponseDto= new ProductResponseDto(
                    prd.getId(),
                    prd.getP_name(),
                    prd.getAvailabity(),
                    prd.getStock_quantity(),
                    prd.getPrice()

            );

            responseDtoList.add(productResponseDto);

        }
        return  responseDtoList;




 }


}
