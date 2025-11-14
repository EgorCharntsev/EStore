package ru.kpfu.itis.charntsev.semwork.api;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.kpfu.itis.charntsev.semwork.dto.AdvertisementDto;

import java.util.Set;

@Api(tags = "Advertisement | Объявление", value = "Advertisement")
@RequestMapping("/api/advertisement")
public interface AdvertisementApi {

    @ApiOperation(
            value = "Get advertisement by id",
            httpMethod = "GET",
            produces = "application/json",
            response = AdvertisementDto.class)
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "successfully get the advertisement")
    })
    AdvertisementDto getById(@PathVariable Long id);

    @ApiOperation(value = "get advertisements", httpMethod = "GET", produces = "application/json")
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "successfully get the advertisements")
    })
    Set<AdvertisementDto> getAll();

    @ApiOperation(value = "Delete advertisement by id",
            httpMethod = "DELETE",
            produces = "application/json",
            response = boolean.class)
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "successfully delete the advertisement")
    })
    boolean delete(@PathVariable("id") Long id);

    @ApiOperation(value = "save advertisement", httpMethod = "POST", response = Long.class)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "successfully save the advertisement")
    })
    Long create(@RequestBody AdvertisementDto advertisementDto);

    @ApiOperation(value = "update advertisement info",
            httpMethod = "PUT",
            produces = "application/json",
            response = AdvertisementDto.class)
    @PutMapping
    @ResponseStatus(HttpStatus.OK)
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "successfully update information about advertisement")
    })
    AdvertisementDto update(@RequestBody AdvertisementDto advertisementDto, Long id);

    @ApiOperation(value = "get advertisement by author id",
            httpMethod = "GET",
            produces = "application/json",
            response = AdvertisementDto.class)
    @GetMapping("/authors/{author-id}")
    @ResponseStatus(HttpStatus.OK)
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "successfully get the advertisement"),
    })
    AdvertisementDto getByAuthorId(@PathVariable("author-id") Long authorId);
}