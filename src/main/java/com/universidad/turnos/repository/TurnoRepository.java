package com.universidad.turnos.repository;

import com.universidad.turnos.model.Turno;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TurnoRepository extends JpaRepository<Turno, Long> {
    // Busca todos los turnos de un médico específico
    List<Turno> findByMedicoId(Long medicoId);
}
