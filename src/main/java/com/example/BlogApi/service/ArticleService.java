package com.example.BlogApi.service;

import com.example.BlogApi.DTO.ArticleRequestDTO;
import com.example.BlogApi.exception.ArticleNotFoundException;
import com.example.BlogApi.model.Article;
import com.example.BlogApi.repository.ArticleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArticleService {

    private final ArticleRepository repository;

    public ArticleService(ArticleRepository repository) {this.repository = repository;}

    public Article create(ArticleRequestDTO request){
        Article article = new Article(request.author(), request.title(), request.content());
        repository.save(article);
        return article;
    }

    public List<Article> list(){
        return repository.findAll();
    }
    public Article retrieve(Long id){
        return repository.findById(id)
                         .orElseThrow(
                         () -> new ArticleNotFoundException(String.format("Article id: %d not found", id)));
    }
    public Article update(Long id, ArticleRequestDTO request){
        Article article = repository.findById(id)
                                    .orElseThrow(
                                    () -> new ArticleNotFoundException(String.format("Article id: %d not found", id)));

        article.setAuthor(request.author());
        article.setTitle(request.title());
        article.setContent(request.content());
        return repository.save(article);
    }
    public void delete(Long id){
        repository.deleteById(id);
    }

}
