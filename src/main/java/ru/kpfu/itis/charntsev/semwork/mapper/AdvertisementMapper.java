package ru.kpfu.itis.charntsev.semwork.mapper;

import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;
import ru.kpfu.itis.charntsev.semwork.dto.AdvertisementDto;
import ru.kpfu.itis.charntsev.semwork.model.Advertisement;

@Mapper(componentModel = "spring")
public interface AdvertisementMapper {
    AdvertisementDto toDto(Advertisement advertisement);
    Advertisement toEntity(AdvertisementDto advertisementDto);
}
