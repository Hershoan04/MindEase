package com.example.mentalhealthapp.controller;
import java.util.Scanner;
import com.example.mentalhealthapp.models.User;
import com.example.mentalhealthapp.models.ChatMessage;  // Import the ChatMessage class
import com.example.mentalhealthapp.service.UserService;
import com.example.mentalhealthapp.service.CourseService;
import com.example.mentalhealthapp.service.ChatService; // Import the ChatService class
import com.example.mentalhealthapp.models.Course;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;

public class UserController {
    private UserService userService = new UserService();
    private CourseService courseService = new CourseService();
    private ChatService chatService = new ChatService();// Create an instance of ChatService
    private static final String CHAT_HISTORY_FILE = "chat_history.txt";
    
    public void startApp() {
        Scanner scanner = new Scanner(System.in);

        // Centered ASCII Art with heart and plus symbols

            // ANSI escape codes for colors
            final String RESET = "\u001B[0m";
            final String CYAN = "\u001B[36m";
            final String RED = "\u001B[31m";
            final String YELLOW = "\u001B[33m";
            final String GREEN = "\u001B[32m";

                System.out.println(CYAN + "╔══════════════════════════════════════════════╗" + RESET);
                System.out.println(CYAN + "║          Welcome to Mental Health App        ║" + RESET);
                System.out.println(CYAN + "╚══════════════════════════════════════════════╝" + RESET);

                System.out.println(RED + "		           ♥           +                " + RESET);
                System.out.println(RED + "		                _____                    " + RESET);
                System.out.println(RED + "		             .-'     `-.                 " + RESET);
                System.out.println(YELLOW + "     NURTURING      /           \\                " + RESET);
                System.out.println(YELLOW + "	    EMOTIONAL     |   (●) (●)  |               " + RESET);
                System.out.println(YELLOW + "	     BALANCE      \\      |     /                " + RESET);
                System.out.println(RED + "		            `-._____.-'                 " + RESET);
                System.out.println(RED + "		               | | |                    " + RESET);
                System.out.println(RED + "		              /  |  \\                  " + RESET);
                System.out.println(RED + "		             '---'---'                  " + RESET);
                System.out.println(RED + "		              +        ♥               " + RESET);

                System.out.println(GREEN + "╔═══════════════════════════════════╗" + RESET);
                System.out.println(GREEN + "║            Main Menu              ║" + RESET);
                System.out.println(GREEN + "╚═══════════════════════════════════╝" + RESET);
                System.out.println(GREEN + "╔═══════════════════════════════════╗" + RESET);
                System.out.println(GREEN + "║          1. Sign Up               ║" + RESET);
                System.out.println(GREEN + "║          2. Log In                ║" + RESET);
                System.out.println(GREEN + "║          3. View Courses          ║" + RESET);
                System.out.println(GREEN + "║          4. Mood Analysis         ║" + RESET);
                System.out.println(GREEN + "║          5. Community Chat        ║" + RESET);
                System.out.println(GREEN + "║          6. View Leaderboard      ║" + RESET);
                System.out.println(GREEN + "║          7. Exit                  ║" + RESET);
                System.out.println(GREEN + "╚═══════════════════════════════════╝" + RESET);
            
        


        while (true) {
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    signUp(scanner);
                    break;
                case 2:
                    login(scanner);
                    break;
                case 3:
                    viewCourses(scanner);
                    break;
                case 4:
                    moodAnalysis(scanner);
                    break;
                case 5:
                    communityChat(scanner);
                    break;
                case 6:
                    showLeaderboard();
                    break;
                case 7:
                    System.out.println("Thank you for using Mental Health App!");
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }



    private void communityChat(Scanner scanner) {
        System.out.println("\n--- Community Chat ---");

        // Display chat history from file
        displayChatHistoryFromFile();

        while (true) {
            System.out.println("\nCurrent Messages:");
            for (ChatMessage message : chatService.getMessages()) {
                System.out.println(message);
            }

            System.out.print("Enter your message (or type 'exit' to go back): ");
            String messageContent = scanner.nextLine();

            if (messageContent.equalsIgnoreCase("exit")) {
                break;
            }

            // Get the username from the user session (or prompt for it)
            System.out.print("Enter your username: ");
            String username = scanner.nextLine();

            // Create and add the message to the chat
            ChatMessage chatMessage = new ChatMessage(username, messageContent);
            chatService.addMessage(chatMessage);
            saveMessageToFile(chatMessage); // Save message to file
            System.out.println("Message sent! 💬");
        }
    }

    // Method to display chat history from file
    private void displayChatHistoryFromFile() {
        System.out.println("\n--- Chat History ---");
        File chatHistoryFile = new File(CHAT_HISTORY_FILE);

        try (Scanner fileScanner = new Scanner(chatHistoryFile)) {
            while (fileScanner.hasNextLine()) {
                System.out.println(fileScanner.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("No previous chat history found.");
        }
    }

    // Method to save chat message to file
    private void saveMessageToFile(ChatMessage message) {
        try (FileWriter writer = new FileWriter(CHAT_HISTORY_FILE, true)) {
            writer.write(message.toString() + "\n");
        } catch (IOException e) {
            System.out.println("Error saving message to file: " + e.getMessage());
        } 
    }

    // Other existing methods...

    private void signUp(Scanner scanner) {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        String result = userService.signUp(username, password);
        System.out.println(result);
    }

    private void login(Scanner scanner) {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        User user = userService.login(username, password);
        if (user != null) {
            System.out.println("Login successful! Welcome back, " + username + " 🎈");
        } else {
            System.out.println("Invalid credentials! Please try again.");
        }
    }

    private void viewCourses(Scanner scanner) {
        System.out.println("\n--- Available Courses ---");
        for (int i = 0; i < courseService.getCourses().size(); i++) {
            Course course = courseService.getCourses().get(i);
            System.out.println(i + ": " + course.getName());
        }

        System.out.print("Enter the course ID to enroll, or type '-1' to go back: ");
        int courseId = scanner.nextInt();
        scanner.nextLine(); // consume newline

        if (courseId >= 0 && courseId < courseService.getCourses().size()) {
            System.out.print("Enter your username to enroll: ");
            String username = scanner.nextLine();
            if (courseService.enrollUser(courseId, username)) {
                System.out.println("You have successfully enrolled in the course! 📚");
                int points = courseService.getCourses().get(courseId).engageWithActivities(scanner);
                userService.updateScore(username, points);
            } else {
                System.out.println("Failed to enroll. Please check the course ID and try again.");
            }
        }
    }

    private void showLeaderboard() {
        System.out.println("\n--- Leaderboard ---");
        Map<String, Integer> leaderboard = userService.getLeaderboard();
        leaderboard.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .forEach(entry -> System.out.println(entry.getKey() + ": " + entry.getValue() + " points"));
    }

    // Updated method for mood analysis
    private void moodAnalysis(Scanner scanner) {
        System.out.println("\n--- Mood Analysis ---");
        String[] questions = {
                "1. How would you rate your overall mood today? (1-5)",
                "2. How stressed do you feel? (1-5, where 1 is not stressed at all and 5 is extremely stressed)",
                "3. How well do you sleep on average? (1-5, where 1 is very poorly and 5 is very well)",
                "4. How supported do you feel by friends or family? (1-5, where 1 is not supported at all and 5 is very supported)",
                "5. How much are you engaging in activities you enjoy? (1-5, where 1 is not at all and 5 is very much)"
        };

        int moodScore = 0;

        for (String question : questions) {
            System.out.println(question);
            int answer;
            try {
                answer = scanner.nextInt();
                if (answer < 1 || answer > 5) {
                    System.out.println("Please enter a number between 1 and 5.");
                    return;  // Exit the method if input is invalid
                }
                moodScore += answer;
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number between 1 and 5.");
                scanner.nextLine();  // Clear the buffer
                return;  // Exit the method on invalid input
            }
        }

        // Provide feedback based on mood score
        if (moodScore >= 20) {
            System.out.println("You seem to be in a good mood! Keep it up! 😊");
        } else if (moodScore >= 15) {
            System.out.println("You have a neutral mood. Consider doing activities that uplift you!");
        } else {
            System.out.println("It looks like you might be feeling low. Don't hesitate to reach out for support.");
        }

        // Provide suggestions based on the total mood score
        System.out.println("Your total mood score is: " + moodScore);
        if (moodScore < 15) {
            System.out.println("Here are some suggestions:");
            System.out.println("- Consider talking to a friend or family member.");
            System.out.println("- Make time for hobbies you enjoy.");
            System.out.println("- Try practicing relaxation techniques, like meditation.");
        } else {
            System.out.println("It's great that you are engaging in activities you enjoy!");
        }
    }
}

