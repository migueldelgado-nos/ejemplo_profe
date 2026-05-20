-- ═══════════════════════════════════════════════════
-- V2__crear_tabla_turnos.sql
--
-- Este script se ejecuta DESPUÉS de V1 porque su
-- número de versión es mayor.
-- Puede referenciar la tabla "medicos" porque V1
-- ya la creó antes.
-- ═══════════════════════════════════════════════════

CREATE TABLE turnos (
    id           BIGINT       NOT NULL AUTO_INCREMENT,
    paciente     VARCHAR(100) NOT NULL,
    fecha        DATE         NOT NULL,
    hora         TIME         NOT NULL,
    medico_id    BIGINT       NOT NULL,
    PRIMARY KEY (id),
    -- FK hacia medicos: garantiza integridad referencial en la BD
    CONSTRAINT fk_turno_medico
        FOREIGN KEY (medico_id) REFERENCES medicos(id)
);
