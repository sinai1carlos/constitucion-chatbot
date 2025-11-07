package com.constitucion.chat_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RasaResponse {
    private String text;            // Texto formateado de RASA
    private String intent;          // Intención detectada
    private String article;         // Número de artículo extraído
    private List<Article> articles; // Artículos (para búsquedas que devuelven múltiples)
    private Map<String, String> entities; // Entidades extraídas
}