package consultorio.controller;

import consultorio.dto.EmpleadoDto;
import consultorio.entity.EmpleadoEntity;
import consultorio.repository.EmpleadoRepository;
import consultorio.service.EmpleadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {

    @Autowired
    private EmpleadoService empleadoService;

    @GetMapping
    public List<EmpleadoDto> listar() {
        return empleadoService.listar();
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String usuario = body.get("usuario");
        String contrasena = body.get("contrasena");

        EmpleadoDto empleado = empleadoService.login(usuario, contrasena);

        if (empleado == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Usuario o contraseña incorrectos o usuario inactivo");
        }

        return ResponseEntity.ok(empleado);
    }


    @Autowired
    private EmpleadoRepository empleadoRepository;

    @GetMapping("/usuarios")
    public List<String> obtenerUsuarios() {
        return empleadoRepository.findAll()
                .stream()
                .map(EmpleadoEntity::getUsuario) // aquí usas el getter del campo usuario
                .collect(Collectors.toList());
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmpleadoDto> editar(@PathVariable Long id, @RequestBody EmpleadoEntity empleado) {
        EmpleadoDto dto = empleadoService.editar(id, empleado);
        return dto != null ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<EmpleadoDto> guardar(@RequestBody EmpleadoEntity empleado) {
        return ResponseEntity.status(HttpStatus.CREATED).body(empleadoService.guardar(empleado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        empleadoService.eliminar(id);
        return ResponseEntity.ok("Empleado eliminado");
    }

}
