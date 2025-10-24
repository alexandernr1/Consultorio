package consultorio.entity;

import jakarta.persistence.*;
import lombok.Data;


@Data
@Entity
@Table(name = "empresa")
public class EmpresasEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_empresa")
    private Long idEmpresa;

    @Column(name = "nombre_empresa")
    private String nombreEmpresa;

    @Column(name = "tipo_empresa")
    private String tipoEmpresa;

    @Column(name = "cod_tarifa")
    private String codTarifa;
}
