package controller;

import dao.ProductDao;
import dao.ProductDaoImpl;
import dto.ProductCreateDto;
import dto.ProductResponseDto;

import java.util.List;

public class ProductController {

    private final ProductDao productDao;

    public ProductController(){

        productDao = new ProductDaoImpl();
    }

    public List<ProductResponseDto> getProducts(){

        return productDao.getAllProducts();
    }

    public ProductResponseDto createProduct(ProductCreateDto product){
        return productDao.createProduct(product);
    }

}
