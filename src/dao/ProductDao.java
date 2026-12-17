package dao;

import dto.ProductCreateDto;
import dto.ProductResponseDto;

import java.util.List;

public interface ProductDao {

    List<ProductResponseDto> getAllProducts();

    ProductResponseDto createProduct(ProductCreateDto product);


}
