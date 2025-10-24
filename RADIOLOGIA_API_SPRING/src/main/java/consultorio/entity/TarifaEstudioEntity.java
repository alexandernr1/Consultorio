package consultorio.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;


@Data
@Entity
@Table(name = "tarifa_estudio")
public class TarifaEstudioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tarifa_estudio")
    private Long idTarifaEstudio;

    @Column(name = "tipo_estudio")
    private String tipoEstudio;

    @Column(name = "des_estudio")
    private String desEstudio;

    @Column(name = "tipo_tarifa")
    private String tipoTarifa;

    private BigDecimal valor;
}

