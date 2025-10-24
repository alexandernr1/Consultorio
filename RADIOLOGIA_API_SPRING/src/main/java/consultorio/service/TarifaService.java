package consultorio.service;


import consultorio.dto.TarifasDto;
import consultorio.entity.TarifasEntity;
import consultorio.repository.TarifaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TarifaService {

    @Autowired
    private TarifaRepository tarifaRepository;

    public List<TarifasDto> listar() {
        return tarifaRepository.findAllByOrderByIdTarifaDesc().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    public TarifasDto guardar(TarifasEntity tarifas) {
        return mapToDto(tarifaRepository.save(tarifas));
    }

    public void eliminar(Long id) {
        tarifaRepository.deleteById((long) id.intValue());
    }

    private TarifasDto mapToDto(TarifasEntity entity) {
        TarifasDto dto = new TarifasDto();
        dto.setIdTarifa(entity.getIdTarifa());
        dto.setTipoTarifa(entity.getTipoTarifa());
        dto.setDescripcion(entity.getDescripcion());


        return dto;
    }

    public TarifasDto editar(Long id, TarifasEntity Actualizada) {
        return tarifaRepository.findById((long) id.intValue()).map(entity -> {

            entity.setIdTarifa(Actualizada.getIdTarifa());
            entity.setTipoTarifa(Actualizada.getTipoTarifa());
            entity.setDescripcion(Actualizada.getDescripcion());


            return mapToDto(tarifaRepository.save(entity));
        }).orElse(null);
    }
}
