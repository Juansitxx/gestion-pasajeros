package com.transporte.gestion_pasajeros.servicio;

import java.util.List;

import org.springframework.stereotype.Service;

import com.transporte.gestion_pasajeros.modelo.Pasajero;
import com.transporte.gestion_pasajeros.repositorio.PasajeroRepositorio;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PasajeroServicio {

    private final PasajeroRepositorio repositorio;

    public List<Pasajero> listarTodos() {
        return repositorio.findAll();
    }

    public Pasajero buscarPorCedula(String cedula) {
        return repositorio.findByCedula(cedula)
            .orElseThrow(() -> new RuntimeException(
                "Pasajero no encontrado: " + cedula));
    }

    public Pasajero guardar(Pasajero p) {
        return repositorio.save(p);
    }

    public void eliminar(Long id) {
        repositorio.deleteById(id);
    }
}