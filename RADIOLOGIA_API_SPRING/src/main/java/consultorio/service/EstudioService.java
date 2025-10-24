package consultorio.service;


import consultorio.dto.EmpresasDto;
import consultorio.dto.EstudiosDto;
import consultorio.entity.EmpresasEntity;
import consultorio.entity.EstudioEntity;
import consultorio.repository.EstudioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EstudioService {

    @Autowired
    private EstudioRepository estudioRepository;

    public List<EstudiosDto> listar() {
        return estudioRepository.findAllByOrderByIdEstudioDesc().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    public EstudiosDto guardar(EstudioEntity estudio) {
        // Validar si ya existe por descripción
        if (estudioRepository.existsByDescripcion(estudio.getDescripcion())) {
            throw new IllegalArgumentException("El estudio ya está registrado");
        }
        return mapToDto(estudioRepository.save(estudio));
    }

    public void eliminar(Long id) {
        estudioRepository.deleteById((long) id.intValue());
    }

    private EstudiosDto mapToDto(EstudioEntity entity) {
        EstudiosDto dto = new EstudiosDto();

        dto.setIdEstudio(entity.getIdEstudio());
        dto.setTipoEstudio(entity.getTipoEstudio());
        dto.setDescripcion(entity.getDescripcion());
        dto.setTextoNormal(entity.getTextoNormal());
        dto.setValor(entity.getValor());

        return dto;
    }

    public EstudiosDto editar(Long id, EstudioEntity estudioActualizado) {
        return estudioRepository.findById((long) id.intValue()).map(entity -> {

            entity.setIdEstudio(estudioActualizado.getIdEstudio());
            entity.setTipoEstudio(estudioActualizado.getTipoEstudio());
            entity.setDescripcion(estudioActualizado.getDescripcion());
            entity.setTextoNormal(estudioActualizado.getTextoNormal());
            entity.setValor(estudioActualizado.getValor());

            return mapToDto(estudioRepository.save(entity));
        }).orElse(null);
    }

    public EstudiosDto buscarPorId(Long id) {
        return estudioRepository.findById(id)
                .map(emp -> new EstudiosDto(
                        emp.getIdEstudio(),
                        emp.getDescripcion(),
                        emp.getTipoEstudio()
                ))
                .orElse(null);
    }

    public EstudiosDto buscarPorNombre(String descripcion) {
        Optional<EstudioEntity> estudioOpt = estudioRepository.findByDescripcion(descripcion);

        return estudioOpt.map(estudio -> {
            EstudiosDto dto = new EstudiosDto();
            dto.setIdEstudio(estudio.getIdEstudio());
            dto.setTipoEstudio(estudio.getTipoEstudio());
            dto.setTextoNormal(estudio.getTextoNormal());

            return dto;
        }).orElse(null);
    }

    public EstudiosDto buscarPorIdONombre(Long id, String descripcion) {
        if (id != null && id > 0) {
            return buscarPorId(id);
        } else if (descripcion != null && !descripcion.isBlank()) {
            return buscarPorNombre(descripcion.trim());
        }
        return null;
    }
    public EstudiosDto obtenerOCrear(String descripcion, String tipoEstudio, BigDecimal valor, String textoNormal) {
        Optional<EstudioEntity> estudioOpt = estudioRepository.findByDescripcion(descripcion);

        if (estudioOpt.isPresent()) {
            return mapToDto(estudioOpt.get());
        }

        // Crear nuevo si no existe
        EstudioEntity nuevo = new EstudioEntity();
        nuevo.setDescripcion(descripcion);
        nuevo.setTipoEstudio(tipoEstudio);
        nuevo.setValor(valor);
        nuevo.setTextoNormal(textoNormal);

        EstudioEntity guardado = estudioRepository.save(nuevo);
        return mapToDto(guardado);
    }

}
