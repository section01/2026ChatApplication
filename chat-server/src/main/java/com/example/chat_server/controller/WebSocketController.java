package com.example.chat_server.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

// WebSocketによるメッセージ通信を担当するController
@Controller
public class WebSocketController {

    // クライアントから受信したメッセージを全員に配信
    @MessageMapping("/chat")
    @SendTo("/topic/messages")
    public String sendMessage(String message) {
        return message;
    }
}