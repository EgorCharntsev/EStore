package ru.kpfu.itis.charntsev.semwork.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Комментарий")
public class CommentDto {
    @Schema(description = "ID комментария")
    private Long id;
    @Schema(description = "Текст комментария")
    private String text;
    @Schema(description = "ID автора комментария")
    private Long authorId;
}
