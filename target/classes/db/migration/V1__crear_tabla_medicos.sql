-- ═══════════════════════════════════════════════════
-- V1__crear_tabla_medicos.sql
--
-- CONVENCIÓN DE NOMBRES FLYWAY (obligatoria):
--   V{número}__{descripción}.sql
--   V → indica que es una versión (Versioned migration)
--   1 → número de versión (orden de ejecución)
--   __ → doble guión bajo (separador obligatorio)
--   descripcion → texto libre con guiones bajos
--
-- Flyway ejecuta los scripts en orden ascendente:
--   V1 → V2 → V3 → ...
-- Una vez ejecutado, Flyway NUNCA vuelve a ejecutarlo.
-- Modificar este archivo después de ejecutado causa error.
-- ═══════════════════════════════════════════════════

CREATE TABLE medicos (
    id         BIGINT       NOT NULL AUTO_INCREMENT,
    nombre     VARCHAR(100) NOT NULL,
    especialidad VARCHAR(100) NOT NULL,
    PRIMARY KEY (id)
);
