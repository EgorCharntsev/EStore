package ru.kpfu.itis.charntsev.semwork.api;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.kpfu.itis.charntsev.semwork.dto.ProductDto;

import java.util.Set;

@Api(tags = "Product | Продукт", value = "Product")
@RequestMapping("/api/product")
public interface ProductApi {
    @ApiOperation(value = "get product by id",
            httpMethod = "GET",
            produces = "application/json",
            response = ProductDto.class)
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "successfully get the product"),
    })
    ProductDto getById(@PathVariable Long id);

    @ApiOperation(value = "get products", httpMethod = "GET", produces = "application/json")
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "successfully get the products")
    })
    Set<ProductDto> getAll();

    @ApiOperation(value = "delete product by id",
            httpMethod = "DELETE",
            produces = "application/json",
            response = boolean.class)
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "successfully delete the product"),
    })
    boolean delete(@PathVariable("id") Long id);

    @ApiOperation(value = "save product", httpMethod = "POST", response = Long.class)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "successfully save the product"),
    })
    Long create(@RequestBody ProductDto productDto);

    @ApiOperation(value = "update product info",
            httpMethod = "PUT",
            produces = "application/json",
            response = ProductDto.class)
    @PutMapping
    @ResponseStatus(HttpStatus.OK)
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "successfully update information about product"),
    })
    ProductDto update(@RequestBody ProductDto productDto, Long id);

    @ApiOperation(value = "get product by author id",
            httpMethod = "GET",
            produces = "application/json",
            response = ProductDto.class)
    @GetMapping("/authors/{author-id}")
    @ResponseStatus(HttpStatus.OK)
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "successfully get the product"),
    })
    ProductDto getByAuthorId(@PathVariable("author-id") Long authorId);
}