package Banking_System;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.*;
import java.security.MessageDigest;

public class UserService {

    // Map<String, String> userData = new HashMap<>();

    // public UserService() {
    // // userData.put("admin", "admin");
    // }

    public int login(String username, String password) {
        // return userData.containsKey(username) &&
        // userData.get(username).equals(password);

        String query = "SELECT * FROM users WHERE username = ? AND password = ?";

        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query)) {
            // System.out.println("Username: " + username);
            // System.out.println("Password: " + password);

            ps.setString(1, username);
            String hashedPassword = hashPassword(password);
            ps.setString(2, hashedPassword);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("user_id");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1; // Login failed
    }

    public boolean register(String username, String password) {
        // if(userData.containsKey(username)){
        // return false; // Username already exists
        // }
        // else{
        // userData.put(username, password);
        // return true; // Registered Successfully
        // }

        String userQuery = "INSERT INTO users(username, password) VALUES(?, ?)";

        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(userQuery, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, username);
            String hashedPassword = hashPassword(password);
            ps.setString(2, hashedPassword);

            ps.executeUpdate();

            // Get generated user_id
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                int userId = rs.getInt(1);

                // 🔥 Create account for this user
                String accQuery = "INSERT INTO accounts(user_id, balance) VALUES(?, 0)";
                PreparedStatement ps2 = con.prepareStatement(accQuery);
                ps2.setInt(1, userId);
                ps2.executeUpdate();
            }

            return true;

        } catch (SQLIntegrityConstraintViolationException e) {
            return false; // username already exists
        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = md.digest(password.getBytes(java.nio.charset.StandardCharsets.UTF_8));

            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }

            return sb.toString();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
