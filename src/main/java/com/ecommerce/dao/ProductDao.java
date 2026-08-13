package com.ecommerce.dao;

import com.ecommerce.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProductDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Product> getAllProducts() {
        return jdbcTemplate.query("SELECT id, name, price, description FROM products", productRowMapper());
    }

    public List<Product> search(String keyword) {
        String searchTerm = "%" + keyword.trim() + "%";
        return jdbcTemplate.query(
                "SELECT id, name, price, description FROM products " +
                        "WHERE name LIKE ? OR description LIKE ?",
                productRowMapper(),
                searchTerm,
                searchTerm
        );
    }

    private org.springframework.jdbc.core.RowMapper<Product> productRowMapper() {
        return (rs, rowNum) -> {
            Product product = new Product();
            product.setId(rs.getInt("id"));
            product.setName(rs.getString("name"));
            product.setPrice(rs.getDouble("price"));
            product.setDescription(rs.getString("description"));
            return product;
        };
    }
}
