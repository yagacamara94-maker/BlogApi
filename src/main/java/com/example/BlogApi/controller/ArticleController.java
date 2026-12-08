package com.example.BlogApi.controller;


import com.example.BlogApi.DTO.ArticleRequestDTO;
import com.example.BlogApi.service.ArticleService;
import com.example.BlogApi.model.Article;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.deser.CreatorProperty;

import java.util.List;

@RestController
public class ArticleController {

    private final ArticleService service;

    public ArticleController(ArticleService service) {this.service = service;}

    @GetMapping("/Articles")
    List<Article> list(){
        return service.list();
    }

    @PostMapping("/Articles")
    @ResponseStatus(HttpStatus.CREATED)
    Article create(@RequestBody @Valid ArticleRequestDTO request){return service.create(request);}

    @PutMapping("/Articles/{id}")
    Article update(@PathVariable Long id,@RequestBody @Valid ArticleRequestDTO request){return service.update(id, request);}

    @GetMapping("/Articles/{id}")
    Article retrieve(@PathVariable Long id){return service.retrieve(id);}

    @DeleteMapping("/Articles/{id}")
    Article delete(@PathVariable Long id){
        Article article = service.retrieve(id);
        service.delete(id);
        return article;
    }
}
