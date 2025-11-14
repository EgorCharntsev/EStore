package ru.kpfu.itis.charntsev.semwork.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;
import ru.kpfu.itis.charntsev.semwork.dto.SignUpForm;
import ru.kpfu.itis.charntsev.semwork.dto.UserDto;
import ru.kpfu.itis.charntsev.semwork.model.User;


@Mapper(componentModel = "spring")
public interface UserMapper {
    User toEntity(UserDto userDto);

    UserDto toDto(User userEntity);

    UserDto fromFormToDto(SignUpForm signUpForm);
}