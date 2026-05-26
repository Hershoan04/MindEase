package com.example.mentalhealthapp.games;

import java.util.Scanner;
import java.util.Random;

public class BreathCountingGame implements Game {
    @Override
    public int play() {
        System.out.println("Welcome to the Breath Counting Game!");
        System.out.println("Try to match the computer's breath count rhythm.");

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        int score = 0;

        for (int i = 1; i <= 5; i++) {
            int computerBreathTime = random.nextInt(4) + 2;  // Random breath time between 2-5 seconds
            System.out.println("\nRound " + i + ": The computer's breath time is " + computerBreathTime + " seconds.");
            System.out.println("Press Enter after " + computerBreathTime + " seconds to match the timing.");

            long startTime = System.currentTimeMillis();
            scanner.nextLine(); // Wait for the user to press Enter
            long userBreathTime = (System.currentTimeMillis() - startTime) / 1000; // Calculate elapsed time

            if (Math.abs(computerBreathTime - userBreathTime) <= 1) {
                System.out.println("Perfect timing! You gain 1 point.");
                score++;
            } else {
                System.out.println("Close, but off by " + Math.abs(computerBreathTime - userBreathTime) + " seconds.");
            }
        }

        System.out.println("\nYour total score: " + score);
        System.out.println("Thanks for playing the Breath Counting Game!");
        return score; // Return the score to integrate with your points system
    }
}
