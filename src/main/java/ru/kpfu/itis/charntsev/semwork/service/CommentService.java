package ru.kpfu.itis.charntsev.semwork.service;

import ru.kpfu.itis.charntsev.semwork.dto.CommentDto;

import java.util.Set;

public interface CommentService {
    CommentDto findById(Long id);
    Long save(CommentDto commentDto);
    boolean delete(Long id);
    CommentDto update(CommentDto commentDto, Long id);
    CommentDto findByAuthorId(Long authorId);
    Set<CommentDto> findAll();

}
