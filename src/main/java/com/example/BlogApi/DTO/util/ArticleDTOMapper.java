package com.example.BlogApi.DTO.util;

import com.example.BlogApi.DTO.ArticleResponseDTO;
import com.example.BlogApi.model.Article;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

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
    public List<ArticleResponseDTO> toDTOResponseList(List<Article> articleList){

        List<ArticleResponseDTO> list = articleList
                                        .stream()
                                        .map(this::toDTOResponse)
                                        .collect(Collectors.toList());

        return list;
    }
}

