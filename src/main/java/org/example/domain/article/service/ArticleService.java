package org.example.domain.article.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.domain.article.dto.ArticleCreateDTO;
import org.example.domain.article.dto.ArticleResponse;
import org.example.domain.article.dto.ArticleUpdateDTO;
import org.example.domain.article.entity.Article;
import org.example.domain.article.mapper.ArticleMapper;
import org.example.domain.article.repository.ArticleRepository;

import java.time.Instant;
import java.util.List;

@ApplicationScoped
@RequiredArgsConstructor
public class ArticleService implements IArticleService {

    private final ArticleRepository repository;

    @Override
    @Transactional
    public ArticleResponse create(ArticleCreateDTO request) {

        // Business validation (future: role-based, quota, etc.)
        Article article = ArticleMapper.toEntity(request);

        article.setCreatedAt(Instant.now());

        repository.persist(article);

        return ArticleMapper.toResponse(article);
    }

    @Override
    public ArticleResponse getById(Long id) {
        Article article = repository.findByIdOptional(id)
                .orElseThrow(() -> new IllegalArgumentException("Article not found"));

        return ArticleMapper.toResponse(article);
    }

    @Override
    public List<ArticleResponse> list() {
        return repository.listAll()
                .stream()
                .map(ArticleMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public ArticleResponse update(Long id, ArticleUpdateDTO request) {

        Article article = repository.findByIdOptional(id)
                .orElseThrow(() -> new IllegalArgumentException("Article not found"));

        // PATCH semantics
        if (request.getTitle() != null) {
            article.setTitle(request.getTitle());
        }

        if (request.getContent() != null) {
            article.setContent(request.getContent());
        }

        article.setUpdatedAt(Instant.now());

        return ArticleMapper.toResponse(article);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!repository.deleteById(id)) {
            throw new IllegalArgumentException("Article not found");
        }
    }
}