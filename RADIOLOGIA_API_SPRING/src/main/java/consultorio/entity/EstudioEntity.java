package consultorio.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Entity
@Table(name = "estudio")

public class EstudioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_estudio")
    public Long idEstudio;

    @Column(name = "tipo_estudio")
    public String tipoEstudio;

    public String descripcion;
    @Lob
    @Column(name = "texto_normal", columnDefinition = "LONGTEXT")
    private String textoNormal;

    public BigDecimal valor;
}
