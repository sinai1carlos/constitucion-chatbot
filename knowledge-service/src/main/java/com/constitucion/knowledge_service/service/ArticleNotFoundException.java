package com.constitucion.knowledge_service.service;

// Excepción personalizada
public class ArticleNotFoundException extends RuntimeException {
    public ArticleNotFoundException(String message) {
        super(message);
    }
}