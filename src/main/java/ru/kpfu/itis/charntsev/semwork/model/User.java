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
@Table(name = "user_table")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 30)
    private String nickname;
    private String email;
    private String password;
    @OneToMany
    private Set<User> followers;
    @OneToMany
    private Set<User> following;
    @Enumerated(value = EnumType.STRING)
    private Role role;

    public enum Role{
        USER,
        ADMIN
    }
}