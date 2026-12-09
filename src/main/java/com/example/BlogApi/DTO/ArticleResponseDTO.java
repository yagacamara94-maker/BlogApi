package com.example.BlogApi.DTO;

import java.time.Instant;

public record ArticleResponseDTO (Long id,
                                  String author,
                                  String title,
                                  String content,
                                  Instant createdDate,
                                  Instant updatedDate){ }
