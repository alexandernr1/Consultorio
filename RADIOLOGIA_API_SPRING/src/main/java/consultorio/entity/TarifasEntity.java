package consultorio.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "tarifa")
public class TarifasEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tarifa")
    public Long idTarifa;

    @Column(name = "tipo_tarifa")
    public String tipoTarifa;

    public String descripcion;
}
