package com.example.BlogApi.Controller;


import com.example.BlogApi.Service.ArticleService;
import com.example.BlogApi.model.Article;
import com.example.BlogApi.repository.ArticleRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class ArticleController {

    private final ArticleService service;

    public ArticleController(ArticleService service) {this.service = service;}

    @GetMapping("/Articles")
    List<Article> list(){
        return service.listArticle();
    }
    @PostMapping("/Article")
    Article create(@RequestBody Article newArticle){return service.newArticle(newArticle);}

    @PutMapping("/Articles/{id}")
    Article update(@PathVariable Long id,@RequestBody Article newArticle){return service.updateArticle(id, newArticle);}

    @GetMapping("/Articles/{id}")
    Article retrieve(@PathVariable Long id){return service.retrieveArticle(id);}

    @DeleteMapping("/Articles/{id}")
    void delete(@PathVariable Long id){
        service.deleteArticle(id);
    }
}
