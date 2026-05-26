package com.example.mentalhealthapp.games;

import java.util.Scanner;
import java.util.Random;

public class ReactionTest implements Game {
    @Override
    public int play() {
        System.out.println("Welcome to the Reaction Test Game!");
        System.out.println("React as fast as you can when you see 'GO!'.");

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int score = 0;

        for (int i = 1; i <= 3; i++) {
            System.out.println("\nGet ready...");
            pause(random.nextInt(3000) + 2000);  // Random wait between 2-5 seconds
            System.out.println("GO!");

            long startTime = System.currentTimeMillis();
            scanner.nextLine(); // User presses Enter
            long reactionTime = System.currentTimeMillis() - startTime; // Calculate reaction time

            System.out.println("Your reaction time: " + reactionTime + " milliseconds.");
            if (reactionTime < 500) {
                System.out.println("Excellent! +1 point.");
                score++;
            } else {
                System.out.println("Try to react faster next time.");
            }
        }

        System.out.println("\nYour total score: " + score);
        System.out.println("Thanks for playing the Reaction Test Game!");
        return score; // Return score to integrate with your points system
    }

    private void pause(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
