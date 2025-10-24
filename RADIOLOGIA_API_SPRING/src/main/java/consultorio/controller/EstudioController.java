package consultorio.controller;

import consultorio.dto.EmpresasDto;
import consultorio.dto.EstudiosDto;
import consultorio.entity.EstudioEntity;
import consultorio.repository.EstudioRepository;
import consultorio.service.EstudioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estudio")
public class EstudioController {

    @Autowired
    private EstudioService estudioService;

    @Autowired
    private EstudioRepository estudioRepository;

    @GetMapping
    public List<EstudiosDto> listar() {
        return estudioService.listar();
    }

    @PutMapping("/{id}")
    public ResponseEntity<EstudiosDto> editar(@PathVariable Long id, @RequestBody EstudioEntity estudio) {
        EstudiosDto dto = estudioService.editar(id, estudio);
        return dto != null ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
    }

//    @PostMapping
//    public ResponseEntity<EstudiosDto> guardar(@RequestBody EstudioEntity estudio) {
//        return ResponseEntity.status(HttpStatus.CREATED).body(estudioService.guardar(estudio));
//    }
@PostMapping
public ResponseEntity<?> guardar(@RequestBody EstudioEntity estudio) {
    try {
        EstudioEntity guardado = estudioRepository.save(estudio);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);

    } catch (DataIntegrityViolationException ex) {
        // ⚠️ Duplicado (restricción UNIQUE en la BD)
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body("El estudio '" + estudio.getDescripcion() + "' ya está registrado.");
    } catch (Exception ex) {
        // ⚠️ Otros errores
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error inesperado: " + ex.getMessage());
    }
}

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        estudioService.eliminar(id);
        return ResponseEntity.ok("Empresa eliminada");
    }

    @GetMapping("/buscar")
    public ResponseEntity<EstudiosDto> buscarEmpresa(
            @RequestParam(required = false) Long id,
            @RequestParam(required = false) String nombre) {

        EstudiosDto dto = estudioService.buscarPorIdONombre(id, nombre);

        return dto != null ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
    }
    @PostMapping("/obtener-crear")
    public ResponseEntity<EstudiosDto> obtenerOCrear(@RequestBody EstudioEntity estudio) {
        EstudiosDto dto = estudioService.obtenerOCrear(
                estudio.getDescripcion(),
                estudio.getTipoEstudio(),
                estudio.getValor(),
                estudio.getTextoNormal()
        );
        return ResponseEntity.ok(dto);
    }

}
