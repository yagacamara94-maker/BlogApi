package com.example.BlogApi.repository;

import com.example.BlogApi.model.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.ListCrudRepository;


public interface ArticleRepository extends JpaRepository<Article, Long>{


}
