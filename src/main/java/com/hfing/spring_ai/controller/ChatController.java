package com.hfing.spring_ai.controller;

import com.hfing.spring_ai.dto.ChatRequest;
import com.hfing.spring_ai.dto.ExpenseInfo;
import com.hfing.spring_ai.dto.FilmInfo;
import com.hfing.spring_ai.service.ChatService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
public class ChatController {

    private final ChatService chatService;


    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping("/chat")
    ExpenseInfo chat (@RequestBody ChatRequest chatRequest) {
        return chatService.chat(chatRequest);
    }

    @PostMapping("chat-with-image")
    String chatWithImage (@RequestParam("file") MultipartFile file, @RequestParam("message") String message) {
        return  chatService.chatWithImage(file, message);
    }
}
