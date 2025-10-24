package consultorio.repository;


import consultorio.entity.EmpleadoEntity;
import consultorio.entity.EstudioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EstudioRepository extends JpaRepository<EstudioEntity, Long> {

    Optional<EstudioEntity> findByDescripcion(String descripcion);

    List<EstudioEntity> findAllByOrderByIdEstudioDesc();
    boolean existsByDescripcion(String descripcion);

}
