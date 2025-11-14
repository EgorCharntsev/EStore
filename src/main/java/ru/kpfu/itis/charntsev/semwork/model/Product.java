package ru.kpfu.itis.charntsev.semwork.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "advertisements")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 40)
    private String title;
    private String description;
    @ManyToOne(fetch = FetchType.LAZY)
    private User owner;
}