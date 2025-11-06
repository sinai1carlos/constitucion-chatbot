package com.constitucion.knowledge_service.service;

import com.constitucion.knowledge_service.entity.Article;
import com.constitucion.knowledge_service.repository.ArticleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Arrays;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ArticleService {
    private final ArticleRepository articleRepository;

    // 1. Obtener artículo por número
    public Mono<Article> getArticleByNumber(String articleNumber){
        log.info("Buscando Articulo: {}",articleNumber);
        log.info("Articulo normalizado: {}",normalizeArticleNumber(articleNumber));
//        return articleRepository.findByArticleNumber(normalizeArticleNumber(articleNumber))
        return articleRepository.findByArticleNumber(normalizeArticleNumber(articleNumber))
                .switchIfEmpty(Mono.error(new ArticleNotFoundException("Articulo no encontrado:"+articleNumber)));
    }

    // 2. Buscar en contenido
    public Flux<Article> searchInContent(String searchTerm){
        log.info("Buscando en contenido: {}",searchTerm);
        String likeTerm="%"+searchTerm+"%";
        return articleRepository.findByContentContaining(likeTerm);
    }

    //3. Buscar por Tag
    public Flux<Article> getArticlesByTag(String tag){
        log.info("Buscando por tag: {}",tag);
        return articleRepository.findByTag(tag.toLowerCase());

    }

    //4. Buscar por capitulo
    public Flux<Article> getArticlesByChapter(String chapter){
        log.info("Buscando por Capitulo: {}",chapter);
        return articleRepository.findByChapter(chapter);
    }

    // 5. Obtener todos los artículos ordenados
    public Flux<Article> getAllArticles(){
        return articleRepository.findAllOrdered();
    }
    // 6. Normalizar número de artículo
    private String normalizeArticleNumber(String articleNumber) {
        return articleNumber.replaceAll("(?i)articulo", "Artículo")
                .replaceAll("(?i)art\\.?", "Artículo")
                .trim();
    }

    // 7. Cargar datos iniciales (para desarrollo)
    public Flux<Article> initializeSampleData() {
        log.info("Inicializando datos de ejemplo...");

        List<Article> sampleArticles = Arrays.asList(
                new Article("Artículo 1", "Defensa de la Persona",
                        "La defensa de la persona humana y el respeto de su dignidad son el fin supremo de la sociedad y del Estado.",
                        "Principios Fundamentales",
                        Arrays.asList("dignidad", "persona", "estado", "sociedad")),

                new Article("Artículo 2", "Derechos Fundamentales de la Persona",
                        "Toda persona tiene derecho a la vida, a su identidad, a su integridad moral, psíquica y física...",
                        "Derechos Fundamentales",
                        Arrays.asList("vida", "identidad", "integridad", "derechos")),

                new Article("Artículo 3", "Igualdad ante la Ley",
                        "La enumeración de los derechos establecidos en este capítulo no excluye los demás que la Constitución garantiza...",
                        "Derechos Fundamentales",
                        Arrays.asList("igualdad", "ley", "derechos", "constitución"))
        );

        return articleRepository.deleteAll()
                .thenMany(articleRepository.saveAll(sampleArticles));
    }
}


