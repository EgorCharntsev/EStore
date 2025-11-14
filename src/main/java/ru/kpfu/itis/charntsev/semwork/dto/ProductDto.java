package ru.kpfu.itis.charntsev.semwork.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Schema(description = "Товар")
public class ProductDto {
    @Schema(description = "ID товара", example = "12")
    private Long id;
    @Schema(description = "Название товара", example = "Title")
    private String title;
    @Schema(description = "Описание товара", example = "Standard desc")
    private String description;
    @Schema(description = "ID владельца", example = "12")
    private Long authorId;
}