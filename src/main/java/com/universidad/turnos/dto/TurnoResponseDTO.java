package com.universidad.turnos.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalTime;

@Data @NoArgsConstructor @AllArgsConstructor
public class TurnoResponseDTO {
    private Long id;
    private String paciente;
    private LocalDate fecha;
    private LocalTime hora;
    private String medicoNombre;
    private String medicoEspecialidad;
}
