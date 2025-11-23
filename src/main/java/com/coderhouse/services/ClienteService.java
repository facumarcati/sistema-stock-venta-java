package com.coderhouse.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coderhouse.interfaces.CRUDInterface;
import com.coderhouse.models.Cliente;
import com.coderhouse.repositories.ClienteRepository;

import jakarta.transaction.Transactional;

@Service
public class ClienteService implements CRUDInterface<Cliente, Long>{

	private final String message = "Cliente no encontrado";
	
	@Autowired
	private ClienteRepository clienteRepo;
	
	@Override
	public List<Cliente> findAll() {
		return clienteRepo.findAll();
	}

	@Override
	public Cliente findById(Long id) {
		return clienteRepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException(message));
	}

	@Override
	@Transactional
	public Cliente save(Cliente nuevoCliente) {
		if(nuevoCliente.getDni() != null && !nuevoCliente.getDni().isEmpty()
				&& clienteRepo.existsByDni(nuevoCliente.getDni())) {
			throw new IllegalStateException("Este DNI ya existe");
		}

		return clienteRepo.save(nuevoCliente);
	}

	@Override
	@Transactional
	public Cliente update(Long id, Cliente clienteActualizado) {
		Cliente cliente = findById(id);
		
		if(clienteActualizado.getNombre() != null && !clienteActualizado.getNombre().isEmpty()) {
			cliente.setNombre(clienteActualizado.getNombre());
		}
		
		if(clienteActualizado.getApellido() != null && !clienteActualizado.getApellido().isEmpty()) {
			cliente.setApellido(clienteActualizado.getApellido());
		}
		
		if (clienteActualizado.getDni() != null && !clienteActualizado.getDni().isEmpty()) {
		    if (!clienteActualizado.getDni().equals(cliente.getDni())
		            && clienteRepo.existsByDni(clienteActualizado.getDni())) {
		        throw new IllegalStateException("Este DNI ya existe");
		    }
		    cliente.setDni(clienteActualizado.getDni());
		}
		
		if(clienteActualizado.getEmail() != null && !clienteActualizado.getEmail().isEmpty()) {
			cliente.setEmail(clienteActualizado.getEmail());
		}
				
		return clienteRepo.save(cliente);
	}

	@Override
	public void deleteById(Long id) {
		if(!clienteRepo.existsById(id)) {
			throw new IllegalArgumentException(message);
		}
		
		clienteRepo.deleteById(id);
	}
}
