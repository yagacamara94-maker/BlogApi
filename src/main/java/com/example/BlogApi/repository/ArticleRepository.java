package com.example.BlogApi.repository;

import com.example.BlogApi.model.Article;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ArticleRepository extends JpaRepository<Article, Long>{


}
