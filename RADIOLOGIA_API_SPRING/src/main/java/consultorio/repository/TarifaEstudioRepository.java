package consultorio.repository;


import consultorio.entity.EmpleadoEntity;
import consultorio.entity.TarifaEstudioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TarifaEstudioRepository extends JpaRepository<TarifaEstudioEntity, Long> {

    List<TarifaEstudioEntity> findAllByOrderByIdTarifaEstudioDesc();

}
