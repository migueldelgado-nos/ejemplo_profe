package com.universidad.turnos.controller;

import com.universidad.turnos.dto.TurnoRequestDTO;
import com.universidad.turnos.dto.TurnoResponseDTO;
import com.universidad.turnos.service.TurnoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/turnos")
@RequiredArgsConstructor
public class TurnoController {

    private final TurnoService turnoService;

    @GetMapping
    public ResponseEntity<List<TurnoResponseDTO>> obtenerTodos() {
        return ResponseEntity.ok(turnoService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TurnoResponseDTO> obtenerPorId(@PathVariable Long id) {
        return turnoService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/turnos/medico/1 → todos los turnos de un médico
    @GetMapping("/medico/{medicoId}")
    public ResponseEntity<List<TurnoResponseDTO>> obtenerPorMedico(
            @PathVariable Long medicoId) {
        return ResponseEntity.ok(turnoService.obtenerPorMedico(medicoId));
    }

    @PostMapping
    public ResponseEntity<TurnoResponseDTO> crear(
            @Valid @RequestBody TurnoRequestDTO dto) {
        return ResponseEntity.status(201).body(turnoService.guardar(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (turnoService.obtenerPorId(id).isEmpty())
            return ResponseEntity.notFound().build();
        turnoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
