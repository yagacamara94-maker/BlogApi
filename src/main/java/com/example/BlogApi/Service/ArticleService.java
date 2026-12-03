package com.example.BlogApi.Service;

import com.example.BlogApi.model.Article;
import com.example.BlogApi.repository.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

@Service
public class ArticleService {

    private final ArticleRepository repository;

    public ArticleService(ArticleRepository repository) {this.repository = repository;}

    public Article newArticle(Article a){
        return repository.save(a);
    }

    public List<Article> listArticle(){
        return repository.findAll();
    }
    public Article retrieveArticle(Long id){
        return repository.findById(id)
                         .orElseThrow(() -> new RuntimeException("Article not found"));
    }
    public Article updateArticle(Long id, Article newArticle){
        Article obj = repository.findById(id)
                                .orElseThrow(() -> new RuntimeException("Article not found"));
        obj.setContent(newArticle.getContent());
        return repository.save(obj);
    }
    public void deleteArticle(Long id){
        repository.deleteById(id);
    }

}
