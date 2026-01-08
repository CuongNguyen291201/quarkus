package org.example.domain.article.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.example.domain.article.entity.Article;

@ApplicationScoped
public class ArticleRepository implements PanacheRepository<Article> {

}
