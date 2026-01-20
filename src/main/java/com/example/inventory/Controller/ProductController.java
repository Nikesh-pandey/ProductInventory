package com.example.inventory.Controller;

import com.example.inventory.DTOS.StockUpdateDto;
import com.example.inventory.Service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.inventory.DTOS.ProductResponseDto;
import com.example.inventory.DTOS.ProductRequestDto;

import java.util.List;

@RestController
@RequestMapping("/")
public class ProductController {
    private final ProductService productService;
    public ProductController(ProductService productService)
    {
        this.productService=productService;
    };
    @PostMapping("add")
    public ResponseEntity<ProductResponseDto> addProduct(@RequestBody ProductRequestDto productRequestDto){
        return new ResponseEntity<>(productService.AddProductDetails(productRequestDto), HttpStatus.CREATED);
    }

    @GetMapping("get/{id}")
    public ResponseEntity<ProductResponseDto> getDataById(@PathVariable Long id){
        return new ResponseEntity<>(productService.getProductById(id), HttpStatus.FOUND);
    }

    @GetMapping("getAll")
    public ResponseEntity<List<ProductResponseDto>> getAll(){
        return new ResponseEntity<>(productService.getAllItems(), HttpStatus.FOUND);
    }

    @PutMapping("update/{id}")
    public ResponseEntity<ProductResponseDto> updateData(@RequestBody  ProductRequestDto productRequestDto,  @PathVariable Long id){
        return  new ResponseEntity<>(productService.updateProduct(productRequestDto,id), HttpStatus.ACCEPTED);
    }
@DeleteMapping("delete/{id}")
    public String deleteData(@PathVariable Long id){
        return productService.deleteItem(id);
}

@PutMapping("updateStock/{id}")
    public ResponseEntity<ProductResponseDto> updateStock(@RequestBody StockUpdateDto stockUpdateDto, @PathVariable Long id){
        return  new ResponseEntity<>(productService.updateQuantity(stockUpdateDto, id), HttpStatus.CREATED);
}

}
