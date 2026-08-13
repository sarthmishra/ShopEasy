package com.ecommerce.dao;

import com.ecommerce.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // ✅ REGISTER USER
    public void register(User user) {
        String sql = "INSERT INTO users(username, password) VALUES (?, ?)";
        jdbcTemplate.update(sql, user.getUsername(), user.getPassword());
    }

    public boolean usernameExists(String username) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM users WHERE username=?",
                Integer.class,
                username
        );
        return count != null && count > 0;
    }

    // ✅ LOGIN USER (CLEAN VERSION)
    public User login(String username, String password) {

        String sql = "SELECT id, username, password FROM users WHERE username=? AND password=?";

        List<User> users = jdbcTemplate.query(sql, userRowMapper(), username, password);

        return users.isEmpty() ? null : users.get(0);
    }

    // ✅ REUSABLE ROW MAPPER
    private RowMapper<User> userRowMapper() {
        return (rs, rowNum) -> {
            User user = new User();
            user.setId(rs.getInt("id"));
            user.setUsername(rs.getString("username"));
            user.setPassword(rs.getString("password"));
            return user;
        };
    }
}
