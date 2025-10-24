package consultorio.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "empleado")
public class EmpleadoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_empleado")
    private Long idEmpleado;

    private String nombres;
    private String apellidos;
    private String tipodocumento;
    private String documento;
    private String telefono;
    private String email;
    private String direccion;

    private String usuario;
    private String contrasena;
    private String rol;
    private String estado;
}

