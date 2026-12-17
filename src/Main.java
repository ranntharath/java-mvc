import controller.ProductController;
import dto.ProductCreateDto;
import dto.ProductResponseDto;

import java.util.List;
import java.util.Scanner;

public class Main {

    static void main(String[] args) {
        ProductController productController = new ProductController();

        ProductCreateDto productCreateDto = new ProductCreateDto("samsung",10000,100,1 );

        ProductResponseDto product = productController.createProduct(productCreateDto);
        System.out.println("id : "+product.id());
        System.out.println("name : "+product.name());
        System.out.println("price : "+product.price());
        System.out.println("stock :"+product.stock());

        List<ProductResponseDto> products = productController.getProducts();

        products.forEach(System.out::println);


    }
}