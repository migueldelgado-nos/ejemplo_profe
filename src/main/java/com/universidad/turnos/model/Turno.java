package com.universidad.turnos.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalTime;

// ═══════════════════════════════════════════════════
// EJERCICIO FLYWAY · Turno.java
// Corresponde a V2__crear_tabla_turnos.sql
// ═══════════════════════════════════════════════════

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "turnos")
public class Turno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String paciente;

    // LocalDate → tipo DATE en MySQL
    @Column(nullable = false)
    private LocalDate fecha;

    // LocalTime → tipo TIME en MySQL
    @Column(nullable = false)
    private LocalTime hora;

    // FK definida en V2 como medico_id
    @ManyToOne
    @JoinColumn(name = "medico_id", nullable = false)
    private Medico medico;
}
