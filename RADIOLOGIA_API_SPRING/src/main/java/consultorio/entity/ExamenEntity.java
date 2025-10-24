package consultorio.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "examen")
public class ExamenEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_examen")
    private Long idExamen;

    @Column(name = "id_paciente")
    private Long idPaciente;

    @Column(name = "id_empleado")
    private Long idEmpleado;

    @Column(name = "id_empresa")
    private Long idEmpresa;

    @Column(name = "id_estudio")
    private Long idEstudio;

    @Column(name = "consecutivo")
    private String consecutivo;

    @Column(name = "fecha")
    private LocalDateTime fecha;

    @Column(name = "tipoestudioex")
    private String tipoEstudioEx;

    @Column(name = "desestudio")
    private String desEstudio;

    @Lob
    @Column(name = "diagnostico", columnDefinition = "LONGTEXT")
    private String diagnostico;

    @Column(name = "valor_estudio")
    private BigDecimal valorEstudio;

    @Column(name = "porcentaje")
    private BigDecimal porcentaje;

    @Column(name = "descuento")
    private BigDecimal descuento;

    @Column(name = "cuota_moderada")
    private BigDecimal cuotaModerada;

    @Column(name = "otro_concepto")
    private String otroConcepto;

    @Column(name = "valor_concepto")
    private BigDecimal valorConcepto;

    @Column(name = "valor_total")
    private BigDecimal valorTotal;

    @Column(name = "estado")
    private String estado;
}
