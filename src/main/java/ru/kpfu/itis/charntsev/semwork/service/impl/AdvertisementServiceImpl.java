package ru.kpfu.itis.charntsev.semwork.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.kpfu.itis.charntsev.semwork.dto.AdvertisementDto;
import ru.kpfu.itis.charntsev.semwork.exception.notFound.AdvertisementNotFoundException;
import ru.kpfu.itis.charntsev.semwork.mapper.AdvertisementMapper;
import ru.kpfu.itis.charntsev.semwork.model.Advertisement;
import ru.kpfu.itis.charntsev.semwork.repository.AdvertisementRepository;
import ru.kpfu.itis.charntsev.semwork.service.AdvertisementService;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AdvertisementServiceImpl implements AdvertisementService {
    private final AdvertisementMapper advertisementMapper;
    private final AdvertisementRepository advertisementRepository;
    @Override
    public AdvertisementDto findById(Long id) {
        return advertisementMapper.toDto(advertisementRepository.findById(id).orElseThrow(() -> new AdvertisementNotFoundException()));
    }

    @Override
    public Long save(AdvertisementDto advertisementDto) {
        return advertisementRepository.save(advertisementMapper.toEntity(advertisementDto)).getId();
    }

    @Override
    public boolean delete(Long id) {
        advertisementRepository.deleteById(id);
        return false;
    }

    @Override
    public AdvertisementDto findByTitle(String title) {
        return advertisementMapper.toDto(advertisementRepository.findByTitle(title)
                .orElseThrow(() -> new AdvertisementNotFoundException()));
    }

    @Override
    public AdvertisementDto findByOwnerId(Long authorId) {
        return advertisementMapper.toDto(advertisementRepository
                .findByAuthor_Id(authorId).orElseThrow(() -> new AdvertisementNotFoundException()));
    }


    @Override
    public AdvertisementDto update(AdvertisementDto advertisementDto, Long id) {
        Advertisement advertisement = advertisementRepository.getReferenceById(id);
        return advertisementMapper.toDto(advertisementRepository.save(advertisementMapper.toEntity(advertisementDto)));
    }

    @Override
    public Set<AdvertisementDto> findAll() {
        List<Advertisement> advertisements = advertisementRepository.findAll();
        Set<AdvertisementDto> advertisementDtos = new HashSet<>();
        for(Advertisement advertisement: advertisements){
            advertisementDtos.add(advertisementMapper.toDto(advertisement));
        }
        return advertisementDtos;
    }

}
