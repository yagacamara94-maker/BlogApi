package com.example.BlogApi.DTO.util;

import com.example.BlogApi.DTO.ArticleResponseDTO;
import com.example.BlogApi.model.Article;
import org.springframework.stereotype.Component;

@Component
public class ArticleDTOMapper {

    public ArticleResponseDTO toDTOResponse(Article article){
        ArticleResponseDTO response = new ArticleResponseDTO(
                article.getId(),
                article.getAuthor(),
                article.getTitle(),
                article.getContent(),
                article.getCreatedDate(),
                article.getUpdatedDate());

        return response;
    }
}

