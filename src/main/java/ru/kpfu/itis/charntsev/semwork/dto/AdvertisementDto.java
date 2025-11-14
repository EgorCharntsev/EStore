package ru.kpfu.itis.charntsev.semwork.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Schema(description = "Объявление")
public class AdvertisementDto {
    @Schema(description = "ID объявления", example = "12")
    private Long id;
    @Schema(description = "Заголовок объявления", example = "Title")
    private String title;
    @Schema(description = "Описание объявления", example = "Standard desc")
    private String description;
    @Schema(description = "Цена товара", example = "999.0")
    private double price;
    @Schema(description = "Основной текст объявления")
    private String text;
    @Schema(description = "ID автора объявления", example = "12")
    private Long authorId;
}