package ru.kpfu.itis.charntsev.semwork.mapper;

import org.mapstruct.Mapper;
import ru.kpfu.itis.charntsev.semwork.dto.ProductDto;
import ru.kpfu.itis.charntsev.semwork.model.Product;

@Mapper(componentModel = "spring")
public interface ProductMapper{
    ProductDto toDto(Product product);
    Product toEntity(ProductDto productDto);
}
