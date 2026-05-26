// Leaderboard.java
package com.example.mentalhealthapp.service;

import com.example.mentalhealthapp.models.User;

import java.util.HashMap;
import java.util.Map;

public class Leaderboard {
    private Map<String, Integer> scores = new HashMap<>();

    public void updateScore(User user, int points) {
        // Use getPoints() instead of getScore()
        scores.put(user.getUsername(), user.getPoints() + points);
    }

    public Map<String, Integer> getLeaderboard() {
        return scores;
    }
}
