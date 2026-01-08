package org.example.domain.article.service;


import org.example.domain.article.dto.ArticleCreateDTO;
import org.example.domain.article.dto.ArticleResponse;
import org.example.domain.article.dto.ArticleUpdateDTO;

import java.util.List;

public interface IArticleService {

    ArticleResponse create(ArticleCreateDTO request);

    ArticleResponse getById(Long id);

    List<ArticleResponse> list();

    ArticleResponse update(Long id, ArticleUpdateDTO request);

    void delete(Long id);
}
