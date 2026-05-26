 package com.example.mentalhealthapp.service;

import com.example.mentalhealthapp.models.Course; 
import com.example.mentalhealthapp.models.Activity;
import com.example.mentalhealthapp.games.BreathCountingGame;
import com.example.mentalhealthapp.games.EmpathyMatch;
import com.example.mentalhealthapp.games.HealthyHabitDiceGame;
import com.example.mentalhealthapp.games.ReactionTest;

import java.util.ArrayList;
import java.util.List;

public class CourseService {
    private List<Course> courses;

    public CourseService() {
        courses = new ArrayList<>();
        initializeCourses();
    }

    private void initializeCourses() {
        Course empathyCourse = new Course("Empathy");
        empathyCourse.addActivity(new Activity("Empathy Quiz", "Answer questions to deepen your understanding of empathy.", 10, Activity.ActivityType.QUIZ));
        empathyCourse.addActivity(new Activity("Empathy Reflection", "Think about a time you empathized with someone recently and how it impacted the interaction.", 5, Activity.ActivityType.REFLECTION));
        empathyCourse.addActivity(new Activity("Empathy Challenge", "Listen actively to someone without interrupting.", 7, Activity.ActivityType.CHALLENGE));
        empathyCourse.addActivity(new Activity("Empathy Match Game", "Respond empathetically to scenarios.", 10, Activity.ActivityType.GAME, new EmpathyMatch()));
        courses.add(empathyCourse);

        Course nutritionCourse = new Course("Nutrition Basics");
        nutritionCourse.addActivity(new Activity("Nutrition Basics Quiz", "Test your knowledge on balanced diets and healthy eating.", 10, Activity.ActivityType.QUIZ));
        nutritionCourse.addActivity(new Activity("Nutrition Reflection", "Reflect on a recent meal and assess its balance and effect on your well-being.", 5, Activity.ActivityType.REFLECTION));
        nutritionCourse.addActivity(new Activity("Nutrition Challenge", "Swap one sugary drink for water and observe the effects.", 8, Activity.ActivityType.CHALLENGE));
        nutritionCourse.addActivity(new Activity("Healthy Habit Dice Game", "Roll the dice to see who gets the highest healthy habit points.", 10, Activity.ActivityType.GAME, new HealthyHabitDiceGame()));
        courses.add(nutritionCourse);

        Course mindfulnessCourse = new Course("Mindfulness Practice");
        mindfulnessCourse.addActivity(new Activity("Mindfulness Quiz", "Quiz on mindful techniques and benefits.", 10, Activity.ActivityType.QUIZ));
        mindfulnessCourse.addActivity(new Activity("Mindfulness Reflection", "Recall a moment when you felt truly present and its impact on your day.", 5, Activity.ActivityType.REFLECTION));
        mindfulnessCourse.addActivity(new Activity("Mindfulness Challenge", "Spend 5 minutes in nature observing without judgment.", 8, Activity.ActivityType.CHALLENGE));
        mindfulnessCourse.addActivity(new Activity("Breath Counting Game", "Match the computer's breath count rhythm.", 10, Activity.ActivityType.GAME, new BreathCountingGame()));
        courses.add(mindfulnessCourse);

        Course fitnessCourse = new Course("Fitness & Wellbeing");
        fitnessCourse.addActivity(new Activity("Fitness Quiz", "Answer questions on exercise and recovery to test your knowledge.", 10, Activity.ActivityType.QUIZ));
        fitnessCourse.addActivity(new Activity("Fitness Reflection", "Reflect on your last workout and its effects on your energy and mood.", 5, Activity.ActivityType.REFLECTION));
        fitnessCourse.addActivity(new Activity("Fitness Challenge", "Take a brisk 10-minute walk and note your energy level after.", 8, Activity.ActivityType.CHALLENGE));
        fitnessCourse.addActivity(new Activity("Reaction Test Game", "Check your reaction time.", 10, Activity.ActivityType.GAME, new ReactionTest()));
        courses.add(fitnessCourse);
    }

    public List<Course> getCourses() {
        return courses;
    }
    
    
    public boolean enrollUser(int courseId, String username) {
        if (courseId < 0 || courseId >= courses.size()) {
            System.out.println("Invalid course ID.");
            return false;
        }
        Course course = courses.get(courseId);
        course.enrollUser(username);
        return true;
    }
}
