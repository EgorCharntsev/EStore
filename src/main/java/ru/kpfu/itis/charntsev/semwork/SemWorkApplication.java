package ru.kpfu.itis.charntsev.semwork;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import ru.kpfu.itis.charntsev.semwork.dto.UserDto;
import ru.kpfu.itis.charntsev.semwork.service.impl.UserServiceImpl;

@SpringBootApplication
public class SemWorkApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(SemWorkApplication.class, args);
    }

}
