package consultorio.service;


import consultorio.dto.EmpresasDto;
import consultorio.entity.EmpresasEntity;
import consultorio.repository.EmpresaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmpresasService {

    @Autowired
    private EmpresaRepository empresaRepository;

    public List<EmpresasDto> listar() {
        return empresaRepository.findAllByOrderByIdEmpresaDesc()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public EmpresasDto guardar(EmpresasEntity empresa) {
        return mapToDto(empresaRepository.save(empresa));
    }

    public void eliminar(Long id) {
        empresaRepository.deleteById((long) id.intValue());
    }

    private EmpresasDto mapToDto(EmpresasEntity entity) {
        EmpresasDto dto = new EmpresasDto();
        dto.setIdEmpresa(entity.getIdEmpresa());
        dto.setNombreEmpresa(entity.getNombreEmpresa());
        dto.setTipoEmpresa(entity.getTipoEmpresa());
        dto.setCodTarifa(entity.getCodTarifa());

        return dto;
    }

    public EmpresasDto editar(Long id, EmpresasEntity empresaActualizada) {
        return empresaRepository.findById((long) id.intValue()).map(entity -> {

            entity.setIdEmpresa(empresaActualizada.getIdEmpresa());
            entity.setNombreEmpresa(empresaActualizada.getNombreEmpresa());
            entity.setTipoEmpresa(empresaActualizada.getTipoEmpresa());
            entity.setCodTarifa(empresaActualizada.getCodTarifa());

            return mapToDto(empresaRepository.save(entity));
        }).orElse(null);
    }

    public EmpresasDto buscarPorId(Long id) {
        return empresaRepository.findById(id)
                .map(emp -> new EmpresasDto(
                        emp.getIdEmpresa(),
                        emp.getNombreEmpresa(),
                        emp.getTipoEmpresa(),
                        emp.getCodTarifa()
                ))
                .orElse(null);
    }

    public EmpresasDto buscarPorNombre(String nombre) {
        Optional<EmpresasEntity> empresaOpt = empresaRepository.findByNombreEmpresa(nombre);

        return empresaOpt.map(empresa -> {
            EmpresasDto dto = new EmpresasDto();
            dto.setIdEmpresa(empresa.getIdEmpresa());
            dto.setNombreEmpresa(empresa.getNombreEmpresa());
            dto.setTipoEmpresa(empresa.getTipoEmpresa());
            dto.setCodTarifa(empresa.getCodTarifa());
            return dto;
        }).orElse(null);
    }

    public EmpresasDto buscarPorIdONombre(Long id, String nombre) {
        if (id != null && id > 0) {
            return buscarPorId(id);
        } else if (nombre != null && !nombre.isBlank()) {
            return buscarPorNombre(nombre.trim());
        }
        return null;
    }
}
