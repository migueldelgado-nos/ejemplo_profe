package com.universidad.turnos.repository;

import com.universidad.turnos.model.Medico;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicoRepository extends JpaRepository<Medico, Long> { }
