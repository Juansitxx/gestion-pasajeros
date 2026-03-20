package com.transporte.gestion_pasajeros.repositorio;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.transporte.gestion_pasajeros.modelo.Pasajero;

@Repository
public interface PasajeroRepositorio extends JpaRepository<Pasajero, Long> {
    Optional<Pasajero> findByCedula(String cedula);
    List<Pasajero> findByCiudad(String ciudad);
}