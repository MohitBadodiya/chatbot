package com.example.chatbot.service;

import org.springframework.stereotype.Service;

@Service
public class ChatService {

    public String getReply(String message) {

        if (message == null) {
            return "Invalid message";
        }

        String msg = message.toLowerCase();

        switch (msg) {
            case "hi":
                return "Hello";
            case "bye":
                return "Goodbye";
            default:
                return "I didn't understand that";
        }
    }
}