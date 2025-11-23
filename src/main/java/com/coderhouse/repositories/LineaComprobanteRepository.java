package com.coderhouse.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.coderhouse.models.LineaComprobante;

@Repository
public interface LineaComprobanteRepository extends JpaRepository<LineaComprobante, Long> {

}
