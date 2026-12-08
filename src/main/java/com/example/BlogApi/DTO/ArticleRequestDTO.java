package com.example.BlogApi.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ArticleRequestDTO (

        @NotBlank(message = "The author cannot be empty")
        @Size(min = 2, max = 100, message = "The author should have between 2-100 characters")
        String author,

        @NotBlank(message = "The title cannot be empty")
        @Size(min = 2, max = 150, message = "The title should have more than 2-150 characters")
        String title,

        @NotBlank(message = "The article cannot be empty")
        @Size(min = 10, message = "The article cannot have less than 10 characters")
        String content
)
{
}
