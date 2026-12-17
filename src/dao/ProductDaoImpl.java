package dao;

import dto.ProductCreateDto;
import dto.ProductResponseDto;
import model.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDaoImpl implements ProductDao {
    private final String url = "jdbc:postgresql://localhost:5432/test_db";
    private final String user = "postgres";
    private final String password = "qwer";

    @Override
    public List<ProductResponseDto> getAllProducts() {

        try {
            Connection conn = DriverManager.getConnection(url, user,password);
            String sql = "SELECT * FROM products";

            PreparedStatement statement = conn.prepareStatement(sql);

            ResultSet resultSet = statement.executeQuery();

            List<Product> products = new ArrayList<>();

            while (resultSet.next()){
                Product product = new Product(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getInt("stock"),
                        resultSet.getDouble("price"),
                        resultSet.getInt("category_id")
                );
                products.add(product);
            }
            // Product -> ProductResponseDto

            List<ProductResponseDto> response =  products.stream()
                    .map(pro -> new ProductResponseDto(
                            pro.getId(),
                            pro.getName(),
                            pro.getStock(),
                            pro.getPrice()
                    )).toList();

            return response;

        }catch (SQLException e){
            System.out.println(e.getMessage());
            return null;
        }
    }

    @Override
    public ProductResponseDto createProduct(ProductCreateDto product) {

        try {

            Connection conn = DriverManager.getConnection(url, user,password);
            String sql = """
                    INSERT INTO products
                    (name, price, stock, category_id)
                    VALUES (?, ?, ?,?)
                    RETURNING id
                    """;
            PreparedStatement statement = conn.prepareStatement(sql);

            statement.setString(1, product.name());
            statement.setDouble(2, product.price());
            statement.setInt(3, product.stock());
            statement.setInt(4, product.categoryId());

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()){
                int id = resultSet.getInt("id");

                String getData = "SELECT * FROM products WHERE id = ?";
                PreparedStatement stm = conn.prepareStatement(getData);
                stm.setInt(1,id );


                ResultSet rs = stm.executeQuery();

                if(rs.next()){
                    int ProId = rs.getInt("id");
                    String name = rs.getString("name");
                    double price = rs.getDouble("price");
                    int stock = rs.getInt("stock");

                    return new ProductResponseDto(id,name,stock,price);

                }
                return null;

            }
            return null;
        }catch (SQLException e){
            System.out.println(e.getMessage());
            return null;
        }


    }
}
