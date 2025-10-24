package consultorio.controller;


import consultorio.dto.PacientesDto;
import consultorio.entity.PacientesEntity;
import consultorio.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/paciente")
public class PacientesController {


    @Autowired
    private PacienteService pacienteService;

    @GetMapping
    public List<PacientesDto> listar() {
        return pacienteService.listar();
    }

    @PutMapping("/{id}")
    public ResponseEntity<PacientesDto> editar(@PathVariable Long id, @RequestBody PacientesEntity estudio) {
        PacientesDto dto = pacienteService.editar(id, estudio);
        return dto != null ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> guardar(@RequestBody PacientesEntity paciente) {
        // Guarda el paciente y obtiene el DTO resultante
        PacientesDto nuevo = pacienteService.guardar(paciente);

        // Construir la respuesta
        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("idPaciente", nuevo.getIdPaciente());
        respuesta.put("mensaje", "Paciente guardado correctamente");

        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        pacienteService.eliminar(id);
        return ResponseEntity.ok("Empresa eliminada");
    }

    @GetMapping("/nombres")
    public List<String> obtenerNombresCompletos() {
        return pacienteService.obtenerNombresCompletosPacientes();
    }

    @GetMapping("/buscar")
    public ResponseEntity<PacientesEntity> buscarPacientePorNombreCompleto(@RequestParam String nombreCompleto) {
        try {
            PacientesEntity paciente = pacienteService.buscarPorNombreCompleto(nombreCompleto);
            if (paciente != null) {
                return ResponseEntity.ok(paciente);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }
    @GetMapping("/documento/{documento}")
    public ResponseEntity<PacientesEntity> buscarPorDocumento(@PathVariable String documento) {
        PacientesEntity paciente = pacienteService.buscarPorDocumento(documento);
        return paciente != null ? ResponseEntity.ok(paciente) : ResponseEntity.notFound().build();
    }

}
