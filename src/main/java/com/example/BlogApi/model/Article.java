package com.example.BlogApi.model;


import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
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

    @DateTimeFormat(pattern = "dd-MM-yyyy")
    @JsonFormat(pattern = "dd/MM/yyyy")
    @CreatedDate
    @Column(updatable = false)
    private Date createdDate;

    private String content;

    Article(){}

    Article(String content){
        this.content = content;
    }

    public Long getId(){return this.id;}
    public Date getCreatedDate(){return this.createdDate;}

    public String getContent(){return this.content;}
    public void setContent(String content){this.content = content;}

}
