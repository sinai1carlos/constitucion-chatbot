package com.constitucion.chat_service.service;

import com.constitucion.chat_service.client.KnowledgeServiceClient;
import com.constitucion.chat_service.dto.*;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
@Slf4j
public class ChatService {
    private final RasaService rasaService;

    public Mono<ChatResponse> processMessage(ChatRequest request) {
        log.info("Processing message: {}", request.getMessage());

        // 1. Enviar mensaje a RASA (RASA ya hace todo el procesamiento)
        return rasaService.sendMessage(request.getMessage(), request.getSender())
                .map(rasaResponse -> {
                    log.info("RASA response - Intent: {}, Article: {}",
                            rasaResponse.getIntent(), rasaResponse.getArticle());

                    // 2. Construir respuesta basada en lo que RASA ya procesó
                    return ChatResponse.builder()
                            .reply(rasaResponse.getText())  // RASA ya formateó la respuesta
                            .intent(rasaResponse.getIntent())
                            .article(rasaResponse.getArticle())
                            .articles(rasaResponse.getArticles()) // Si RASA incluye artículos
                            .build();
                })
                .onErrorResume(e -> {
                    log.error("Error processing message", e);
                    return Mono.just(ChatResponse.builder()
                            .reply("Lo siento, ocurrió un error. Por favor, intenta de nuevo.")
                            .intent("error")
                            .build());
                });
    }
}