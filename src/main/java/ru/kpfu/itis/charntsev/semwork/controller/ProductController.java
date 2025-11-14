package ru.kpfu.itis.charntsev.semwork.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;
import ru.kpfu.itis.charntsev.semwork.api.ProductApi;
import ru.kpfu.itis.charntsev.semwork.dto.ProductDto;
import ru.kpfu.itis.charntsev.semwork.service.ProductService;

import java.util.Set;

@RestController
@RequiredArgsConstructor
public class ProductController implements ProductApi {
    private final ProductService service;

    @Override
    public ProductDto getById(Long id) {
        return service.findById(id);
    }

    @Override
    public Set<ProductDto> getAll() {
       return service.findAll();
    }

    @Override
    public boolean delete(Long id) {
        return service.delete(id);
    }

    @Override
    public Long create(ProductDto productDto) {
        return service.save(productDto);
    }

    @Override
    public ProductDto update(ProductDto productDto, Long id) {
        return service.update(productDto, id);
    }

    @Override
    public ProductDto getByAuthorId(Long auhtorId) {
        return service.findByOwnerId(auhtorId);
    }
}
