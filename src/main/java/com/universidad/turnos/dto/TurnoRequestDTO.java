package com.universidad.turnos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalTime;

// ─── TurnoRequestDTO ─────────────────────────────────
@Data @NoArgsConstructor @AllArgsConstructor
public class TurnoRequestDTO {

    @NotBlank(message = "El nombre del paciente no puede estar vacío")
    private String paciente;

    @NotNull(message = "La fecha es obligatoria")
    private LocalDate fecha;

    @NotNull(message = "La hora es obligatoria")
    private LocalTime hora;

    @NotNull(message = "El medicoId es obligatorio")
    private Long medicoId;
}
