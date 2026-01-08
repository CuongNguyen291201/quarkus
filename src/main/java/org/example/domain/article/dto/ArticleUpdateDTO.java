package org.example.domain.article.dto;

import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ArticleUpdateDTO {
    @Size(max = 255)
    private String title;

    private String content;
}
