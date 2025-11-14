package ru.kpfu.itis.charntsev.semwork.api;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.kpfu.itis.charntsev.semwork.dto.UserDto;

import java.util.Set;

@Api(tags = "User | Пользователь", value = "User")
@RequestMapping("/api/user")
public interface UserApi {
    @ApiOperation(value = "get user by id",
            httpMethod = "GET",
            produces = "application/json",
            response = UserDto.class)
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "successfully get the user")
    })
    UserDto getById(@PathVariable Long id);

    @ApiOperation(value = "get users", httpMethod = "GET", produces = "application/json")
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "successfully get the pictures")
    })
    Set<UserDto> getAll();

    @ApiOperation(value = "delete user by id",
            httpMethod = "DELETE",
            produces = "application/json",
            response = boolean.class)
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "successfully delete the picture")
    })
    boolean delete(@PathVariable("id") Long id);

    @ApiOperation(value = "save user", httpMethod = "POST", response = Long.class)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "successfully save the picture")
    })
    Long create(@RequestBody UserDto userDto);

    @ApiOperation(value = "update user info",
            httpMethod = "PUT",
            produces = "application/json",
            response = UserDto.class)
    @PutMapping
    @ResponseStatus(HttpStatus.OK)
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "successfully update information about user")
    })
    UserDto update(@RequestBody UserDto userDto, Long id);

}
