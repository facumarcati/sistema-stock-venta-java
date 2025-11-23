package com.coderhouse.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coderhouse.dto.ComprobanteDTO;
import com.coderhouse.models.Comprobante;
import com.coderhouse.responses.ErrorResponse;
import com.coderhouse.services.ComprobanteService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/comprobantes")
@Tag(name = "Gestión de Comprobantes", description = "Endpoints para gestionar Comprobantes y generar ventas")
public class ComprobanteController {

	@Autowired
	private ComprobanteService svc;
	
	@Operation(summary = "Obtener la lista de todos los Comprobantes")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Lista de Comprobantes obtenida correctamente",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Comprobante.class))),
            @ApiResponse(responseCode = "500",
                    description = "Error interno de Servidor", content = @Content)
    })
    @GetMapping
    public ResponseEntity<List<Comprobante>> findAll() {
        try {
            return ResponseEntity.ok(svc.findAll());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
	
	@Operation(summary = "Obtener un Comprobante por su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Comprobante obtenido correctamente",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Comprobante.class))),
            @ApiResponse(responseCode = "404",
                    description = "Comprobante no encontrado",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500",
                    description = "Error interno de Servidor", content = @Content)
    })
    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id) {
        try {
            Comprobante comprobante = svc.findById(id);
            return ResponseEntity.ok(comprobante);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("Error 404", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
	
	@Operation(summary = "Crear un Comprobante")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201",
                    description = "Comprobante creado correctamente",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Comprobante.class))),
            @ApiResponse(responseCode = "409",
                    description = "Conflicto al crear el comprobante",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500",
                    description = "Error interno de Servidor", content = @Content)
    })
    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody ComprobanteDTO dto) {
		try {
	        Comprobante nuevo = svc.saveFromDTO(dto);
	        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
	    } catch (IllegalStateException e) {
	        return ResponseEntity.status(HttpStatus.CONFLICT)
	                .body(new ErrorResponse("Conflicto", e.getMessage()));
	    } catch (RuntimeException e) {
	        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	                .body(new ErrorResponse("Error", e.getMessage()));
	    } catch (Exception e) {
	        return ResponseEntity.internalServerError().build();
	    }
    }
	
	@Operation(summary = "Actualizar un Comprobante por su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Comprobante actualizado correctamente",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Comprobante.class))),
            @ApiResponse(responseCode = "404",
                    description = "Comprobante no encontrado",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500",
                    description = "Error interno de Servidor", content = @Content)
    })
	@PutMapping("/{id}")
	public ResponseEntity<?> update(@PathVariable Long id, @RequestBody ComprobanteDTO dto) {
		try {
	        Comprobante actualizado = svc.updateFromDTO(id, dto);
	        return ResponseEntity.ok(actualizado);
	    } catch (RuntimeException e) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                .body(new ErrorResponse("Error 404", e.getMessage()));
	    } catch (Exception e) {
	        return ResponseEntity.internalServerError().build();
	    }
	}
	
	@Operation(summary = "Eliminar un Comprobante por su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204",
                    description = "Comprobante eliminado correctamente"),
            @ApiResponse(responseCode = "404",
                    description = "Comprobante no encontrado",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500",
                    description = "Error interno de Servidor", content = @Content)
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            svc.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("Error 404", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}
