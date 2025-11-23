package com.coderhouse.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coderhouse.interfaces.CRUDInterface;
import com.coderhouse.models.Producto;
import com.coderhouse.repositories.ProductoRepository;

import jakarta.transaction.Transactional;

@Service
public class ProductoService implements CRUDInterface<Producto, Long>{

	private final String message = "Producto no encontrado";
	
	@Autowired
	private ProductoRepository productoRepo;
	
	@Override
	public List<Producto> findAll() {
		return productoRepo.findAll();
	}

	@Override
	public Producto findById(Long id) {
        return productoRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(message));
	}

	@Override
	@Transactional
	public Producto save(Producto nuevoProducto) {
		if(nuevoProducto.getStock() != null && nuevoProducto.getStock() < 0) {
		    throw new IllegalStateException("El stock no puede ser negativo");
		}
		
		return productoRepo.save(nuevoProducto);
	}

	@Override
	@Transactional
	public Producto update(Long id, Producto productoActualizado) {
		Producto producto = findById(id);
		
		if (productoActualizado.getNombre() != null && !productoActualizado.getNombre().isEmpty()) {
            producto.setNombre(productoActualizado.getNombre());
        }

        if (productoActualizado.getPrecio() != null && productoActualizado.getPrecio() > 0) {
            producto.setPrecio(productoActualizado.getPrecio());
        }

        if (productoActualizado.getStock() != null) {
            if (productoActualizado.getStock() < 0) {
                throw new IllegalStateException("El stock no puede ser negativo");
            }
            producto.setStock(productoActualizado.getStock());
        }

        return productoRepo.save(producto);
	}

	@Override
	public void deleteById(Long id) {
		if(!productoRepo.existsById(id)) {
            throw new IllegalArgumentException(message);
		}

        productoRepo.deleteById(id);
	}

	@Transactional
	public void reducirStock(Producto producto, int cantidad) {
		if(producto.getStock() < cantidad) {
			throw new IllegalStateException("Stock insuficiente para el producto: " + producto.getNombre());
		}
		
		producto.setStock(producto.getStock() - cantidad);
		productoRepo.save(producto);
	}
}
