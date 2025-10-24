package consultorio.service;

import consultorio.dto.EmpleadoDto;
import consultorio.entity.EmpleadoEntity;
import consultorio.repository.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmpleadoService {

    @Autowired
    private EmpleadoRepository empleadoRepository;

    public List<EmpleadoDto> listar() {
        return empleadoRepository.findAllByOrderByIdEmpleadoDesc()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public EmpleadoDto guardar(EmpleadoEntity empleado) {
        return mapToDto(empleadoRepository.save(empleado));
    }

    public void eliminar(Long id) {
        empleadoRepository.deleteById(id.intValue());
    }

    public EmpleadoDto login(String usuario, String contrasena) {
        EmpleadoEntity entity = empleadoRepository.login(usuario, contrasena);

        if (entity == null) {
            return null; // usuario no existe
        }

        if (!"Activo".equalsIgnoreCase(entity.getEstado())) {
            return null; // usuario inactivo
        }

        return mapToDto(entity);
    }

    private EmpleadoDto mapToDto(EmpleadoEntity entity) {
        EmpleadoDto dto = new EmpleadoDto();
        dto.setIdEmpleado(Long.valueOf(entity.getIdEmpleado()));
        dto.setNombres(entity.getNombres());
        dto.setApellidos(entity.getApellidos());
        dto.setDocumento(entity.getDocumento());
        dto.setTipodocumento(entity.getTipodocumento());
        dto.setTelefono(entity.getTelefono());
        dto.setDireccion(entity.getDireccion());
        dto.setEmail(entity.getEmail());
        dto.setUsuario(entity.getUsuario());
        dto.setContrasena(entity.getContrasena());
        dto.setRol(entity.getRol());
        dto.setEstado(entity.getEstado());
        return dto;
    }

    public EmpleadoDto editar(Long id, EmpleadoEntity empleadoActualizado) {
        return empleadoRepository.findById(id.intValue()).map(entity -> {
            entity.setIdEmpleado(empleadoActualizado.getIdEmpleado());
            entity.setNombres(empleadoActualizado.getNombres());
            entity.setApellidos(empleadoActualizado.getApellidos());
            entity.setDocumento(empleadoActualizado.getDocumento());
            entity.setTipodocumento(empleadoActualizado.getTipodocumento());
            entity.setTelefono(empleadoActualizado.getTelefono());
            entity.setDireccion(empleadoActualizado.getDireccion());
            entity.setEmail(empleadoActualizado.getEmail());
            entity.setUsuario(empleadoActualizado.getUsuario());
            entity.setContrasena(empleadoActualizado.getContrasena());
            entity.setRol(empleadoActualizado.getRol());
            entity.setEstado(empleadoActualizado.getEstado());
            return mapToDto(empleadoRepository.save(entity));
        }).orElse(null);
    }


}



