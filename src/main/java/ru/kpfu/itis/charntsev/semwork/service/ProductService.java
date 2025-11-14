package ru.kpfu.itis.charntsev.semwork.service;

import ru.kpfu.itis.charntsev.semwork.dto.ProductDto;

import java.util.Set;

public interface ProductService {
    ProductDto findById(Long id);
    Long save(ProductDto productDto);
    boolean delete(Long id);
    ProductDto update(ProductDto productDto, Long id);
    ProductDto findByTitle(String title);
    ProductDto findByOwnerId(Long id);
    Set<ProductDto> findAll();
}
