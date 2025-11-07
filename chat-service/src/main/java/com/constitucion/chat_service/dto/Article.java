package com.constitucion.chat_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Article {
    private String id;
    private String articleNumber;
    private String title;
    private String content;
    private String chapter;
    private String section;
    private List<String> tags;
    private LocalDateTime createdAt;
}