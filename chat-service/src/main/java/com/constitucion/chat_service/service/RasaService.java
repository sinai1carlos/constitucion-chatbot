package com.constitucion.chat_service.service;

import com.constitucion.chat_service.dto.Article;
import com.constitucion.chat_service.dto.RasaRequest;
import com.constitucion.chat_service.dto.RasaResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;
@Service
@RequiredArgsConstructor
@Slf4j
public class RasaService {
    private final WebClient rasaWebClient;

    public Mono<RasaResponse> sendMessage(String message, String sender) {
        log.info("Sending message to RASA: {}", message);

        RasaRequest request = RasaRequest.builder()
                .sender(sender != null ? sender : "user_" + System.currentTimeMillis())
                .message(message)
                .build();

        // Solo llamar a RASA - RASA ya se encarga de llamar al Knowledge Service
        return rasaWebClient.post()
                .uri("/webhooks/rest/webhook")
                .bodyValue(request)
                .retrieve()
                .bodyToFlux(Map.class)
                .collectList()
                .map(this::parseRasaResponse)
                .doOnError(e -> log.error("Error calling RASA", e));
    }

    private RasaResponse parseRasaResponse(List<Map> rasaResponses) {
        if (rasaResponses.isEmpty()) {
            return RasaResponse.builder()
                    .text("No entendí tu mensaje. ¿Podrías reformularlo?")
                    .intent("unknown")
                    .build();
        }

        // Concatenar todos los textos de RASA
        StringBuilder fullText = new StringBuilder();
        for (Map<String, Object> response : rasaResponses) {
            if (response.containsKey("text")) {
                fullText.append(response.get("text")).append("\n");
            }
        }

        // Detectar intención basada en el contenido
        String detectedIntent = detectIntentFromText(fullText.toString());

        return RasaResponse.builder()
                .text(fullText.toString().trim())
                .intent(detectedIntent)
                .article(extractArticleFromResponse(fullText.toString()))
                .build();
    }

    private String detectIntentFromText(String text) {
        if (text.contains("Artículo") && text.contains("Capítulo")) {
            return "consultar_articulo";
        } else if (text.contains("Encontré") && text.contains("artículo")) {
            return "buscar_contenido";
        } else if (text.contains("Capítulo") && text.contains("Artículos")) {
            return "consultar_capitulo";
        }
        return "unknown";
    }

    private String extractArticleFromResponse(String text) {
        // Extraer número de artículo del texto de respuesta
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile("Artículo\\s+(\\d+)");
        java.util.regex.Matcher matcher = pattern.matcher(text);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }
}