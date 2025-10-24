package consultorio.service;

import consultorio.dto.ExamenDto;
import consultorio.entity.ExamenEntity;
import consultorio.projection.ExamenExportarProjection;
import consultorio.repository.EmpresaRepository;
import consultorio.repository.EstudioRepository;
import consultorio.repository.ExamenRepository;
import consultorio.repository.PacienteRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service

public class ExamenService {
    private final ExamenRepository examenRepository;
    private final PacienteRepository pacienteRepository;
    private final EstudioRepository estudioRepository;
    private final EmpresaRepository empresaRepository;

    public ExamenService(ExamenRepository examenRepository,
                         PacienteRepository pacienteRepository,
                         EstudioRepository estudioRepository,
                         EmpresaRepository empresaRepository) {
        this.examenRepository = examenRepository;
        this.pacienteRepository = pacienteRepository;
        this.estudioRepository = estudioRepository;
        this.empresaRepository = empresaRepository;
    }

    public List<ExamenDto> listarExamenesDetallados() {
        List<Object[]> resultados = examenRepository.obtenerExamenesDetallados();

        return resultados.stream().map(obj -> {
            ExamenDto dto = new ExamenDto();
            dto.setIdExamen(((Number) obj[0]).longValue());
            dto.setIdEmpleado(((Number) obj[1]).longValue());
            dto.setIdEstudio(obj[2] != null ? ((Number) obj[2]).longValue() : 0L); // ← Aquí el cambio
            dto.setIdPaciente(((Number) obj[3]).longValue());
            dto.setIdEmpresa(((Number) obj[4]).longValue());
            dto.setConsecutivo((String) obj[5]);
            dto.setFecha(obj[6] != null ? LocalDateTime.parse(obj[6].toString()) : null);
            dto.setTipoEstudioEx((String) obj[7]);
            dto.setDesEstudio((String) obj[8]);
            dto.setDiagnostico((String) obj[9]);
            dto.setValorEstudio(BigDecimal.valueOf(obj[10] != null ? ((Number) obj[10]).doubleValue() : null));
            dto.setPorcentaje(BigDecimal.valueOf(obj[11] != null ? ((Number) obj[11]).doubleValue() : null));
            dto.setDescuento(BigDecimal.valueOf(obj[12] != null ? ((Number) obj[12]).doubleValue() : null));
            dto.setCuotaModerada(BigDecimal.valueOf(obj[13] != null ? ((Number) obj[13]).doubleValue() : null));
            dto.setOtroConcepto((String) obj[14]);
            dto.setValorConcepto(BigDecimal.valueOf(obj[15] != null ? ((Number) obj[15]).doubleValue() : null));
            dto.setValorTotal(BigDecimal.valueOf(obj[16] != null ? ((Number) obj[16]).doubleValue() : null));
            dto.setEstado((String) obj[17]);

            dto.setNombrePaciente((String) obj[18]);
            dto.setApellidoPaciente((String) obj[19]);
            dto.setTipoIdentificacion((String) obj[20]);
            dto.setIdentificacion((String) obj[21]);
            dto.setEdad((String) obj[22]);
            dto.setSexo((String) obj[23]);
            dto.setDireccion((String) obj[24]);
            dto.setTelefono((String) obj[25]);
            dto.setEmail((String) obj[26]);

//           dto.setTipoEstudio((String) obj[27]);
            dto.setDescripcion((String) obj[28]);
//            dto.setTextoNormal((String) obj[29]);

            dto.setNombreEmpresa((String) obj[30]);
            dto.setTipoEmpresa((String) obj[31]);
            dto.setCodTarifa((String) obj[32]);

            return dto;
        }).collect(Collectors.toList());
    }

    public ExamenDto guardar(ExamenEntity examen) {
        return mapToDto(examenRepository.save(examen));
    }

    public void eliminar(Long id) {
        examenRepository.deleteById((long) id.intValue());
    }

