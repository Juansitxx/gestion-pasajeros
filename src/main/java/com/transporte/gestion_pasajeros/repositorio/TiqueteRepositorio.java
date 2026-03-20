package com.transporte.gestion_pasajeros.repositorio;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.transporte.gestion_pasajeros.modelo.Tiquete;

@Repository
public interface TiqueteRepositorio extends JpaRepository<Tiquete, Long> {
    Optional<Tiquete> findByCodigo(String codigo);
    List<Tiquete> findByDestino(String destino);
    List<Tiquete> findByVendido(Boolean vendido);
}