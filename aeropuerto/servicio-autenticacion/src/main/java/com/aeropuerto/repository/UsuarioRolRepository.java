package com.aeropuerto.repository;




import com.aeropuerto.entity.UsuarioRol;
import com.aeropuerto.entity.UsuariosRolId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface UsuarioRolRepository extends JpaRepository<UsuarioRol, UsuariosRolId> {


    @Query("""
    select r.nombre
    from UsuarioRol ur
    join ur.rol r
    where ur.usuario.id = :idUsuario
""")
    List<String> findRolesByUsuarioId(@Param("idUsuario") Long idUsuario);
}