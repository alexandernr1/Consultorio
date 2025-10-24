package consultorio.controller;


import consultorio.dto.TarifasDto;
import consultorio.dto.TarifasEstudioDto;
import consultorio.entity.TarifaEstudioEntity;
import consultorio.entity.TarifasEntity;
import consultorio.service.TarifaEstudioService;
import consultorio.service.TarifaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tarifa")

public class TarifasController {

    @Autowired
    private TarifaService tarifaService;

    @GetMapping
    public List<TarifasDto> listar() {
        return tarifaService.listar();
    }

    @PutMapping("/{id}")
    public ResponseEntity<TarifasDto> editar(@PathVariable Long id, @RequestBody TarifasEntity tarifas) {
        TarifasDto dto = tarifaService.editar(id, tarifas);
        return dto != null ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<TarifasDto> guardar(@RequestBody TarifasEntity tarifas) {
        return ResponseEntity.status(HttpStatus.CREATED).body(tarifaService.guardar(tarifas));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        tarifaService.eliminar(id);
        return ResponseEntity.ok("Empresa eliminada");
    }
}
