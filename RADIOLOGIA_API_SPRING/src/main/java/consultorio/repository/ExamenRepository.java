package consultorio.repository;


import consultorio.entity.ExamenEntity;
import consultorio.projection.ExamenExportarProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExamenRepository extends JpaRepository<ExamenEntity, Long> {

    @Query(value = """
            select e.id_examen as idExamen,
            e.id_empleado as idEmpleado,
            es.id_estudio as idEstudio, 
            p.id_paciente as idPaciente, 
            em.id_empresa as idEmpresa, 
            e.consecutivo,
            e.fecha,
            e.tipoestudioex as tipoEstudioEx,
            e.desestudio as desEstudio,
            e.diagnostico, 
            e.valor_estudio as valorEstudio,
            e.porcentaje, e.descuento,
            e.cuota_moderada as cuotaModerada, 
            e.otro_concepto as otroConcepto,
            e.valor_concepto as valorConcepto, 
            e.valor_total as valorTotal, 
            e.estado,
            p.nombre_paciente as nombrePaciente,
            p.apellido_paciente AS apellidoPaciente,
            p.tipo_identificacion as tipoIdentificacion,
            p.identificacion, p.edad_paciente as edad, 
            p.sexo_paciente as sexo,
            p.direccion, 
            p.telefono,
            p.email, 
            es.tipo_estudio as tipoEstudio, 
            es.descripcion, 
            es.texto_normal as textoNormal, 
            em.nombre_empresa as nombreEmpresa, 
            em.tipo_empresa as tipoEmpresa, 
            em.cod_tarifa as codTarifa
            from examen e
            left join paciente p on p.id_paciente = e.id_paciente
            left join estudio es on es.id_estudio = e.id_estudio
            left join empresa em on em.id_empresa = e.id_empresa
            order by e.id_examen desc
            """, nativeQuery = true)
    List<Object[]> obtenerExamenesDetallados();

    @Query(value = """
            SELECT 
                CONCAT(p.nombre_paciente, ' ', p.apellido_paciente) AS nombrePaciente,
                 DATE_FORMAT(e.fecha, '%Y-%m-%d %H:%i:%s') AS fecha,
                es.descripcion AS descripcion,
                em.nombre_empresa AS nombreEmpresa,
                es.tipo_estudio AS tipoEstudio,
                e.valor_estudio AS valorEstudio,
                e.porcentaje AS porcentaje,
                e.descuento AS descuento,
                e.cuota_moderada AS cuotaModerada,
                e.otro_concepto AS otroConcepto,
                e.valor_concepto AS valorConcepto,
                e.valor_total AS valorTotal
            FROM examen e
            INNER JOIN paciente p ON p.id_paciente = e.id_paciente
            INNER JOIN estudio es ON es.id_estudio = e.id_estudio
            INNER JOIN empresa em ON em.id_empresa = e.id_empresa
            WHERE DATE(e.fecha) BETWEEN :fechaInicio AND :fechaFin
              AND em.nombre_empresa = :empresa
              AND es.tipo_estudio = :tipoEstudio
            ORDER BY e.id_examen DESC
            """, nativeQuery = true)
    List<ExamenExportarProjection> exportarExamenes(
            @Param("fechaInicio") String fechaInicio,
            @Param("fechaFin") String fechaFin,
            @Param("empresa") String empresa,
            @Param("tipoEstudio") String tipoEstudio
    );
}
