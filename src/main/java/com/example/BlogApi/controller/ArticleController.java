package com.example.BlogApi.controller;


import com.example.BlogApi.DTO.ArticleRequestDTO;
import com.example.BlogApi.DTO.ArticleResponseDTO;
import com.example.BlogApi.service.ArticleService;
import jakarta.validation.Valid;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    List<ArticleResponseDTO> list(@RequestParam(defaultValue = "0") int page,
                                  @RequestParam(defaultValue = "10") int size,
                                  @RequestParam(defaultValue = "createdDate") String sortBy,
                                  @RequestParam(defaultValue = "false") boolean ascending){

        Sort sort = ascending ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return service.list(pageable);
    }

    @PostMapping
    ResponseEntity create(@RequestBody @Valid ArticleRequestDTO request){
        ArticleResponseDTO response = service.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                                                  .path("/{id}")
                                                  .buildAndExpand(response.id())
                                                  .toUri();

        return ResponseEntity.created(location).body(response);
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
