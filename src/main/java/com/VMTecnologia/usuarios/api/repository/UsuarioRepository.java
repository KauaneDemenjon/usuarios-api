package com.VMTecnologia.usuarios.api.repository;
import com.VMTecnologia.usuarios.api.model.Usuario;
import com.VMTecnologia.usuarios.api.model.dto.UsuarioDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


public interface UsuarioRepository extends JpaRepository<Usuario, String> {
    Usuario findByEmail (String email);
    Usuario findById (Long id);
    boolean existsByEmail(String email);

    @Query("""
        SELECT u FROM Usuario u
        WHERE  (:nome IS NULL OR LOWER(u.nome) LIKE LOWER(CONCAT('%', :nome, '%')))
        AND (:email IS NULL OR LOWER(u.email) LIKE LOWER(CONCAT('%', :email, '%')))
        """)
    Page<UsuarioDTO> filtrarUsuarios(
            @Param("nome") String nome,
            @Param("email") String email,
            Pageable pageable
    );

}
