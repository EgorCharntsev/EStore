package ru.kpfu.itis.charntsev.semwork.service;

import ru.kpfu.itis.charntsev.semwork.dto.AdvertisementDto;

import java.util.Set;

public interface AdvertisementService {
    AdvertisementDto findById(Long id);
    Long save(AdvertisementDto advertisementDto);
    boolean delete(Long id);
    AdvertisementDto update(AdvertisementDto advertisementDto, Long id);
    AdvertisementDto findByTitle(String title);
    AdvertisementDto findByOwnerId(Long id);
    Set<AdvertisementDto> findAll();
}
