package com.tollplaza.repository;

import com.tollplaza.main.DBConnection;
import com.tollplaza.entity.User;

import java.sql.*;

public class UserRepository {

    public static User Login(String username, String password) {

        String sql = "SELECT * FROM users WHERE username=? AND password=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.setString(2, password);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new User(
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role"),
                        rs.getString("phone")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public static void addUser(String username, String password,
                               String role, String phone) {

        String sql = "INSERT INTO users (username,password,role,phone) VALUES (?,?,?,?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.setString(2, password);
            pstmt.setString(3, role);
            pstmt.setString(4, phone);

            pstmt.executeUpdate();
            System.out.println("User Added Successfully");

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Username already exists!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void removeUser(String username) {

        String sql = "DELETE FROM users WHERE username=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);

            int rows = pstmt.executeUpdate();

            if (rows > 0)
                System.out.println("User removed successfully");
            else
                System.out.println("Username not found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void printUsers() {

        String sql = "SELECT * FROM users";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {

                String username = rs.getString("username");
                String password = rs.getString("password");
                String role = rs.getString("role");
                String phone = rs.getString("phone");

                System.out.println("Username: " + username +
                        ", Password: " + password +
                        ", Role: " + role +
                        ", Phone: " + phone);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}