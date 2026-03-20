package com.transporte.gestion_pasajeros.controlador;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.transporte.gestion_pasajeros.modelo.Tiquete;
import com.transporte.gestion_pasajeros.servicio.TiqueteServicio;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/tiquetes")
@RequiredArgsConstructor
public class TiqueteControlador {

    private final TiqueteServicio servicio;

    @GetMapping
    public ResponseEntity<List<Tiquete>> listar() {
        return ResponseEntity.ok(servicio.listarTodos());
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<Tiquete> buscar(@PathVariable String codigo) {
        return ResponseEntity.ok(servicio.buscarPorCodigo(codigo));
    }

    @GetMapping("/destino/{destino}")
    public ResponseEntity<List<Tiquete>> porDestino(@PathVariable String destino) {
        return ResponseEntity.ok(servicio.buscarPorDestino(destino));
    }

    @PostMapping
    public ResponseEntity<Tiquete> crear(@RequestBody Tiquete t) {
        return ResponseEntity.status(201).body(servicio.crear(t));
    }

    // POST /api/tiquetes/T001/vender/1
    // vende el tiquete T001 al pasajero con id 1
    @PostMapping("/{codigo}/vender/{pasajeroId}")
    public ResponseEntity<Tiquete> vender(
            @PathVariable String codigo,
            @PathVariable Long pasajeroId) {
        return ResponseEntity.ok(servicio.vender(codigo, pasajeroId));
    }
}