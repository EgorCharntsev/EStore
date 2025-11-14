package ru.kpfu.itis.charntsev.semwork.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.kpfu.itis.charntsev.semwork.model.Comment;

import java.util.Optional;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    Optional<Comment> findByAuthor_Id(Long authorId);
}
