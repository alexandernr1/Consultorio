package consultorio.controller;


import consultorio.dto.TarifasEstudioDto;
import consultorio.entity.TarifaEstudioEntity;
import consultorio.service.TarifaEstudioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("api/tarifa_estudio")
public class TarifaEstudioController {

    @Autowired
    private TarifaEstudioService tarifaEstudioService;

    @GetMapping
    public List<TarifasEstudioDto> listar() {
        return tarifaEstudioService.listar();
    }

    @PutMapping("/{id}")
    public ResponseEntity<TarifasEstudioDto> editar(@PathVariable Long id, @RequestBody TarifaEstudioEntity tarifasEstudio) {
        TarifasEstudioDto dto = tarifaEstudioService.editar(id, tarifasEstudio);
        return dto != null ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<TarifasEstudioDto> guardar(@RequestBody TarifaEstudioEntity tarifaEstudio) {
        return ResponseEntity.status(HttpStatus.CREATED).body(tarifaEstudioService.guardar(tarifaEstudio));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        tarifaEstudioService.eliminar(id);
        return ResponseEntity.ok("Empresa eliminada");
    }
}
