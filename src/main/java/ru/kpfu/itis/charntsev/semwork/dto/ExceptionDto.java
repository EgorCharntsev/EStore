package ru.kpfu.itis.charntsev.semwork.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Исключения")
public class ExceptionDto {
    @Schema(description = "Сообщение об ошибке", example = "Пользователь не найден")
    private String message;
    @Schema(description = "Код ошибки", example = "404")
    private int status;
}
