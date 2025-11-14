package ru.kpfu.itis.charntsev.semwork.exception.notFound;

public class ProductNotFoundException extends NotFoundException{
    public ProductNotFoundException() {
        super("not found");
    }
}
