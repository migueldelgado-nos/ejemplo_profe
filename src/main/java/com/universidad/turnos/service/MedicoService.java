package com.universidad.turnos.service;

import com.universidad.turnos.dto.MedicoRequestDTO;
import com.universidad.turnos.dto.MedicoResponseDTO;
import com.universidad.turnos.model.Medico;
import com.universidad.turnos.repository.MedicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

// ═══════════════════════════════════════════════════
// EJERCICIO FLYWAY · MedicoService.java
// Mismo patrón DTO que aprendimos en Clase 3.
// ═══════════════════════════════════════════════════

@Service
@RequiredArgsConstructor
public class MedicoService {

    private final MedicoRepository medicoRepository;

    private MedicoResponseDTO mapToDTO(Medico m) {
        return new MedicoResponseDTO(m.getId(), m.getNombre(),
                m.getEspecialidad(), m.getTelefono());
    }

    public List<MedicoResponseDTO> obtenerTodos() {
        return medicoRepository.findAll().stream()
                .map(this::mapToDTO).collect(Collectors.toList());
    }

    public Optional<MedicoResponseDTO> obtenerPorId(Long id) {
        return medicoRepository.findById(id).map(this::mapToDTO);
    }

    public MedicoResponseDTO guardar(MedicoRequestDTO dto) {
        Medico medico = new Medico(null,
                dto.getNombre(), dto.getEspecialidad(), dto.getTelefono());
        return mapToDTO(medicoRepository.save(medico));
    }

    public Optional<MedicoResponseDTO> actualizar(Long id, MedicoRequestDTO dto) {
        return medicoRepository.findById(id).map(existente -> {
            existente.setNombre(dto.getNombre());
            existente.setEspecialidad(dto.getEspecialidad());
            existente.setTelefono(dto.getTelefono());
            return mapToDTO(medicoRepository.save(existente));
        });
    }

    public void eliminar(Long id) {
        medicoRepository.deleteById(id);
    }
}
