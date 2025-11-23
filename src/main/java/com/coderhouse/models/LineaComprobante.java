package com.coderhouse.models;

import com.fasterxml.jackson.annotation.JsonIgnore;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table(name = "LineasComprobante")
@Schema(description = "Modelo de linea de un Comprobante")
public class LineaComprobante {

	@Schema(description = "ID de la Línea", example = "1")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Schema(description = "Comprobante al que pertenece la línea")
    @ManyToOne
    @JoinColumn(name = "ComprobanteID", nullable = false)
	@JsonIgnore
	private Comprobante comprobante;
	
	@Schema(description = "Producto vendido")
    @ManyToOne
    @JoinColumn(name = "ProductoID", nullable = false)
	@JsonIgnore
	private Producto producto;
	
	@Schema(description = "Cantidad del producto en esta línea", example = "2")
    @Column(name = "Cantidad", nullable = false)
	private Integer cantidad;
	
	@Schema(description = "Precio unitario al momento de la venta", example = "15000")
    @Column(name = "PrecioUnitario", nullable = false)
	private Double precioUnitario;
}
