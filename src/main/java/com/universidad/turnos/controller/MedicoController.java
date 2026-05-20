package com.universidad.turnos.controller;

import com.universidad.turnos.dto.MedicoRequestDTO;
import com.universidad.turnos.dto.MedicoResponseDTO;
import com.universidad.turnos.service.MedicoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/medicos")
@RequiredArgsConstructor
public class MedicoController {

    private final MedicoService medicoService;

    @GetMapping
    public ResponseEntity<List<MedicoResponseDTO>> obtenerTodos() {
        return ResponseEntity.ok(medicoService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MedicoResponseDTO> obtenerPorId(@PathVariable Long id) {
        return medicoService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<MedicoResponseDTO> crear(
            @Valid @RequestBody MedicoRequestDTO dto) {
        return ResponseEntity.status(201).body(medicoService.guardar(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MedicoResponseDTO> actualizar(
            @PathVariable Long id, @Valid @RequestBody MedicoRequestDTO dto) {
        return medicoService.actualizar(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (medicoService.obtenerPorId(id).isEmpty())
            return ResponseEntity.notFound().build();
        medicoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
