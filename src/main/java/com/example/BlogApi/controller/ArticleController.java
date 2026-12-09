package com.example.BlogApi.controller;


import com.example.BlogApi.DTO.ArticleRequestDTO;
import com.example.BlogApi.DTO.ArticleResponseDTO;
import com.example.BlogApi.service.ArticleService;
import com.example.BlogApi.model.Article;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ArticleController {

    private final ArticleService service;

    public ArticleController(ArticleService service) {this.service = service;}

    @GetMapping("/Articles")
    List<ArticleResponseDTO> list(){
        return service.list();
    }

    @PostMapping("/Articles")
    @ResponseStatus(HttpStatus.CREATED)
    ArticleResponseDTO create(@RequestBody @Valid ArticleRequestDTO request){return service.create(request);}

    @PutMapping("/Articles/{id}")
    ArticleResponseDTO update(@PathVariable Long id,@RequestBody @Valid ArticleRequestDTO request){return service.update(id, request);}

    @GetMapping("/Articles/{id}")
    ArticleResponseDTO retrieve(@PathVariable Long id){return service.retrieve(id);}

    @DeleteMapping("/Articles/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void delete(@PathVariable Long id){
        service.delete(id);
    }
}
