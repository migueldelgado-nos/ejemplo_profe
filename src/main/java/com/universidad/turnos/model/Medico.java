package com.universidad.turnos.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// ═══════════════════════════════════════════════════
// EJERCICIO FLYWAY · Medico.java
//
// DIFERENCIA CLAVE con ejercicios anteriores:
//   Antes usábamos ddl-auto=update y Hibernate
//   creaba las tablas desde esta clase.
//
//   Ahora usamos ddl-auto=validate. Hibernate SOLO
//   verifica que esta clase coincida con la tabla
//   que Flyway ya creó con V1__crear_tabla_medicos.sql
//
//   Si hay diferencia entre la entidad y la tabla
//   → Hibernate lanza error al arrancar.
//   Eso nos obliga a mantener sincronizados los
//   scripts SQL con las entidades Java.
//
// El campo "telefono" corresponde a V4 del script.
// ═══════════════════════════════════════════════════

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "medicos")
public class Medico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Los @Column deben coincidir exactamente con
    // los campos definidos en V1__crear_tabla_medicos.sql
    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, length = 100)
    private String especialidad;

    // Agregado en V4__agregar_telefono_medico.sql
    // nullable=true porque la columna fue agregada como NULL
    @Column(length = 20)
    private String telefono;
}
