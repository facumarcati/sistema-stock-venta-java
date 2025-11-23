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

import com.coderhouse.models.Producto;
import com.coderhouse.responses.ErrorResponse;
import com.coderhouse.services.ProductoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/productos")
@Tag(name = "Gestión de Productos", description = "Endpoints para gestionar Productos")
public class ProductoController {

	@Autowired
	private ProductoService svc;
	
	@Operation(summary = "Obtener la lista de todos los Productos")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Lista de Productos obtenida correctamente",
                    content = {@Content(mediaType = "application/json", schema = @Schema(implementation = Producto.class))}),
            @ApiResponse(responseCode = "500",
                    description = "Error interno de Servidor", content = @Content)
    })
    @GetMapping
    public ResponseEntity<List<Producto>> findAll() {
        try {
            List<Producto> productos = svc.findAll();
            return ResponseEntity.ok(productos);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
	
	@Operation(summary = "Obtener un Producto por su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Producto obtenido correctamente",
                    content = {@Content(mediaType = "application/json", schema = @Schema(implementation = Producto.class))}),
            @ApiResponse(responseCode = "404",
                    description = "Producto no encontrado",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500",
                    description = "Error interno de Servidor", content = @Content)
    })
    @GetMapping("/{productoId}")
    public ResponseEntity<?> getProductoById(@PathVariable Long productoId) {
        try {
            Producto producto = svc.findById(productoId);
            return ResponseEntity.ok(producto);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("Error 404", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
	
	@Operation(summary = "Crear un Producto")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201",
                    description = "Producto creado correctamente",
                    content = {@Content(mediaType = "application/json", schema = @Schema(implementation = Producto.class))}),
            @ApiResponse(responseCode = "409",
                    description = "Conflicto al intentar crear el Producto",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500",
                    description = "Error interno de Servidor", content = @Content)
    })
    @PostMapping("/create")
    public ResponseEntity<?> createProducto(@RequestBody Producto producto) {
        try {
            Producto productoCreado = svc.save(producto);
            return ResponseEntity.status(HttpStatus.CREATED).body(productoCreado);
        } catch (IllegalStateException e) {
            ErrorResponse error = new ErrorResponse("Conflicto", e.getMessage());
            return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
	
	@Operation(summary = "Actualizar un Producto por su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Producto actualizado correctamente",
                    content = {@Content(mediaType = "application/json", schema = @Schema(implementation = Producto.class))}),
            @ApiResponse(responseCode = "404",
                    description = "Producto no encontrado",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500",
                    description = "Error interno de Servidor", content = @Content)
    })
    @PutMapping("/{productoId}")
    public ResponseEntity<?> updateProducto(
            @PathVariable Long productoId,
            @RequestBody Producto productoActualizado) {
        try {
            Producto producto = svc.update(productoId, productoActualizado);
            return ResponseEntity.ok(producto);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("Error 404", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
	
	@Operation(summary = "Eliminar un Producto por su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204",
                    description = "Producto eliminado correctamente"),
            @ApiResponse(responseCode = "404",
                    description = "Producto no encontrado",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500",
                    description = "Error interno de Servidor", content = @Content)
    })
    @DeleteMapping("/{productoId}")
    public ResponseEntity<?> deleteProducto(@PathVariable Long productoId) {
        try {
            svc.deleteById(productoId);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("Error 404", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}
