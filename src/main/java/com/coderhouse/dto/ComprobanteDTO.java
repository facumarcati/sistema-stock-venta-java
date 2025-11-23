package com.coderhouse.dto;

import java.time.LocalDateTime;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(name = "Comprobante", description = "DTO para representar un comprobante de venta")
public class ComprobanteDTO {

	@Schema(description = "ID del comprobante", example = "3")
    private Long id;

    @Schema(description = "Fecha del comprobante", example = "2025-11-20T14:30:00")
    private LocalDateTime fecha;

    @Schema(description = "Total del comprobante", example = "55999.99")
    private Double total;

    @Schema(description = "ID del cliente asociado", example = "1")
    private Long clienteId;

    @Schema(description = "Lista de detalles del comprobante")
    private List<DetalleComprobanteDTO> detalles;
}
