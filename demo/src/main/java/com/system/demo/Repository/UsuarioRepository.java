package com.system.demo.Repository;
import com.system.demo.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;


public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Método personalizado para buscar por nombre de usuario
    Usuario findByUsername(String username);
}
