package com.example.mentalhealthapp.service;

import com.example.mentalhealthapp.models.ChatMessage;

import java.util.ArrayList;
import java.util.List;

public class ChatService {
    private List<ChatMessage> chatMessages = new ArrayList<>();

    public void addMessage(ChatMessage message) {
        chatMessages.add(message);
    }

    public List<ChatMessage> getMessages() {
        return chatMessages;
    }
}
