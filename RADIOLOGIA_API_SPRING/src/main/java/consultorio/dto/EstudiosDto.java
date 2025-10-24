
package consultorio.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;


@Data
@AllArgsConstructor // ✅ Constructor con todos los parámetros
@NoArgsConstructor  // ✅ Constructor vacío
public class EstudiosDto {

    public Long idEstudio;
    public String tipoEstudio;
    public String descripcion;
    public String textoNormal;
    public BigDecimal valor;

    public EstudiosDto(Long idEstudio, String descripcion, String tipoEstudio) {
        this.idEstudio = idEstudio;
        this.descripcion = descripcion;
        this.tipoEstudio = tipoEstudio;
        this.textoNormal = "";

    }
}
