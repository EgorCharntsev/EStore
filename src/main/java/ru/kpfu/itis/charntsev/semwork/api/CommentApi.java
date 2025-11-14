package ru.kpfu.itis.charntsev.semwork.api;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.kpfu.itis.charntsev.semwork.dto.CommentDto;

import java.util.Set;

@Api(tags = "Comment | Комментарий", value = "Comment")
@RequestMapping("/api/comment")
public interface CommentApi {
    @ApiOperation(value = "get comment by id",
            httpMethod = "GET",
            produces = "application/json",
            response = CommentDto.class)
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "successfully get the comment", response = Long.class),
    })
    CommentDto getById(@PathVariable Long id);

    @ApiOperation(value = "get comments", httpMethod = "GET", produces = "application/json")
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "successfully get the comments")
    })
    Set<CommentDto> getAll();

    @ApiOperation(value = "delete comment by id",
            httpMethod = "DELETE",
            produces = "application/json",
            response = boolean.class)
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "successfully delete the comment"),
    })
    boolean delete(@PathVariable("id") Long id);

    @ApiOperation(value = "save comment", httpMethod = "POST", response = Long.class)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "successfully save the comment", response = Long.class),
    })
    Long create(@RequestBody CommentDto commentDto);

    @ApiOperation(value = "update user info",
            httpMethod = "PUT",
            produces = "application/json",
            response = CommentDto.class)
    @PutMapping
    @ResponseStatus(HttpStatus.OK)
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "successfully update information about comment", response = Long.class),
    })
    CommentDto update(@RequestBody CommentDto commentDto, Long id);

    @ApiOperation(value = "get comment by author id",
            httpMethod = "GET",
            produces = "application/json",
            response = CommentDto.class)
    @GetMapping("/authors/{author-id}")
    @ResponseStatus(HttpStatus.OK)
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "successfully get the comment"),
    })
    CommentDto getByAuthorId(@PathVariable("author-id") Long authorId);
}