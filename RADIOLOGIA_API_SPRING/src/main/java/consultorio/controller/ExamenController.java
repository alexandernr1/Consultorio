package consultorio.controller;

import consultorio.dto.ExamenDto;
import consultorio.entity.ExamenEntity;
import consultorio.projection.ExamenExportarProjection;
import consultorio.service.ExamenService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/examen")
public class ExamenController {

    private final ExamenService examenService;

    public ExamenController(ExamenService examenService) {
        this.examenService = examenService;
    }

    @GetMapping("/detallados")
    public List<ExamenDto> listarExamenesDetallados() {
        return examenService.listarExamenesDetallados();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExamenDto> editar(@PathVariable Long id, @RequestBody ExamenEntity examen) {
        ExamenDto dto = examenService.editar(id, examen);
        return dto != null ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<ExamenDto> guardar(@RequestBody ExamenEntity examen) {
        return ResponseEntity.status(HttpStatus.CREATED).body(examenService.guardar(examen));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        examenService.eliminar(id);
        return ResponseEntity.ok("Examen eliminada");
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExamenDto> obtenerPorId(@PathVariable Long id) {
        ExamenDto examen = examenService.obtenerPorId(id);
        if (examen != null) {
            return ResponseEntity.ok(examen);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/exportar")
    public ResponseEntity<List<ExamenExportarProjection>> exportar(
            @RequestParam String fechaInicio,
            @RequestParam String fechaFin,
            @RequestParam String empresa,
            @RequestParam String tipoEstudio
    ) {
        return ResponseEntity.ok(
                examenService.exportar(fechaInicio, fechaFin, empresa, tipoEstudio)
        );
    }

}

