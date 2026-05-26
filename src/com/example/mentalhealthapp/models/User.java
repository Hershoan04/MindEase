// User.java
package com.example.mentalhealthapp.models;

public class User {
    private String username;
    private String password;
    private int points;

    // Constructor to match the required parameters
    public User(String username, String password, int points) {
        this.username = username;
        this.password = password;
        this.points = points;
    }

    // Getters and Setters
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    // Optional: Add a toString() method for easy debugging
    @Override
    public String toString() {
        return "User{" +
                "username='" + username + '\'' +
                ", points=" + points +
                '}';
    }
}

