package ru.kpfu.itis.charntsev.semwork.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.kpfu.itis.charntsev.semwork.dto.ProductDto;
import ru.kpfu.itis.charntsev.semwork.exception.notFound.ProductNotFoundException;
import ru.kpfu.itis.charntsev.semwork.mapper.ProductMapper;
import ru.kpfu.itis.charntsev.semwork.model.Product;
import ru.kpfu.itis.charntsev.semwork.repository.ProductRepository;
import ru.kpfu.itis.charntsev.semwork.service.ProductService;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    @Override
    public ProductDto findById(Long id) {
        return productMapper.toDto(productRepository.findById(id).orElseThrow(() -> new ProductNotFoundException()));
    }

    @Override
    public Long save(ProductDto productDto) {
        return productRepository.save(productMapper.toEntity(productDto)).getId();
    }

    @Override
    public boolean delete(Long id) {
        productRepository.deleteById(id);
        return false;
    }

    @Override
    public ProductDto findByTitle(String title) {
        return productMapper.toDto(productRepository
                .findByTitle(title).orElseThrow(() -> new ProductNotFoundException()));
    }

    @Override
    public ProductDto findByOwnerId(Long auhtorId) {
        return productMapper.toDto(productRepository
                .findByOwner_Id(auhtorId).orElseThrow(() -> new ProductNotFoundException()));
    }

    @Override
    public ProductDto update(ProductDto productDto, Long id) {
        Product product = productRepository.getReferenceById(id);
        return productMapper.toDto(productRepository.save(productMapper.toEntity(productDto)));
    }

    @Override
    public Set<ProductDto> findAll() {
        List<Product> productEntities = productRepository.findAll();
        Set<ProductDto> productDtos = new HashSet<>();
        for(Product product: productEntities){
            productDtos.add(productMapper.toDto(product));
        }
        return productDtos;
    }

}
