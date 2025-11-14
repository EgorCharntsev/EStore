package ru.kpfu.itis.charntsev.semwork.exception.notFound;

public class CommentNotFoundException extends NotFoundException {
    public CommentNotFoundException() {
        super("Comment not found =(");
    }
}