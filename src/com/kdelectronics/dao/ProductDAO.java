package com.kdelectronics.dao;

import com.kdelectronics.db.DatabaseConnection;
import com.kdelectronics.model.Product;

import java.sql.*;

public class ProductDAO {

    public boolean create(Product product) {
        String sql = "INSERT INTO products (code, name, description, base_price, sale_price, category, quantity, active) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, 1)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, product.getCode());
            pstmt.setString(2, product.getName());
            pstmt.setString(3, product.getDescription());
            pstmt.setDouble(4, product.getBasePrice());
            pstmt.setDouble(5, product.getSalePrice());
            pstmt.setString(6, product.getCategory());
            pstmt.setInt(7, product.getQuantity());
            pstmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error creating product: " + e.getMessage());
            return false;
        }
    }

    public Product findByCode(String code) {
        String sql = "SELECT * FROM products WHERE code = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, code);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToProduct(rs);
            }

        } catch (SQLException e) {
            System.out.println("Error finding product: " + e.getMessage());
        }
        return null;
    }

    public boolean update(Product product) {
        String sql = "UPDATE products SET name = ?, description = ?, base_price = ?, " +
                     "sale_price = ?, category = ?, quantity = ? WHERE code = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, product.getName());
            pstmt.setString(2, product.getDescription());
            pstmt.setDouble(3, product.getBasePrice());
            pstmt.setDouble(4, product.getSalePrice());
            pstmt.setString(5, product.getCategory());
            pstmt.setInt(6, product.getQuantity());
            pstmt.setString(7, product.getCode());

            int rows = pstmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Error updating product: " + e.getMessage());
            return false;
        }
    }

    public boolean deactivate(String code) {
        String sql = "UPDATE products SET active = 0 WHERE code = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, code);
            int rows = pstmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Error deactivating product: " + e.getMessage());
            return false;
        }
    }

    private Product mapResultSetToProduct(ResultSet rs) throws SQLException {
        Product product = new Product();
        product.setCode(rs.getString("code"));
        product.setName(rs.getString("name"));
        product.setDescription(rs.getString("description"));
        product.setBasePrice(rs.getDouble("base_price"));
        product.setSalePrice(rs.getDouble("sale_price"));
        product.setCategory(rs.getString("category"));
        product.setQuantity(rs.getInt("quantity"));
        product.setActive(rs.getInt("active") == 1);
        return product;
    }
}
