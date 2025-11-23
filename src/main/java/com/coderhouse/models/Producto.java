package com.coderhouse.models;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Table(name = "Productos")
@Schema(description = "Modelo del Producto")
public class Producto {

	@Schema(description = "ID del Producto", example = "1")
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Schema(description = "Nombre del Producto", requiredMode = Schema.RequiredMode.REQUIRED, example = "Harina")
	@Column(name = "Nombre", nullable = false)
	private String nombre;
	
	@Schema(description = "Precio del Producto", requiredMode = Schema.RequiredMode.REQUIRED, example = "4000")
	@Column(name = "Precio", nullable = false)
	private Double precio;
	
	@Schema(description = "Stock del Producto", requiredMode = Schema.RequiredMode.REQUIRED, example = "50")
    @Column(name = "Stock", nullable = false)
	private Integer stock;
}
