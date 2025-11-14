package ru.kpfu.itis.charntsev.semwork.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Schema(description = "Форма регистрации")
public class SignUpForm {
    @Schema(description = "Почта", example = "user@mail.ru")
    String email;
    @Schema(description = "Никнейм", example = "username")
    String nickname;
    @Schema(description = "Пароль", example = "password")
    String password;
}
