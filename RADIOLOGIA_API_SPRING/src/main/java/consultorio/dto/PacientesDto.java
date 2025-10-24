

package consultorio.dto;

import lombok.Data;

@Data
public class PacientesDto {

    public Long idPaciente;
    public String nombrePaciente;
    public String apellidoPaciente;
    public String tipoIdentificacion;
    public String identificacion;
    public String edadPaciente;
    public String sexoPaciente;
    public String direccion;
    public String telefono;
    public String email;


}
