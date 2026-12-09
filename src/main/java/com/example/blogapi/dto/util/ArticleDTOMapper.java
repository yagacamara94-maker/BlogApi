package com.example.blogapi.dto.util;

import com.example.blogapi.dto.ArticleResponseDTO;
import com.example.blogapi.model.Article;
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

