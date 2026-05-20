package com.universidad.turnos.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// ─── MedicoRequestDTO ────────────────────────────────
@Data @NoArgsConstructor @AllArgsConstructor
public class MedicoRequestDTO {

    @NotBlank(message = "El nombre no puede estar vacío")
    private String nombre;

    @NotBlank(message = "La especialidad no puede estar vacía")
    private String especialidad;

    // telefono es opcional
    private String telefono;
}
