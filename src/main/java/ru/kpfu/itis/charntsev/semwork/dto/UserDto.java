package ru.kpfu.itis.charntsev.semwork.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Schema(description = "Пользователь")
public class UserDto {
    @Schema(description = "Идентификатор пользователя", example = "12")
    private Long id;
    @Schema(description = "Никнейм", example = "username")
    private String nickname;
    @Schema(description = "Почта", example = "user@mail.ru")
    private String email;
}
