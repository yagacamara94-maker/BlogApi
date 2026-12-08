package com.example.BlogApi.model;


import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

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
    private Date createdDate;

    Article(){}

    public Article(String author, String title, String content){
        this.author = author;
        this.title = title;
        this.content = content;
    }

    public Long getId(){return this.id;}

    public Date getCreatedDate(){return this.createdDate;}

    public  String getAuthor(){return  this.author;}
    public void setAuthor(String author){this.author = author;}

    public String getTitle(){return this.title;}
    public void setTitle(String title) {this.title = title;}

    public String getContent(){return this.content;}
    public void setContent(String content){this.content = content;}

}
