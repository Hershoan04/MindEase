package com.example.mentalhealthapp.games;

import java.util.Random;
import java.util.Scanner;

public class HealthyHabitDiceGame implements Game {
    @Override
    public int play() {
        System.out.println("Welcome to the Healthy Habit Dice Game!");
        System.out.println("Roll the dice to see who gets the highest healthy habit points.");

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int userScore = 0;
        int computerScore = 0;

        for (int i = 1; i <= 3; i++) {
            System.out.println("\nRound " + i + ": Press Enter to roll the dice.");
            scanner.nextLine();
            int userRoll = random.nextInt(6) + 1; // User rolls the dice
            int computerRoll = random.nextInt(6) + 1; // Computer rolls the dice

            System.out.println("You rolled: " + userRoll);
            System.out.println("Computer rolled: " + computerRoll);

            if (userRoll > computerRoll) {
                System.out.println("You win this round! +1 point.");
                userScore++;
            } else if (userRoll < computerRoll) {
                System.out.println("Computer wins this round.");
                computerScore++;
            } else {
                System.out.println("It's a tie.");
            }
        }

        System.out.println("\nYour total score: " + userScore);
        System.out.println("Computer's score: " + computerScore);
        if (userScore > computerScore) {
            System.out.println("Congratulations! You win the Healthy Habit Dice Game.");
        } else {
            System.out.println("Better luck next time!");
        }

        return userScore; // Return user score to integrate with your points system
    }
}
