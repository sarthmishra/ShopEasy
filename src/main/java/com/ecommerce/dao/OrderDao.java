package com.ecommerce.dao;

import com.ecommerce.model.CartItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Repository
public class OrderDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // ✅ SAVE ORDER
    public int saveOrder(int userId, double total) {

        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement statement = connection.prepareStatement(
                    "INSERT INTO orders(user_id, total) VALUES (?, ?)",
                    Statement.RETURN_GENERATED_KEYS
            );
            statement.setInt(1, userId);
            statement.setDouble(2, total);
            return statement;
        }, keyHolder);

        Number generatedId = keyHolder.getKey();
        if (generatedId == null) {
            throw new IllegalStateException("Unable to retrieve the generated order ID");
        }
        return generatedId.intValue();
    }

    // ✅ SAVE ORDER ITEMS
    public void saveOrderItems(int orderId, List<CartItem> cart) {

        for (CartItem item : cart) {
            jdbcTemplate.update(
                    "INSERT INTO order_items(order_id, product_id, quantity) VALUES (?, ?, ?)",
                    orderId,
                    item.getProduct().getId(),
                    item.getQuantity()
            );
        }
    }

    // ✅ GET USER ORDERS
    public List<String> getOrdersByUser(int userId) {
        return jdbcTemplate.query(
                "SELECT id, total, order_date FROM orders WHERE user_id=? ORDER BY order_date DESC, id DESC",
                (rs, rowNum) ->
                        "Order ID: " + rs.getInt("id") +
                        " | Total: ₹" + rs.getDouble("total") +
                        " | Date: " + rs.getTimestamp("order_date"),
                userId
        );
    }
}
