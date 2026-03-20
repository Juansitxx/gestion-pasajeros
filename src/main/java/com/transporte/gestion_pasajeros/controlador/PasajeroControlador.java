package com.transporte.gestion_pasajeros.controlador;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.transporte.gestion_pasajeros.modelo.Pasajero;
import com.transporte.gestion_pasajeros.servicio.PasajeroServicio;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/pasajeros")
@RequiredArgsConstructor
public class PasajeroControlador {

    private final PasajeroServicio servicio;

    @GetMapping
    public ResponseEntity<List<Pasajero>> listar() {
        return ResponseEntity.ok(servicio.listarTodos());
    }

    @GetMapping("/{cedula}")
    public ResponseEntity<Pasajero> buscar(@PathVariable String cedula) {
        return ResponseEntity.ok(servicio.buscarPorCedula(cedula));
    }

    @PostMapping
    public ResponseEntity<Pasajero> crear(@RequestBody Pasajero p) {
        return ResponseEntity.status(201).body(servicio.guardar(p));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pasajero> actualizar(
            @PathVariable Long id, @RequestBody Pasajero p) {
        p.setId(id);
        return ResponseEntity.ok(servicio.guardar(p));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}