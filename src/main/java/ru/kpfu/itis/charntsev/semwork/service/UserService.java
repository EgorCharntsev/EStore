package ru.kpfu.itis.charntsev.semwork.service;

import ru.kpfu.itis.charntsev.semwork.dto.UserDto;

import java.util.Set;

public interface UserService {
    UserDto findByEmail(String email);
    UserDto findByNickname(String nickname);
    UserDto findById(Long id);
    Long save(UserDto userDto);
    boolean delete(Long id);
    UserDto update(UserDto userDto, Long id);
    Set<UserDto> findAll();
}
