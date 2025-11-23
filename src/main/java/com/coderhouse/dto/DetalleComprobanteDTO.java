package com.coderhouse.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(name = "DetalleComprobante", description = "DTO para representar el detalle de un comprobante")
public class DetalleComprobanteDTO {

	@Schema(description = "Cantidad del producto", example = "1")
    private Integer cantidad;

    @Schema(description = "Producto asociado a la línea")
    private ProductoIdDTO producto;
}
