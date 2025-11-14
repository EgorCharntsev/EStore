package ru.kpfu.itis.charntsev.semwork.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Schema(description = "Форма входа")
public class SignInForm {
    @Schema(description = "Почта", example = "user@mail.ru")
    private String email;
    @Schema(description = "Пароль", example = "password")
    private String password;
}
