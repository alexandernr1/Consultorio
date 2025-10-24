package consultorio.repository;

import consultorio.entity.EmpleadoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmpleadoRepository extends JpaRepository<EmpleadoEntity, Integer> {
    EmpleadoEntity findByDocumento(String documento);

    @Query("SELECT e FROM EmpleadoEntity e WHERE e.usuario = :usuario AND e.contrasena = :contrasena")
    EmpleadoEntity login(@Param("usuario") String usuario, @Param("contrasena") String contrasena);

    EmpleadoEntity findByUsuarioAndContrasena(String usuario, String contrasena);

    List<EmpleadoEntity> findAllByOrderByIdEmpleadoDesc();

}

