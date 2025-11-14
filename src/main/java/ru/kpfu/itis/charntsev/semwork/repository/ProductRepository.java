package ru.kpfu.itis.charntsev.semwork.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.kpfu.itis.charntsev.semwork.model.Product;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findByTitle(String title);
    Optional<Product> findByOwner_Id(Long ownerId);
}
