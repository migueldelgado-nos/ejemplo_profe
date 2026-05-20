package com.universidad.turnos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// ═══════════════════════════════════════════════════
// EJERCICIO FLYWAY · TurnosApplication.java
// Al arrancar, Spring Boot detecta Flyway y ejecuta
// automáticamente los scripts V1→V2→V3→V4 en orden.
// ═══════════════════════════════════════════════════

@SpringBootApplication
public class TurnosApplication {
    public static void main(String[] args) {
        SpringApplication.run(TurnosApplication.class, args);
    }
}
