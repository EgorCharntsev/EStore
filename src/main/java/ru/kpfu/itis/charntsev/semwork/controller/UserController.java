package ru.kpfu.itis.charntsev.semwork.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;
import ru.kpfu.itis.charntsev.semwork.api.UserApi;
import ru.kpfu.itis.charntsev.semwork.dto.UserDto;
import ru.kpfu.itis.charntsev.semwork.service.UserService;

import java.util.Set;

@RestController
@RequiredArgsConstructor
public class UserController implements UserApi {
    private final UserService service;

    @Override
    public UserDto getById(Long id) {
        return service.findById(id);
    }

    @Override
    public Set<UserDto> getAll() {
        return service.findAll();
    }

    @Override
    public boolean delete(Long id) {
        return service.delete(id);
    }

    @Override
    public Long create(UserDto userDto) {
        return service.save(userDto);
    }

    @Override
    public UserDto update(UserDto userDto, Long id) {
        return service.update(userDto, id);
    }
}
