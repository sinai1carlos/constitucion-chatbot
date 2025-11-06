package com.constitucion.knowledge_service.controller;

import com.constitucion.knowledge_service.entity.Article;
import com.constitucion.knowledge_service.service.ArticleNotFoundException;
import com.constitucion.knowledge_service.service.ArticleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/articles")
@RequiredArgsConstructor
public class ArticleController {
    private final ArticleService articleService;

    @GetMapping("/{articleNumber}")
    public Mono<ResponseEntity<Article>> getArticle(@PathVariable String articleNumber) {  // ✅ AGREGAR NOMBRE
        return articleService.getArticleByNumber(articleNumber)
                .map(ResponseEntity::ok)
                .onErrorReturn(ArticleNotFoundException.class, ResponseEntity.notFound().build());
    }

    // GET /api/articles/search?q={query}
    @GetMapping("/search")
    public Flux<Article> searchArticles(@RequestParam String query) {  // ✅ AGREGAR NOMBRE
        return articleService.searchInContent(query);
    }

    // GET /api/articles/tag/{tagName}
    @GetMapping("/tag/{tagName}")
    public Flux<Article> getArticlesByTag(@PathVariable String tagName) {  // ✅ AGREGAR NOMBRE
        return articleService.getArticlesByTag(tagName);
    }

    // GET /api/articles/chapter/{chapterName}
    @GetMapping("/chapter/{chapterName}")
    public Flux<Article> getArticlesByChapter(@PathVariable String chapterName) {  // ✅ AGREGAR NOMBRE
        return articleService.getArticlesByChapter(chapterName);
    }

    // GET /api/articles
    @GetMapping
    public Flux<Article> getAllArticles() {
        return articleService.getAllArticles();
    }

    // POST /api/articles/initialize (solo para desarrollo)
    @PostMapping("/initialize")
    public Flux<Article> initializeData() {
        return articleService.initializeSampleData();
    }
}