 package com.example.mentalhealthapp.models;

import java.util.Scanner;

import com.example.mentalhealthapp.games.Game;

public class Activity {
    private String name;
    private String description;
    private int points;
    private ActivityType type;
    private Object game; // Use a specific Game interface/class if applicable

    public enum ActivityType {
        QUIZ,
        REFLECTION,
        CHALLENGE,
        GAME // Added GAME type
    }

    // Constructor for non-game activities
    public Activity(String name, String description, int points, ActivityType type) {
        this.name = name;
        this.description = description;
        this.points = points;
        this.type = type;
        this.game = null; // No game associated
    }

    // New constructor for game activities
    public Activity(String name, String description, int points, ActivityType type, Object game) {
        this.name = name;
        this.description = description;
        this.points = points;
        this.type = type;
        this.game = game; // Assign the game object
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getPoints() {
        return points;
    }

    public ActivityType getType() {
        return type;
    }

    @Override
    public String toString() {
        return String.format("%-30s (%d points): %s [%s]", name, points, description, type);
    }

    public int play(Scanner scanner) {
        switch (type) {
            case QUIZ:
                return playQuiz(scanner);
            case REFLECTION:
                return playReflection(scanner);
            case CHALLENGE:
                return playChallenge(scanner);
            case GAME:
                return playGame(); // Call playGame for GAME type
            default:
                return 0;
        }
    }

    private int playGame() {
        if (game instanceof Game) {
            return ((Game) game).play(); // Call the play method of the game
        }
        System.out.println("No game logic available for this activity.");
        return 0; // No points earned if no game was played
    }

    private int playQuiz(Scanner scanner) {
        System.out.println("Welcome to " + name + "! Answer the questions to earn points.");
        int score = 0;

        String[][] questions = getQuizQuestions();
        for (String[] q : questions) {
            System.out.println(q[0]);
            System.out.println(q[1]);
            System.out.println(q[2]);
            System.out.println(q[3]);
            System.out.print("Your answer (A/B/C): ");
            String answer = scanner.nextLine().toUpperCase();

            if (answer.equals(q[4])) {
                score += 3; // 3 points for a correct answer
                System.out.println("Correct! 🎉");
            } else {
                System.out.println("Wrong answer. Try to remember that next time!");
            }
        }

        System.out.println("Your total score: " + score);
        return score;
    }

    private String[][] getQuizQuestions() {
        if (name.equals("Empathy Quiz")) {
            return new String[][]{
                {"What is empathy?", "Feeling sorry", "Understanding feelings", "Ignoring others", "B"},
                {"How to show empathy?", "Listening", "Interrupting", "Judging", "A"},
                {"Why is empathy important?", "Builds connections", "Creates conflict", "Unnecessary", "A"}
            };
        } else if (name.equals("Nutrition Basics")) {
            return new String[][]{
                {"What is a balanced diet?", "Only fruits", "Variety of foods", "Only proteins", "B"},
                {"Why hydrate?", "Healthy skin", "Dehydration", "Not important", "A"},
                {"Healthy snack?", "Candy", "Nuts", "Chips", "B"}
            };
        } else if (name.equals("Mindfulness Quiz")) {
            return new String[][]{
                {"What is mindfulness?", "Living in the moment", "Focusing on future", "Ignoring emotions", "A"},
                {"What can improve mindfulness?", "Multitasking", "Deep breathing", "Stress", "B"},
                {"Why practice mindfulness?", "Increase stress", "Improve focus", "Avoid people", "B"}
            };
        } else if (name.equals("Fitness Quiz")) {
            return new String[][]{
                {"How often should adults exercise?", "Once a week", "Daily", "Once a month", "B"},
                {"What is important in a workout?", "Consistency", "Skipping warm-up", "Overexertion", "A"},
                {"Best recovery drink?", "Sugary drinks", "Water", "Salty drinks", "B"}
            };
        }
        return new String[0][0];
    }

    private int playReflection(Scanner scanner) {
        if (name.equals("Empathy Reflection")) {
            System.out.println("Think of a recent situation where you showed empathy. How did it affect your relationship with that person?");
        } else if (name.equals("Nutrition Reflection")) {
            System.out.println("Reflect on a meal you ate recently. Was it balanced? How did it make you feel afterward?");
        } else if (name.equals("Mindfulness Reflection")) {
            System.out.println("Recall a recent moment when you felt present. How did it impact your mood and focus?");
        } else if (name.equals("Fitness Reflection")) {
            System.out.println("Think about your last workout. How did you feel during and after it?");
        }
        scanner.nextLine(); // User response (not stored)
        System.out.println("Great reflection! Remember, self-awareness is key to personal growth.");
        return points;
    }

    private int playChallenge(Scanner scanner) {
        if (name.equals("Empathy Challenge")) {
            System.out.println("Today, try to actively listen to someone without interrupting. Notice how it affects your interaction.");
        } else if (name.equals("Nutrition Challenge")) {
            System.out.println("Challenge: Replace one sugary drink today with water and note any differences in your energy or mood.");
        } else if (name.equals("Mindfulness Challenge")) {
            System.out.println("Challenge: Spend 5 minutes observing your surroundings without judgment. Reflect on what you noticed.");
        } else if (name.equals("Fitness Challenge")) {
            System.out.println("Challenge: Take a brisk 10-minute walk today and observe how it impacts your energy levels.");
        }
        scanner.nextLine(); // User response (not stored)
        System.out.println("Challenge completed! Small steps lead to big changes. 🏆");
        return points;
    }
}

