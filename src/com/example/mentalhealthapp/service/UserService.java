package com.example.mentalhealthapp.service;

import com.example.mentalhealthapp.models.User;

import java.sql.*;
import java.util.HashMap;
import java.util.Map;

public class UserService {
    private Connection connection;

    public UserService() {
        try {
            // Change your database URL, username, and password accordingly
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/userdb",
                    "root",
                    "");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public String signUp(String username, String password) {
        try {
            String query = "INSERT INTO users (username, password, points) VALUES (?, ?, ?)";
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setString(1, username);
            stmt.setString(2, password);
            stmt.setInt(3, 0); // Default points at signup

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                return "Sign-up successful! Welcome, " + username + " 🎉";
            } else {
                return "Sign-up failed! Please try again.";
            }
        } catch (SQLException e) {
            return "Username already exists! Please choose a different username.";
        }
    }

    public User login(String username, String password) {
        try {
            String query = "SELECT * FROM users WHERE username = ?";
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String storedPassword = rs.getString("password");
                if (storedPassword.equals(password)) {
                    return new User(username, storedPassword, rs.getInt("points"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // Login failed
    }

    public void updateScore(String username, int points) {
        try {
            String query = "UPDATE users SET points = points + ? WHERE username = ?";
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setInt(1, points);
            stmt.setString(2, username);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Map<String, Integer> getLeaderboard() {
        Map<String, Integer> leaderboard = new HashMap<>();
        try {
            String query = "SELECT username, points FROM users ORDER BY points DESC LIMIT 10";
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                String username = rs.getString("username");
                int points = rs.getInt("points");
                leaderboard.put(username, points);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return leaderboard;
    }
}