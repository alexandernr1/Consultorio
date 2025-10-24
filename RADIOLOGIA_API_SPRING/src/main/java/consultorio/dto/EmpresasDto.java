

package consultorio.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor // ✅ Constructor con todos los parámetros
@NoArgsConstructor  // ✅ Constructor vacío
public class EmpresasDto {


    public Long idEmpresa;

    public String nombreEmpresa;

    public String tipoEmpresa;

    public String codTarifa;


}
