package com.constitucion.knowledge_service.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.data.relational.core.mapping.Column;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Table("constitutional_articles")
public class Article {
    @Id
    private Long id;

    @Column("article_number")
    private String articleNumber;  // "Artículo 1", "Art. 2", etc.

    private String title;          // "Defensa de la persona"
    private String content;        // Texto completo del artículo
    private String chapter;        // "Principios Fundamentales"
    private String section;        // "Derechos Fundamentales"

    @Column("tags")
    private List<String> tags;     // ["dignidad", "persona", "estado"]

    @Column("created_at")
    private LocalDateTime createdAt;

//    @Column("updated_at")
//    private LocalDateTime updatedAt;

    // Constructor para tests
    public Article(String articleNumber, String title, String content, String chapter, List<String> tags) {
        this.articleNumber = articleNumber;
        this.title = title;
        this.content = content;
        this.chapter = chapter;
        this.tags = tags;
        this.createdAt = LocalDateTime.now();
//        this.updatedAt = LocalDateTime.now();
    }
}