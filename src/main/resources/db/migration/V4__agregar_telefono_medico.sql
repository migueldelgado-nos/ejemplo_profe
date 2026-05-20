-- ═══════════════════════════════════════════════════
-- V4__agregar_telefono_medico.sql
--
-- ESTA ES LA MIGRACIÓN MÁS IMPORTANTE PARA MOSTRAR
-- EN CLASE: demuestra cómo evoluciona el esquema.
--
-- Escenario: el cliente pide agregar teléfono a médicos.
-- Sin Flyway: habría que modificar la tabla a mano
--             en cada ambiente (dev, test, producción).
-- Con Flyway: solo creas este archivo y al arrancar
--             la app en cualquier ambiente, Flyway
--             aplica el cambio automáticamente.
--
-- NULL como default: los médicos ya existentes no
-- tienen teléfono todavía, así que permitimos NULL
-- temporalmente hasta completar los datos.
-- ═══════════════════════════════════════════════════

ALTER TABLE medicos
    ADD COLUMN telefono VARCHAR(20) NULL;
