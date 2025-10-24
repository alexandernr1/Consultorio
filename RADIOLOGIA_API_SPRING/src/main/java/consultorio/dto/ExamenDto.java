

package consultorio.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ExamenDto {

    private Long idExamen;
    private Long idEmpleado;
    private Long idEstudio;
    private Long idPaciente;
    private Long idEmpresa;
    private String consecutivo;
    private LocalDateTime fecha; // o String si solo vas a mostrar
    private String tipoEstudioEx;
    private String desEstudio;
    private String diagnostico;
    private BigDecimal valorEstudio;
    private BigDecimal porcentaje;
    private BigDecimal descuento;
    private BigDecimal cuotaModerada;
    private String otroConcepto;
    private BigDecimal valorConcepto;
    private BigDecimal valorTotal;
    private String estado;

    // Datos del paciente
    private String nombrePaciente;
    private String apellidoPaciente;
    private String tipoIdentificacion;
    private String identificacion;
    private String edad;
    private String sexo;
    private String direccion;
    private String telefono;
    private String email;

    // Datos del estudio
    private String tipoEstudio;
    private String descripcion;
    private String textoNormal;

    // Datos de la empresa
    private String nombreEmpresa;
    private String tipoEmpresa;
    private String codTarifa;
}


