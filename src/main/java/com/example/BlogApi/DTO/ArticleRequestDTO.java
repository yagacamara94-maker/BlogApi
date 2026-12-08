package com.example.BlogApi.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ArticleRequestDTO (

        @NotBlank(message = "The author cannot be empty")
        @Size(min = 10, message = "The author cannot have less than 10 characters")
        String author,

        @NotBlank(message = "The title cannot be empty")
        @Size(min = 10, message = "The title cannot have less than 10 characters")
        String title,

        @NotBlank(message = "The article cannot be empty")
        @Size(min = 10, message = "The title cannot have less than 10 characters")
        String content
)
{
}
