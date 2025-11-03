package service;

import dao.UserDAO;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class AuthService {
    private UserDAO userDAO = new UserDAO();

    public String hash(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hb = md.digest(input.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : hb) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean register(String username, String password, String role, String name, String contact) {
        String pwHash = hash(password);
        return userDAO.registerUser(username, pwHash, role, name, contact);
    }

    public boolean login(String username, String password) {
        String pwHash = hash(password);
        return userDAO.validateLogin(username, pwHash);
    }
}
