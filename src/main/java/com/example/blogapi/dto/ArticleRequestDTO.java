package com.example.blogapi.dto;

import jakarta.validation.constraints.Size;

public record ArticleRequestDTO (

        @Size(min = 2, max = 100, message = "The author should have between 2-100 characters")
        String author,

        @Size(min = 2, max = 150, message = "The title should have more than 2-150 characters")
        String title,

        @Size(min = 10, message = "The article cannot have less than 10 characters")
        String content
)
{
}
