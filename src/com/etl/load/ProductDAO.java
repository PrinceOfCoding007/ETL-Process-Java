package com.etl.load;

import com.etl.model.Product;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    // ✅ Update connection details as per your system
    private static final String URL = "jdbc:sqlserver://localhost:1434;instanceName=3DGLAPT014;databaseName=UserDB;encrypt=false";
    private static final String USER = "Prince";         
    private static final String PASSWORD = "Prince@6263177977#"; 

    // ✅ INSERT Product
    public void merge(Product p) throws SQLException {
        String sql = "MERGE INTO Products AS target\r\n"
        		+ "USING (VALUES (?, ?, ?, ?, ?)) AS source (product_id, product_name, category, price, stock)\r\n"
        		+ "ON target.product_id = source.product_id\r\n"
        		+ "WHEN MATCHED THEN \r\n"
        		+ "    UPDATE SET \r\n"
        		+ "        product_name = source.product_name,\r\n"
        		+ "        category = source.category,\r\n"
        		+ "        price = source.price,\r\n"
        		+ "        stock = source.stock\r\n"
        		+ "WHEN NOT MATCHED THEN\r\n"
        		+ "    INSERT (product_id, product_name, category, price, stock)\r\n"
        		+ "    VALUES (source.product_id, source.product_name, source.category, source.price, source.stock);\r\n"
        		+ "";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, p.getProductId());
            stmt.setString(2, p.getProductName());
            stmt.setString(3, p.getCategory());
            stmt.setDouble(4, p.getPrice());
            stmt.setInt(5, p.getStock());
            stmt.executeUpdate();
        }
    }

    // ✅ READ all Products
    public List<Product> getAll() throws SQLException {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT product_id, product_name, category, price, stock FROM Products";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Product(
                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getString("category"),
                        rs.getDouble("price"),
                        rs.getInt("stock")
                ));
            }
        }
        return list;
    }

 
    // ✅ DELETE Product by ID
    public void delete(int productId) throws SQLException {
        String sql = "DELETE FROM Products WHERE product_id = ?";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, productId);
            stmt.executeUpdate();
        }
    }
}
