package consultorio.service;


import consultorio.dto.TarifasEstudioDto;
import consultorio.entity.TarifaEstudioEntity;
import consultorio.repository.TarifaEstudioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.stream.Collectors;

@Service
public class TarifaEstudioService {

    @Autowired
    private TarifaEstudioRepository tarifaEstudioRepository;

    public List<TarifasEstudioDto> listar() {
        return tarifaEstudioRepository.findAllByOrderByIdTarifaEstudioDesc()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public TarifasEstudioDto guardar(TarifaEstudioEntity tarifaEstudio) {
        return mapToDto(tarifaEstudioRepository.save(tarifaEstudio));
    }

    public void eliminar(Long id) {
        tarifaEstudioRepository.deleteById((long) id.intValue());
    }

    private TarifasEstudioDto mapToDto(TarifaEstudioEntity entity) {

        TarifasEstudioDto dto = new TarifasEstudioDto();
        dto.setIdTarifaEstudio(entity.getIdTarifaEstudio());
        dto.setTipoEstudio(entity.getTipoEstudio());
        dto.setDesEstudio(entity.getDesEstudio());
        dto.setTipoTarifa(entity.getTipoTarifa());
        dto.setValor(entity.getValor());

        return dto;
    }

    public TarifasEstudioDto editar(Long id, TarifaEstudioEntity Actualizada) {
        return tarifaEstudioRepository.findById((long) id.intValue()).map(entity -> {

            entity.setIdTarifaEstudio(Actualizada.getIdTarifaEstudio());
            entity.setTipoEstudio(Actualizada.getTipoEstudio());
            entity.setDesEstudio(Actualizada.getDesEstudio());
            entity.setTipoTarifa(Actualizada.getTipoTarifa());
            entity.setValor(Actualizada.getValor());

            return mapToDto(tarifaEstudioRepository.save(entity));
        }).orElse(null);
    }
}
