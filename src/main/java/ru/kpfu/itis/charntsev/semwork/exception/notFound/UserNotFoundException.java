package ru.kpfu.itis.charntsev.semwork.exception.notFound;

public class UserNotFoundException extends NotFoundException {
    public UserNotFoundException() {
        super("User not found =(");
    }
}