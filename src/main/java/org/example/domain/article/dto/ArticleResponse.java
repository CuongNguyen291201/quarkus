package org.example.domain.article.dto;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class ArticleResponse {
    private Long id;
    private String title;
    private String content;
    private String author;
    private Instant createdAt;
    private Instant updatedAt;
}