    private ExamenDto mapToDto(ExamenEntity entity) {
        ExamenDto dto = new ExamenDto();

        dto.setIdPaciente(entity.getIdPaciente());
        dto.setIdEmpleado(entity.getIdEmpleado());
        dto.setIdEmpresa(entity.getIdEmpresa());
        dto.setIdEstudio(entity.getIdEstudio());
        dto.setConsecutivo(entity.getConsecutivo());
        dto.setFecha(entity.getFecha());
        dto.setTipoEstudioEx(entity.getTipoEstudioEx());
        dto.setDesEstudio(entity.getDesEstudio());
        dto.setDiagnostico(entity.getDiagnostico());
        dto.setValorEstudio(entity.getValorEstudio());
        dto.setPorcentaje(entity.getPorcentaje());
        dto.setDescuento(entity.getDescuento());
        dto.setCuotaModerada(entity.getCuotaModerada());
        dto.setOtroConcepto(entity.getOtroConcepto());
        dto.setValorConcepto(entity.getValorConcepto());
        dto.setValorTotal(entity.getValorTotal());
        dto.setEstado(entity.getEstado());


        return dto;
    }

    public ExamenDto editar(Long id, ExamenEntity examenActualizado) {
        return examenRepository.findById((long) id.intValue()).map(entity -> {

            entity.setIdPaciente(examenActualizado.getIdPaciente());
            entity.setIdEmpleado(examenActualizado.getIdEmpleado());
            entity.setIdEmpresa(examenActualizado.getIdEmpresa());
            entity.setIdEstudio(examenActualizado.getIdEstudio());
            entity.setConsecutivo(examenActualizado.getConsecutivo());
            entity.setFecha(examenActualizado.getFecha());
            entity.setDiagnostico(examenActualizado.getDiagnostico());
            entity.setTipoEstudioEx(examenActualizado.getTipoEstudioEx());
            entity.setDesEstudio(examenActualizado.getDesEstudio());
            entity.setValorEstudio(examenActualizado.getValorEstudio());
            entity.setPorcentaje(examenActualizado.getPorcentaje());
            entity.setDescuento(examenActualizado.getDescuento());
            entity.setCuotaModerada(examenActualizado.getCuotaModerada());
            entity.setOtroConcepto(examenActualizado.getOtroConcepto());
            entity.setValorConcepto(examenActualizado.getValorConcepto());
            entity.setValorTotal(examenActualizado.getValorTotal());
            entity.setEstado(examenActualizado.getEstado());


            return mapToDto(examenRepository.save(entity));
        }).orElse(null);
    }

    public ExamenDto obtenerPorId(Long id) {
        return examenRepository.findById(id)
                .map(entity -> {
                    ExamenDto dto = mapToDto(entity);

                    // 🔹 Buscar paciente (si existe)
                    if (entity.getIdPaciente() != null) {
                        pacienteRepository.findById(entity.getIdPaciente()).ifPresent(paciente -> {
                            dto.setNombrePaciente(paciente.getNombrePaciente() + " " + paciente.getApellidoPaciente());
                            dto.setTipoIdentificacion(paciente.getTipoIdentificacion());
                            dto.setIdentificacion(paciente.getIdentificacion());
                            dto.setEdad(paciente.getEdadPaciente());
                            dto.setSexo(paciente.getSexoPaciente());
                            dto.setDireccion(paciente.getDireccion());
                            dto.setTelefono(paciente.getTelefono());
                            dto.setEmail(paciente.getEmail());
                        });
                    }

                    // 🔹 Buscar estudio (si existe)
                    if (entity.getIdEstudio() != null) {
                        estudioRepository.findById(entity.getIdEstudio()).ifPresent(estudio -> {
                            dto.setTipoEstudio(estudio.getTipoEstudio());
                            dto.setDescripcion(estudio.getDescripcion());
                            dto.setTextoNormal(estudio.getTextoNormal());
                        });
                    } else {
                        // Valores por defecto si no hay estudio
                        dto.setTipoEstudio(entity.getTipoEstudioEx() != null ? entity.getTipoEstudioEx() : "");
                        dto.setDescripcion(entity.getDesEstudio() != null ? entity.getDesEstudio() : "");
                        dto.setTextoNormal("");
                    }

                    // 🔹 Buscar empresa (si existe)
                    if (entity.getIdEmpresa() != null) {
                        empresaRepository.findById(entity.getIdEmpresa()).ifPresent(empresa -> {
                            dto.setNombreEmpresa(empresa.getNombreEmpresa());
                            dto.setTipoEmpresa(empresa.getTipoEmpresa());
                            dto.setCodTarifa(empresa.getCodTarifa());
                        });
                    }

                    return dto;
                })
                .orElse(null);
    }


    public List<ExamenExportarProjection> exportar(String fechaInicio, String fechaFin, String empresa, String tipoEstudio) {
        return examenRepository.exportarExamenes(fechaInicio, fechaFin, empresa, tipoEstudio);
    }
}

