package com.example.mentalhealthapp.games;

import java.util.Scanner;

public class EmpathyMatch implements Game {
    @Override
    public int play() {
        System.out.println("Welcome to the Empathy Match Game!");
        System.out.println("Respond empathetically to each scenario.");

        Scanner scanner = new Scanner(System.in);
        int score = 0;

        String[] scenarios = {
            "A friend seems sad. How would you respond?",
            "A family member lost their pet. What would you say?",
            "Your colleague had a bad day. How do you show support?"
        };

        for (String scenario : scenarios) {
            System.out.println("\nScenario: " + scenario);
            System.out.print("Your Response: ");
            String userResponse = scanner.nextLine();

            if (userResponse.length() > 5) { // Check if the response is sufficiently long
                System.out.println("Good empathetic response! +1 point.");
                score++;
            } else {
                System.out.println("Try to be more expressive.");
            }
        }

        System.out.println("\nYour total score: " + score);
        System.out.println("Thanks for playing the Empathy Match Game!");
        return score; // Return the score to integrate with your points system
    }
}
