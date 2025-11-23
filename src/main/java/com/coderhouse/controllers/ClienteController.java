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

import com.coderhouse.models.Cliente;
import com.coderhouse.responses.ErrorResponse;
import com.coderhouse.services.ClienteService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/clientes")
@Tag(name = "Gestión de Clientes", description = "Endpoints para gestionar Clientes")
public class ClienteController {

	@Autowired
	private ClienteService svc;
	
	@Operation(summary = "Obtener la lista de todos los Clientes")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Lista de Clientes obtenida correctamente",
                    content = {@Content(mediaType = "application/json", schema = @Schema(implementation = Cliente.class))}),
            @ApiResponse(responseCode = "500",
                    description = "Error interno de Servidor", content = @Content)
    })
    @GetMapping
	public ResponseEntity<List<Cliente>> findAll(){try {
        List<Cliente> clientes = svc.findAll();
        return ResponseEntity.ok(clientes);
    } catch (Exception e) {
        return ResponseEntity.internalServerError().build();
    }
	}
	
	@Operation(summary = "Obtener un Cliente por su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Cliente obtenido correctamente",
                    content = {@Content(mediaType = "application/json", schema = @Schema(implementation = Cliente.class))}),
            @ApiResponse(responseCode = "404",
                    description = "Cliente no encontrado",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500",
                    description = "Error interno de Servidor", content = @Content)
    })
    @GetMapping("/{clienteId}")
    public ResponseEntity<?> getClienteById(@PathVariable Long clienteId) {
        try {
            Cliente cliente = svc.findById(clienteId);
            return ResponseEntity.ok(cliente);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("Error 404", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
	
	@Operation(summary = "Crear un Cliente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201",
                    description = "Cliente creado correctamente",
                    content = {@Content(mediaType = "application/json", schema = @Schema(implementation = Cliente.class))}),
            @ApiResponse(responseCode = "409",
                    description = "Conflicto al intentar crear el Cliente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500",
                    description = "Error interno de Servidor", content = @Content)
    })
    @PostMapping("/create")
    public ResponseEntity<?> createCliente(@RequestBody Cliente cliente) {
        try {
            Cliente clienteCreado = svc.save(cliente);
            return ResponseEntity.status(HttpStatus.CREATED).body(clienteCreado);
        } catch (IllegalStateException e) {
            ErrorResponse error = new ErrorResponse("Conflicto", e.getMessage());
            return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
	
	@Operation(summary = "Actualizar un Cliente por su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Cliente actualizado correctamente",
                    content = {@Content(mediaType = "application/json", schema = @Schema(implementation = Cliente.class))}),
            @ApiResponse(responseCode = "404",
                    description = "Cliente no encontrado",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500",
                    description = "Error interno de Servidor", content = @Content)
    })
    @PutMapping("/{clienteId}")
    public ResponseEntity<?> updateCliente(
            @PathVariable Long clienteId,
            @RequestBody Cliente clienteActualizado) {
        try {
            Cliente cliente = svc.update(clienteId, clienteActualizado);
            return ResponseEntity.ok(cliente);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("Error 404", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
	
	@Operation(summary = "Eliminar un Cliente por su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204",
                    description = "Cliente eliminado correctamente"),
            @ApiResponse(responseCode = "404",
                    description = "Cliente no encontrado",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500",
                    description = "Error interno de Servidor", content = @Content)
    })
    @DeleteMapping("/{clienteId}")
    public ResponseEntity<?> deleteCliente(@PathVariable Long clienteId) {
        try {
            svc.deleteById(clienteId);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("Error 404", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}
