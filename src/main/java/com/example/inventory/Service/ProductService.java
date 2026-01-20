package com.example.inventory.Service;
import com.example.inventory.Entity.Product;
import com.example.inventory.Enums.Availabity;
import com.example.inventory.Repository.ProductRepository;
import org.springframework.stereotype.Service;
import com.example.inventory.Mapper.ProductMapper;
import com.example.inventory.DTOS.ProductRequestDto;
import com.example.inventory.DTOS.ProductResponseDto;
import org.springframework.stereotype.Service;
import com.example.inventory.DTOS.StockUpdateDto;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    public ProductService(ProductMapper productMapper, ProductRepository productRepository){
        this.productMapper=productMapper;
        this.productRepository=productRepository;
    }

    public ProductResponseDto AddProductDetails(ProductRequestDto productRequestDto){
        Product product=productMapper.mapToProduct(productRequestDto);
        if(product.getStock_quantity()>0){
            product.setAvailabity(Availabity.AVAILABLE);
        }else {
            product.setAvailabity(Availabity.OUT_OF_STOCK);
        }
        Product Save= productRepository.save(product);
        return productMapper.mapTOEntity(Save);
    }

    public ProductResponseDto getProductById(Long id){
   Product product =productRepository.findById(id).orElseThrow(()->new RuntimeException("Error occured here "));
   return productMapper.mapTOEntity(product);
    }

    public List<ProductResponseDto> getAllItems(){
        List<Product> product=productRepository.findAll();
        return productMapper.mapToGetAll(product);

    }
public ProductResponseDto updateProduct(ProductRequestDto productRequestDto, long id){
        Product product= productRepository.findById(id).orElseThrow(()-> new RuntimeException("error occured"));
    product.setP_name(productRequestDto.getP_name());
  product.setStock_quantity(productRequestDto.getStock_quantity());
  product.setPrice(productRequestDto.getPrice());
  productRepository.save(product);
  return productMapper.mapTOEntity(product);
}

public String deleteItem(long id){
        Product product= productRepository.findById(id).orElseThrow(()->new RuntimeException("Didnot find this id"));
        productRepository.delete(product);
    return "Product with id " + id + " deleted successfully";
    }

    public ProductResponseDto updateQuantity(StockUpdateDto stockUpdateDto ,Long id){
        Product product=productRepository.findById(id).orElseThrow(()->new RuntimeException("Id id not find"));
product.setStock_quantity(stockUpdateDto.getStock_quantity());
product.setPrice(stockUpdateDto.getPrice());
productRepository.save(product);
return productMapper.mapTOEntity(product);
    }


}
