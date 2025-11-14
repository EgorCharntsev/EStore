package ru.kpfu.itis.charntsev.semwork.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;
import ru.kpfu.itis.charntsev.semwork.dto.CommentDto;
import ru.kpfu.itis.charntsev.semwork.model.Comment;

@Mapper(componentModel = "spring")
public interface CommentMapper {
    Comment toEntity(CommentDto commentDto);
    CommentDto toDto(Comment comment);
}

