package com.example.BlogApi.model;


import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;

@Entity
@EntityListeners(AuditingEntityListener.class)
public class Article {

    private @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    Long id;


    private String author;

    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @CreatedDate
    @Column(updatable = false)
    private Instant createdDate;

    @LastModifiedDate
    private Instant updatedDate;

    public Article(){}

    public Article(String author, String title, String content){
        this.author = author;
        this.title = title;
        this.content = content;
    }

    public Long getId(){return this.id;}

    public Instant getCreatedDate(){return this.createdDate;}

    public Instant getUpdatedDate(){return this.updatedDate;}
    public void setUpdatedDate(Instant updatedDate){this.updatedDate = updatedDate;}

    public  String getAuthor(){return  this.author;}
    public void setAuthor(String author){this.author = author;}

    public String getTitle(){return this.title;}
    public void setTitle(String title) {this.title = title;}

    public String getContent(){return this.content;}
    public void setContent(String content){this.content = content;}

}
