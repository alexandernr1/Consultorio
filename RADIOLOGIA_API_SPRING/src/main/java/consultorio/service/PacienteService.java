package consultorio.service;


import consultorio.dto.PacientesDto;
import consultorio.entity.PacientesEntity;
import consultorio.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;

    public List<PacientesDto> listar() {
        return pacienteRepository.findAllByOrderByIdPacienteDesc()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public PacientesDto guardar(PacientesEntity paciente) {

        return mapToDto(pacienteRepository.save(paciente));
    }

    public void eliminar(Long id) {
        pacienteRepository.deleteById((long) id.intValue());
    }

    private PacientesDto mapToDto(PacientesEntity entity) {
        PacientesDto dto = new PacientesDto();

        dto.setIdPaciente(entity.getIdPaciente());
        dto.setNombrePaciente(entity.getNombrePaciente());
        dto.setApellidoPaciente(entity.getApellidoPaciente());
        dto.setTipoIdentificacion(entity.getTipoIdentificacion());
        dto.setIdentificacion(entity.getIdentificacion());
        dto.setEdadPaciente(entity.getEdadPaciente());
        dto.setSexoPaciente(entity.getSexoPaciente());
        dto.setDireccion(entity.getDireccion());
        dto.setTelefono(entity.getTelefono());
        dto.setEmail(entity.getEmail());

        return dto;
    }

    public PacientesDto editar(Long id, PacientesEntity pacienteActualizado) {
        return pacienteRepository.findById((long) id.intValue()).map(entity -> {

            entity.setIdPaciente(pacienteActualizado.getIdPaciente());
            entity.setNombrePaciente(pacienteActualizado.getNombrePaciente());
            entity.setApellidoPaciente(pacienteActualizado.getApellidoPaciente());
            entity.setTipoIdentificacion(pacienteActualizado.getTipoIdentificacion());
            entity.setIdentificacion(pacienteActualizado.getIdentificacion());
            entity.setEdadPaciente(pacienteActualizado.getEdadPaciente());
            entity.setSexoPaciente(pacienteActualizado.getSexoPaciente());
            entity.setDireccion(pacienteActualizado.getDireccion());
            entity.setTelefono(pacienteActualizado.getTelefono());
            entity.setEmail(pacienteActualizado.getEmail());

            return mapToDto(pacienteRepository.save(entity));
        }).orElse(null);
    }

    public List<String> obtenerNombresCompletosPacientes() {
        return pacienteRepository.findAll().stream()
                .map(paciente -> {
                    String nombre = paciente.getNombrePaciente() != null ? paciente.getNombrePaciente().trim() : "";
                    String apellido = paciente.getApellidoPaciente() != null ? paciente.getApellidoPaciente().trim() : "";
                    return (nombre + " " + apellido).trim();
                })
                .filter(nombreCompleto -> !nombreCompleto.isEmpty()) // Elimina vacíos
                .collect(Collectors.toList());
    }

    public PacientesEntity buscarPorNombreCompleto(String nombreCompleto) {
        return pacienteRepository.findAll().stream()
                .filter(p -> {
                    String full = (p.getNombrePaciente() != null ? p.getNombrePaciente() : "") +
                            " " +
                            (p.getApellidoPaciente() != null ? p.getApellidoPaciente() : "");
                    return full.trim().equalsIgnoreCase(nombreCompleto.trim());
                })
                .findFirst()
                .orElse(null);
    }
    // 🔍 Buscar por documento
    public PacientesEntity buscarPorDocumento(String documento) {
        return pacienteRepository.findByIdentificacion(documento);
    }
}
