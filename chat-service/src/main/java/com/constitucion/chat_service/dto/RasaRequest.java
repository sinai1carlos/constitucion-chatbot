package com.constitucion.chat_service.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RasaRequest {
    private String sender;
    private String message;
}