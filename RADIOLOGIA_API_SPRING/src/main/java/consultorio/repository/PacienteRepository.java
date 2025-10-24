package consultorio.repository;

import consultorio.entity.EmpleadoEntity;
import consultorio.entity.PacientesEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PacienteRepository extends JpaRepository<PacientesEntity, Long> {

    List<PacientesEntity> findAllByOrderByIdPacienteDesc();
    PacientesEntity findByIdentificacion(String identificacion);
}
