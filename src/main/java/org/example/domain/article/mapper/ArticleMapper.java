package org.example.domain.article.mapper;

import org.example.domain.article.dto.ArticleCreateDTO;
import org.example.domain.article.dto.ArticleResponse;
import org.example.domain.article.entity.Article;

public class ArticleMapper {

    public static Article toEntity(ArticleCreateDTO request) {
        return Article.builder()
                .title(request.getTitle())
                .content(request.getContent())
                .author(request.getAuthor())
                .build();
    }

    public static ArticleResponse toResponse(Article entity) {
        return ArticleResponse.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .content(entity.getContent())
                .author(entity.getAuthor())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
