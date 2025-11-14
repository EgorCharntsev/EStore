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
public class Advertisement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 40)
    private String title;
    private String description;
    private double price;
    private String text;
    @ManyToOne(fetch = FetchType.LAZY)
    private User author;
    @OneToOne
    Product product;
    @OneToMany
    private Set<Comment> comments;
}