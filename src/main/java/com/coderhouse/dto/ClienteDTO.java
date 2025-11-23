package com.coderhouse.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(name = "Cliente", description = "DTO para representar un cliente")
public class ClienteDTO {

	@Schema(description = "ID del cliente", example = "1")
    private Long id;

	@Schema(description = "DNI del cliente", example = "40123456")
    private String dni;
	
    @Schema(description = "Nombre del cliente", example = "Juan")
    private String nombre;

    @Schema(description = "Apellido del cliente", example = "Pérez")
    private String apellido;

    @Schema(description = "Email del cliente", example = "juanperez@gmail.com")
    private String email;
}
