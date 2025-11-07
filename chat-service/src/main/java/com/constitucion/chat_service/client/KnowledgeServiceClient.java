package com.constitucion.chat_service.client;

import com.constitucion.chat_service.dto.Article;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class KnowledgeServiceClient {

    private final WebClient knowledgeWebClient; // ✅ Inyecta el bean específico

    public Mono<Article> getArticle(String articleNumber) {
        return knowledgeWebClient
                .get()
                .uri("/api/articles/{articleNumber}", articleNumber)
                .retrieve()
                .bodyToMono(Article.class);
    }

    public Flux<Article> searchArticles(String query) {
        return knowledgeWebClient
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/articles/search")
                        .queryParam("q", query)
                        .build())
                .retrieve()
                .bodyToFlux(Article.class);
    }

    public Flux<Article> getArticlesByTag(String tag) {
        return knowledgeWebClient
                .get()
                .uri("/api/articles/tag/{tag}", tag)
                .retrieve()
                .bodyToFlux(Article.class);
    }

    public Flux<Article> getArticlesByChapter(String chapter) {
        return knowledgeWebClient
                .get()
                .uri("/api/articles/chapter/{chapter}", chapter)
                .retrieve()
                .bodyToFlux(Article.class);
    }
}