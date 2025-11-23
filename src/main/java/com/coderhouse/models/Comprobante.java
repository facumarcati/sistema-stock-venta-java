package com.coderhouse.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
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
@Table(name = "Comprobantes")
@Schema(description = "Modelo del Comprobante de Venta")
public class Comprobante {

	@Schema(description = "ID del Comprobante", example = "1")
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Schema(description = "Cliente asociado al comprobante")
	@ManyToOne
	@JoinColumn(name = "ClienteID", nullable = false)
	private Cliente cliente;

	@Schema(description = "Fecha del Comprobante", example = "2025-11-20T10:15:00")
	@Column(name = "Fecha", nullable = false)
	private LocalDateTime fecha;

	@Schema(description = "Total de la Venta", example = "45000")
	@Column(name = "Total", nullable = false)
	private Double total;

	@Schema(description = "Cantidad total de productos vendidos", example = "3")
	@Column(name = "CantidadProductos", nullable = false)
	private Integer cantidadProductos;

	@Schema(description = "Líneas del comprobante")
	@OneToMany(
	        mappedBy = "comprobante",
	        cascade = CascadeType.ALL,
	        orphanRemoval = true
	)
	private List<LineaComprobante> lineas = new ArrayList<>();
}
