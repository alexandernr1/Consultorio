package consultorio.repository;

import consultorio.entity.EmpleadoEntity;
import consultorio.entity.EmpresasEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmpresaRepository extends JpaRepository<EmpresasEntity, Long> {
    Optional<EmpresasEntity> findByNombreEmpresa(String nombreEmpresa);

    List<EmpresasEntity> findAllByOrderByIdEmpresaDesc();
}
