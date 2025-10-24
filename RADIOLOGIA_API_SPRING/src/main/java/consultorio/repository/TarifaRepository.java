package consultorio.repository;

import consultorio.entity.EmpleadoEntity;
import consultorio.entity.TarifasEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TarifaRepository extends JpaRepository<TarifasEntity, Long> {
    List<TarifasEntity> findAllByOrderByIdTarifaDesc();
}
