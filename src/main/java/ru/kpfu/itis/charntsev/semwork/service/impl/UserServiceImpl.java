package ru.kpfu.itis.charntsev.semwork.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.kpfu.itis.charntsev.semwork.dto.UserDto;
import ru.kpfu.itis.charntsev.semwork.exception.notFound.UserNotFoundException;
import ru.kpfu.itis.charntsev.semwork.mapper.UserMapper;
import ru.kpfu.itis.charntsev.semwork.model.User;
import ru.kpfu.itis.charntsev.semwork.repository.UserRepository;
import ru.kpfu.itis.charntsev.semwork.service.UserService;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserMapper userMapper;
    private final UserRepository userRepository;
    @Override
    public UserDto findByEmail(String email) {
        return userMapper.toDto(
                userRepository.findByEmail(email)
                        .orElseThrow(() -> new UserNotFoundException()));
    }

    @Override
    public UserDto findByNickname(String nickname) {
        return userMapper.toDto(
          userRepository.findByNickname(nickname)
                  .orElseThrow(() -> new UserNotFoundException())
        );
    }

    @Override
    public UserDto findById(Long id) {
        return userMapper.toDto(
                userRepository.findById(id)
                        .orElseThrow(() -> new UserNotFoundException())
        );
    }

    @Override
    public Long save(UserDto userDto) {
        return userRepository.save(userMapper.toEntity(userDto)).getId();
    }

    @Override
    public boolean delete(Long id) {
        userRepository.deleteById(id);
        return false;
    }

    @Override
    public UserDto update(UserDto userDto, Long id) {
        User user = userRepository.getReferenceById(id);
        return userMapper.toDto(userRepository.save(userMapper.toEntity(userDto)));
    }

    @Override
    public Set<UserDto> findAll() {
        List<User> userEntities = userRepository.findAll();
        Set<UserDto> userDtos = new HashSet<>();
        for(User user: userEntities){
            userDtos.add(userMapper.toDto(user));
        }
        return userDtos;
    }
}
