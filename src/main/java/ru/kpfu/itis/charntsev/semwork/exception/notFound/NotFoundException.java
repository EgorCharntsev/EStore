package ru.kpfu.itis.charntsev.semwork.exception.notFound;

import org.springframework.http.HttpStatus;
import ru.kpfu.itis.charntsev.semwork.exception.ServiceException;

public class NotFoundException extends ServiceException {
    public NotFoundException(String message){
        super(message, HttpStatus.NOT_FOUND);
    }
}
