package consultorio.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "paciente")
public class PacientesEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_paciente")
    public Long idPaciente;

    @Column(name = "nombre_paciente")
    public String nombrePaciente;

    @Column(name = "apellido_paciente")
    public String apellidoPaciente;

    @Column(name = ("tipo_identificacion"))
    public String tipoIdentificacion;

    public String identificacion;

    @Column(name = "edad_paciente")
    public String edadPaciente;

    @Column(name = "sexo_paciente")
    public String sexoPaciente;

    public String direccion;
    public String telefono;
    public String email;
}
