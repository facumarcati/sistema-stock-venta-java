package com.coderhouse.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(name = "ProductoId", description = "DTO para enviar solo el ID del producto")
public class ProductoIdDTO {

    @Schema(description = "ID del producto", example = "1")
    private Long productoid;
}
