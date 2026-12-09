package com.example.BlogApi.controller;


import com.example.BlogApi.DTO.ArticleRequestDTO;
import com.example.BlogApi.DTO.ArticleResponseDTO;
import com.example.BlogApi.service.ArticleService;
import com.example.BlogApi.model.Article;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageConverters;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/articles")
public class ArticleController {

    private final ArticleService service;

    public ArticleController(ArticleService service) {this.service = service;}

    @GetMapping
    List<ArticleResponseDTO> list(){
        return service.list();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    ResponseEntity create(@RequestBody @Valid ArticleRequestDTO request){
        ArticleResponseDTO body = service.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                                                  .path("/{id}")
                                                  .buildAndExpand(body.id())
                                                  .toUri();

        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    ArticleResponseDTO update(@PathVariable Long id,@RequestBody @Valid ArticleRequestDTO request){return service.update(id, request);}

    @GetMapping("/{id}")
    ArticleResponseDTO retrieve(@PathVariable Long id){return service.retrieve(id);}

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void delete(@PathVariable Long id){
        service.delete(id);
    }
}
