package ru.kpfu.itis.charntsev.semwork.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.kpfu.itis.charntsev.semwork.model.Advertisement;

import java.util.Optional;

public interface AdvertisementRepository extends JpaRepository<Advertisement, Long> {
    Optional<Advertisement> findByAuthor_Id(Long authorId);
    Optional<Advertisement> findByTitle(String title);
    Optional<Advertisement> findByProduct_Id(Long productId);
}
