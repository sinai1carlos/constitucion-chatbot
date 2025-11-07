package com.constitucion.chat_service.dto;

import lombok.Data;

@Data
public class ChatRequest {
    private String message;
    private String sender;
}