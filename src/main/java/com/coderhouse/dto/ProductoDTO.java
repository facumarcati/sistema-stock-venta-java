package com.coderhouse.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(name = "Producto", description = "DTO para representar un producto")
public class ProductoDTO {

	@Schema(description = "ID del producto", example = "10")
    private Long productoid;
}
