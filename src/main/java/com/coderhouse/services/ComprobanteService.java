package com.coderhouse.services;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coderhouse.dto.ComprobanteDTO;
import com.coderhouse.dto.DetalleComprobanteDTO;
import com.coderhouse.interfaces.CRUDInterface;
import com.coderhouse.models.Cliente;
import com.coderhouse.models.Comprobante;
import com.coderhouse.models.LineaComprobante;
import com.coderhouse.models.Producto;
import com.coderhouse.repositories.ClienteRepository;
import com.coderhouse.repositories.ComprobanteRepository;
import com.coderhouse.repositories.ProductoRepository;

import jakarta.transaction.Transactional;

@Service
public class ComprobanteService implements CRUDInterface<Comprobante, Long> {

	private final String message = "Comprobante no encontrado";

	@Autowired
	private ComprobanteRepository comprobanteRepo;
	@Autowired
	private ClienteRepository clienteRepo;
	@Autowired
	private ProductoRepository productoRepo;
	@Autowired
	private FechaService fechaSvc;
	
	@Override
	public List<Comprobante> findAll() {
		return comprobanteRepo.findAll();
	}

	@Override
	public Comprobante findById(Long id) {
		 return comprobanteRepo.findById(id)
	                .orElseThrow(() -> new RuntimeException("Comprobante no encontrado"));
	}

	@Override
    @Transactional
    public Comprobante save(Comprobante comprobante) {
        if (comprobante.getLineas() != null) {
            comprobante.getLineas().forEach(linea -> linea.setComprobante(comprobante));
        }
        double total = comprobante.getLineas().stream()
                .mapToDouble(l -> l.getCantidad() * l.getPrecioUnitario())
                .sum();
        comprobante.setTotal(total);
        int cantidadTotal = comprobante.getLineas().stream()
                .mapToInt(LineaComprobante::getCantidad)
                .sum();
        comprobante.setCantidadProductos(cantidadTotal);

        return comprobanteRepo.save(comprobante);
    }

	@Override
	@Transactional
	public Comprobante update(Long id, Comprobante comprobanteActualizado) {
        Comprobante comprobante = findById(id);
        comprobanteActualizado.setId(comprobante.getId());
        
        return comprobanteRepo.save(comprobanteActualizado);
	}

	@Override
	public void deleteById(Long id) {
		if(!comprobanteRepo.existsById(id)) {
			throw new IllegalArgumentException(message);
		}
		
		comprobanteRepo.deleteById(id);
	}
	
	@Transactional
	public Comprobante saveFromDTO(ComprobanteDTO dto) {
        Cliente cliente = clienteRepo.findById(dto.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        Comprobante comprobante = new Comprobante();
        comprobante.setCliente(cliente);
        comprobante.setFecha(fechaSvc.obtenerFecha());

        List<LineaComprobante> lineas = dto.getDetalles().stream().map(detalle -> {
        	Producto producto = productoRepo.findById(detalle.getProducto().getProductoid())
        	        .orElseThrow(() -> new RuntimeException(
        	        		"Producto no encontrado: " + detalle.getProducto().getProductoid()));

            if (producto.getStock() < detalle.getCantidad()) {
                throw new RuntimeException("Stock insuficiente para el producto: " + producto.getNombre());
            }

            producto.setStock(producto.getStock() - detalle.getCantidad());
            productoRepo.save(producto);

            LineaComprobante linea = new LineaComprobante();
            linea.setProducto(producto);
            linea.setCantidad(detalle.getCantidad());
            linea.setPrecioUnitario(producto.getPrecio());
            linea.setComprobante(comprobante);

            return linea;
        }).toList();

        comprobante.setLineas(lineas);
        comprobante.setTotal(lineas.stream().mapToDouble(l -> l.getCantidad() * l.getPrecioUnitario()).sum());
        comprobante.setCantidadProductos(lineas.stream().mapToInt(LineaComprobante::getCantidad).sum());

        return comprobanteRepo.save(comprobante);
    }
	
	@Transactional
	public Comprobante updateFromDTO(Long id, ComprobanteDTO dto) {
	    
		Comprobante comprobante = findById(id);

	    for (LineaComprobante linea : comprobante.getLineas()) {
	        Producto producto = linea.getProducto();

	        producto.setStock(producto.getStock() + linea.getCantidad());
	        productoRepo.save(producto);
	    }

	    comprobante.getLineas().clear(); 

	    Map<Long, Integer> nuevasCantidades = new HashMap<>();

	    for (DetalleComprobanteDTO detalle : dto.getDetalles()) {
	        Long prodId = detalle.getProducto().getProductoid();
	        nuevasCantidades.merge(prodId, detalle.getCantidad(), Integer::sum);
	    }

	    List<LineaComprobante> nuevasLineas = new ArrayList<>();

	    for (Map.Entry<Long, Integer> entry : nuevasCantidades.entrySet()) {
	        Long prodId = entry.getKey();
	        Integer cant = entry.getValue();

	        Producto producto = productoRepo.findById(prodId)
	                .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + prodId));

	        if (producto.getStock() < cant) {
	            throw new RuntimeException("Stock insuficiente para el producto: " + producto.getNombre());
	        }

	        producto.setStock(producto.getStock() - cant);
	        productoRepo.save(producto);

	        LineaComprobante linea = new LineaComprobante();
	        linea.setProducto(producto);
	        linea.setCantidad(cant);
	        linea.setPrecioUnitario(producto.getPrecio());
	        linea.setComprobante(comprobante);

	        nuevasLineas.add(linea);
	    }

	    comprobante.getLineas().addAll(nuevasLineas);

	    Cliente cliente = clienteRepo.findById(dto.getClienteId())
	            .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

	    comprobante.setCliente(cliente);
	    comprobante.setFecha(fechaSvc.obtenerFecha());

	    double total = nuevasLineas.stream()
	            .mapToDouble(l -> l.getCantidad() * l.getPrecioUnitario())
	            .sum();

	    int cantidadProductos = nuevasLineas.stream().mapToInt(LineaComprobante::getCantidad).sum();

	    comprobante.setTotal(total);
	    comprobante.setCantidadProductos(cantidadProductos);

	    return comprobanteRepo.save(comprobante);
	}
}
