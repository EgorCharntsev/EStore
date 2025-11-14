package ru.kpfu.itis.charntsev.semwork.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.kpfu.itis.charntsev.semwork.dto.CommentDto;
import ru.kpfu.itis.charntsev.semwork.exception.notFound.CommentNotFoundException;
import ru.kpfu.itis.charntsev.semwork.mapper.CommentMapper;
import ru.kpfu.itis.charntsev.semwork.model.Comment;
import ru.kpfu.itis.charntsev.semwork.repository.CommentRepository;
import ru.kpfu.itis.charntsev.semwork.service.CommentService;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {
    private final CommentRepository commentRepository;
    private final CommentMapper commentMapper;
    @Override
    public CommentDto findById(Long id) {
        return commentMapper.toDto(commentRepository.findById(id).orElseThrow(() -> new CommentNotFoundException()));
    }

    @Override
    public Long save(CommentDto commentDto) {
        return commentRepository.save(commentMapper.toEntity(commentDto)).getId();
    }

    @Override
    public boolean delete(Long id) {
        commentRepository.deleteById(id);
        return false;
    }

    @Override
    public CommentDto findByAuthorId(Long authorId) {
        return commentMapper.toDto(commentRepository.findByAuthor_Id(authorId)
                .orElseThrow(() -> new CommentNotFoundException()));
    }

    @Override
    public CommentDto update(CommentDto commentDto, Long id) {
        Comment comment = commentRepository.getReferenceById(id);
        return commentMapper.toDto(commentRepository.save(commentMapper.toEntity(commentDto)));
    }

    @Override
    public Set<CommentDto> findAll() {
        List<Comment> commentEntities = commentRepository.findAll();
        Set<CommentDto> commentDtos = new HashSet<>();
        for(Comment comment: commentEntities){
            commentDtos.add(commentMapper.toDto(comment));
        }
        return commentDtos;
    }
}
