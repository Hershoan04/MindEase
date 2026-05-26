package com.example.mentalhealthapp;

import com.example.mentalhealthapp.controller.UserController;

public class MentalHealthApp {
    public static void main(String[] args) {
        UserController appController = new UserController();
        appController.startApp();
    }
}

