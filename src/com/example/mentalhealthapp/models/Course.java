 // Course.java
package com.example.mentalhealthapp.models;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Course {
    private String name;
    private List<Activity> activities;
    private List<String> enrolledUsers;

    public Course(String name) {
        this.name = name;
        this.activities = new ArrayList<>();
        this.enrolledUsers = new ArrayList<>();
    }

    public String getName() { 
        return name;
    }

    public void addActivity(Activity activity) {
        activities.add(activity);
    }

    public List<Activity> getActivities() {
        return activities;
    }

    public void enrollUser(String username) {
        if (!enrolledUsers.contains(username)) {
            enrolledUsers.add(username);
            System.out.println(username + " has been enrolled in " + name + "!");
        } else {
            System.out.println(username + " is already enrolled in " + name + ".");
        }
    }

    public int engageWithActivities(Scanner scanner) {
        String input;
        int totalPoints = 0; // Initialize total points

        while (true) {
            System.out.println("\nActivities in " + name + ":");
            for (Activity activity : activities) {
                System.out.println("- " + activity.toString());
            }

            System.out.println("Enter the name of the activity to play it or type 'exit' to leave:");
            input = scanner.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Exiting the activity menu.");
                break;
            }

            for (Activity activity : activities) {
                if (activity.getName().equalsIgnoreCase(input)) {
                    int earnedPoints = activity.play(scanner);
                    totalPoints += earnedPoints; // Add earned points to total
                    System.out.println("You earned " + earnedPoints + " points from this activity! 🎉");
                    break;
                }
            }
        }
        return totalPoints; // Return the total points earned
    }


    @Override
    public String toString() {
        return String.format("Course: %-30s", name);
    }
}
