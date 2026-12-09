package com.example.BlogApi.service;

import com.example.BlogApi.DTO.ArticleRequestDTO;
import com.example.BlogApi.DTO.ArticleResponseDTO;
import com.example.BlogApi.DTO.util.ArticleDTOMapper;
import com.example.BlogApi.exception.ArticleNotFoundException;
import com.example.BlogApi.model.Article;
import com.example.BlogApi.repository.ArticleRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ArticleService {

    private final ArticleRepository repository;
    private final ArticleDTOMapper mapper;

    public ArticleService(ArticleRepository repository, ArticleDTOMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public ArticleResponseDTO create(ArticleRequestDTO request){
        Article article = new Article(request.author(), request.title(), request.content());
        repository.save(article);
        return mapper.toDTOResponse(article);
    }

    public List<ArticleResponseDTO> list(Pageable pageable){
        return repository.findAll(pageable).stream().map(mapper::toDTOResponse).collect(Collectors.toList());
    }

    public ArticleResponseDTO retrieve(Long id){
        return mapper.toDTOResponse(repository.findById(id)
                                    .orElseThrow(
                                    () -> new ArticleNotFoundException(String.format("Article id: %d not found", id))));
    }

    public ArticleResponseDTO update(Long id, ArticleRequestDTO request){
        Article article = repository.findById(id)
                                    .orElseThrow(
                                    () -> new ArticleNotFoundException(String.format("Article id: %d not found", id)));

        article.setAuthor(request.author());
        article.setTitle(request.title());
        article.setContent(request.content());

        return mapper.toDTOResponse(repository.save(article));
    }
    public void delete(Long id){
        if(!repository.existsById(id)){
            throw new ArticleNotFoundException(String.format("Article id: %d not found", id));
        }
        repository.deleteById(id);
    }

}
