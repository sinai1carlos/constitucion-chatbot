package com.constitucion.chat_service.controller;

import com.constitucion.chat_service.dto.ChatRequest;
import com.constitucion.chat_service.dto.ChatResponse;
import com.constitucion.chat_service.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class ChatController {
    private final ChatService chatService;

    @PostMapping
    public Mono<ChatResponse> chat(@RequestBody ChatRequest request) {
        return chatService.processMessage(request);
    }

    @GetMapping("/health")
    public Mono<String> health() {
        return Mono.just("Chat service is running");
    }
}