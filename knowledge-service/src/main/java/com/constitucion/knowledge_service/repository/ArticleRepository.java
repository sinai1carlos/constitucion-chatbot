package com.constitucion.knowledge_service.repository;

import com.constitucion.knowledge_service.entity.Article;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ArticleRepository extends ReactiveCrudRepository<Article,Long> {
    // Buscar por número de artículo (exacto)
    Mono<Article> findByArticleNumber(String articleNumber);

    // Buscar por contenido (texto libre)
    @Query("SELECT * FROM constitutional_articles WHERE content ILIKE $1")
    Flux<Article> findByContentContaining(String searchTerm);

    // Buscar por tags
    @Query("SELECT * FROM constitutional_articles WHERE $1 = ANY(tags)")
    Flux<Article> findByTag(String tag);

    // Buscar por capítulo
    Flux<Article> findByChapter(String chapter);

    // Buscar todos ordenados por númer
    @Query("SELECT * FROM constitutional_articles ORDER BY article_number")
    Flux<Article> findAllOrdered();
}
