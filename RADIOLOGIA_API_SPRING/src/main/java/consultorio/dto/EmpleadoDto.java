

package consultorio.dto;

import lombok.Data;

@Data
public class EmpleadoDto {
    private Long idEmpleado;
    private String nombres;
    private String apellidos;
    private String tipodocumento;
    private String documento;
    private String telefono;
    private String direccion;
    private String email;

    private String usuario;
    private String contrasena;
    private String rol;
    private String estado;


}

