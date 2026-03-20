package com.transporte.gestion_pasajeros.servicio;

import java.util.List;

import org.springframework.stereotype.Service;

import com.transporte.gestion_pasajeros.modelo.Tiquete;
import com.transporte.gestion_pasajeros.repositorio.PasajeroRepositorio;
import com.transporte.gestion_pasajeros.repositorio.TiqueteRepositorio;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TiqueteServicio {

    private final TiqueteRepositorio tiqueteRepositorio;
    private final PasajeroRepositorio pasajeroRepositorio;

    public List<Tiquete> listarTodos() {
        return tiqueteRepositorio.findAll();
    }

    public Tiquete buscarPorCodigo(String codigo) {
        return tiqueteRepositorio.findByCodigo(codigo)
            .orElseThrow(() -> new RuntimeException(
                "Tiquete no encontrado: " + codigo));
    }

    public List<Tiquete> buscarPorDestino(String destino) {
        return tiqueteRepositorio.findByDestino(destino);
    }

    public Tiquete crear(Tiquete t) {
        return tiqueteRepositorio.save(t);
    }

    // Vender un tiquete: asignarle un pasajero
    public Tiquete vender(String codigo, Long pasajeroId) {
        Tiquete tiquete = buscarPorCodigo(codigo);

        if (tiquete.getVendido()) {
            throw new RuntimeException("El tiquete " + codigo + " ya fue vendido");
        }

        tiquete.setPasajero(
            pasajeroRepositorio.findById(pasajeroId)
                .orElseThrow(() -> new RuntimeException(
                    "Pasajero no encontrado: " + pasajeroId))
        );
        tiquete.setVendido(true);
        return tiqueteRepositorio.save(tiquete);
    }
}