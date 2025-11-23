package com.coderhouse.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.coderhouse.models.Comprobante;

@Repository
public interface ComprobanteRepository extends JpaRepository<Comprobante, Long> {

}
