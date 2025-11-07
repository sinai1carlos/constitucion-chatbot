package com.constitucion.chat_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ChatResponse {
    private String reply;           // Respuesta formateada (viene de RASA)
    private String intent;          // Intención detectada
    private String article;         // Número de artículo (si aplica)
    private List<Article> articles; // Lista de artículos (para búsquedas múltiples)
}