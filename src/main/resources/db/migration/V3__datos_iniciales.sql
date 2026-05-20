-- ═══════════════════════════════════════════════════
-- V3__datos_iniciales.sql
--
-- Inserción de datos de prueba como migración.
-- Ventaja vs DataInitializer de Java:
--   - Los datos son parte del historial de la BD.
--   - Flyway garantiza que se insertan una sola vez.
--   - Si alguien borra los datos manualmente,
--     Flyway NO los vuelve a insertar (ya marcó
--     V3 como ejecutado en flyway_schema_history).
-- ═══════════════════════════════════════════════════

INSERT INTO medicos (nombre, especialidad) VALUES
    ('Dra. Ana Torres',    'Cardiología'),
    ('Dr. Luis Pérez',     'Pediatría'),
    ('Dra. María Soto',    'Dermatología');

INSERT INTO turnos (paciente, fecha, hora, medico_id) VALUES
    ('Juan García',   '2024-06-10', '09:00:00', 1),
    ('Laura Muñoz',   '2024-06-10', '10:00:00', 2),
    ('Pedro Rojas',   '2024-06-11', '11:00:00', 1);
