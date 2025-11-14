package ru.kpfu.itis.charntsev.semwork.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import ru.kpfu.itis.charntsev.semwork.api.AdvertisementApi;
import ru.kpfu.itis.charntsev.semwork.dto.AdvertisementDto;
import ru.kpfu.itis.charntsev.semwork.service.AdvertisementService;

import java.util.Set;

@Controller
@RequiredArgsConstructor
public class AdvertisementController implements AdvertisementApi {

    private final AdvertisementService service;

    @Override
    public AdvertisementDto getById(Long id) {
        return service.findById(id);
    }

    @Override
    public Set<AdvertisementDto> getAll() {
        return service.findAll();
    }

    @Override
    public boolean delete(Long id) {
        return service.delete(id);
    }

    @Override
    public Long create(AdvertisementDto advertisementDto) {
        return service.save(advertisementDto);
    }

    @Override
    public AdvertisementDto update(AdvertisementDto advertisementDto, Long id) {
        return service.update(advertisementDto, id);
    }

    @Override
    public AdvertisementDto getByAuthorId(Long authorId) {
        return service.findByOwnerId(authorId);
    }
}