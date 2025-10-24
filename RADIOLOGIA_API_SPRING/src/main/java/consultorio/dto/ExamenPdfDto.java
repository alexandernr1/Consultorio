package consultorio.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ExamenPdfDto {

    private String nombrePaciente;
    private String identificacion;
    private String edad;
    private String sexo;
    private String telefono;

    private String tipoEstudio;
    private String descripcionEstudio;

    private String nombreEmpresa;
    private String tipoEmpresa;

    private String consecutivo;
    private LocalDateTime fecha;
    private BigDecimal valorTotal;
}
