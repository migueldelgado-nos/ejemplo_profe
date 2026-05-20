package com.universidad.turnos.service;

import com.universidad.turnos.dto.TurnoRequestDTO;
import com.universidad.turnos.dto.TurnoResponseDTO;
import com.universidad.turnos.model.Medico;
import com.universidad.turnos.model.Turno;
import com.universidad.turnos.repository.MedicoRepository;
import com.universidad.turnos.repository.TurnoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TurnoService {

    private final TurnoRepository turnoRepository;
    private final MedicoRepository medicoRepository;

    private TurnoResponseDTO mapToDTO(Turno t) {
        return new TurnoResponseDTO(
                t.getId(), t.getPaciente(), t.getFecha(), t.getHora(),
                t.getMedico().getNombre(), t.getMedico().getEspecialidad());
    }

    public List<TurnoResponseDTO> obtenerTodos() {
        return turnoRepository.findAll().stream()
                .map(this::mapToDTO).collect(Collectors.toList());
    }

    public Optional<TurnoResponseDTO> obtenerPorId(Long id) {
        return turnoRepository.findById(id).map(this::mapToDTO);
    }

    public List<TurnoResponseDTO> obtenerPorMedico(Long medicoId) {
        return turnoRepository.findByMedicoId(medicoId).stream()
                .map(this::mapToDTO).collect(Collectors.toList());
    }

    public TurnoResponseDTO guardar(TurnoRequestDTO dto) {
        Medico medico = medicoRepository.findById(dto.getMedicoId())
                .orElseThrow(() -> new RuntimeException(
                        "Médico no encontrado con id: " + dto.getMedicoId()));
        Turno turno = new Turno(null,
                dto.getPaciente(), dto.getFecha(), dto.getHora(), medico);
        return mapToDTO(turnoRepository.save(turno));
    }

    public void eliminar(Long id) {
        turnoRepository.deleteById(id);
    }
}
