package consultorio.controller;


import consultorio.dto.EmpresasDto;
import consultorio.entity.EmpresasEntity;
import consultorio.service.EmpresasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/empresa")

public class EmpresasController {

    @Autowired
    private EmpresasService empresasService;

    @GetMapping
    public List<EmpresasDto> listar() {
        return empresasService.listar();
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmpresasDto> editar(@PathVariable Long id, @RequestBody EmpresasEntity empresa) {
        EmpresasDto dto = empresasService.editar(id, empresa);
        return dto != null ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<EmpresasDto> guardar(@RequestBody EmpresasEntity empresa) {
        return ResponseEntity.status(HttpStatus.CREATED).body(empresasService.guardar(empresa));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        empresasService.eliminar(id);
        return ResponseEntity.ok("Empresa eliminada");
    }


    @GetMapping("/buscar")
    public ResponseEntity<EmpresasDto> buscarEmpresa(
            @RequestParam(required = false) Long id,
            @RequestParam(required = false) String nombre) {

        EmpresasDto dto = empresasService.buscarPorIdONombre(id, nombre);

        return dto != null ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
    }


}
