package com.example.blogapi.repository;

import com.example.blogapi.model.Article;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ArticleRepository extends JpaRepository<Article, Long>{


}
