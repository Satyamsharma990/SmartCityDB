package dao;

import db.DBConnection;
import model.User;

import java.sql.*;

public class UserDAO {

    public User getUserByUsername(String username) {
        String sql = "SELECT user_id, username, name, role, contact FROM users WHERE username = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new User(rs.getInt("user_id"), rs.getString("username"),
                            rs.getString("name"), rs.getString("role"), rs.getString("contact"));
                }
            }
        } catch (SQLException e) {
            System.err.println("getUserByUsername error: " + e.getMessage());
        }
        return null;
    }

    public boolean registerUser(String username, String passwordHash, String role, String name, String contact) {
        String sql = "INSERT INTO users (username, password_hash, role, name, contact) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, passwordHash);
            ps.setString(3, role);
            ps.setString(4, name);
            ps.setString(5, contact);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("registerUser error: " + e.getMessage());
            return false;
        }
    }

    // Validate login - compare hashed passwords
    public boolean validateLogin(String username, String passwordHash) {
        String sql = "SELECT password_hash FROM users WHERE username = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String stored = rs.getString("password_hash");
                    return stored != null && stored.equals(passwordHash);
                }
            }
        } catch (SQLException e) {
            System.err.println("validateLogin error: " + e.getMessage());
        }
        return false;
    }
}

