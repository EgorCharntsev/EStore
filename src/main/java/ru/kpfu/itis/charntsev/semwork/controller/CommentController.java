package ru.kpfu.itis.charntsev.semwork.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;
import ru.kpfu.itis.charntsev.semwork.api.CommentApi;
import ru.kpfu.itis.charntsev.semwork.dto.CommentDto;
import ru.kpfu.itis.charntsev.semwork.service.CommentService;

import java.util.Set;


@RestController
@RequiredArgsConstructor
public class CommentController implements CommentApi {
    private final CommentService service;

    @Override
    public CommentDto getById(Long id) {
        return service.findById(id);
    }

    @Override
    public Set<CommentDto> getAll() {
        return service.findAll();
    }

    @Override
    public boolean delete(Long id) {
        return service.delete(id);
    }

    @Override
    public Long create(CommentDto commentDto) {
       return service.save(commentDto);
    }

    @Override
    public CommentDto update(CommentDto commentDto, Long id) {
        return service.update(commentDto, id);
    }

    @Override
    public CommentDto getByAuthorId(Long authorId) {
        return service.findByAuthorId(authorId);
    }
}
