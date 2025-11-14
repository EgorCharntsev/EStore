package ru.kpfu.itis.charntsev.semwork.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Schema(description = "Лайк")
public class LikeDto {
    @Schema(description = "ID лайка", example = "12")
    private Long id;
    @Schema(description = "ID поставившего лайк")
    private Long authorId;
}
