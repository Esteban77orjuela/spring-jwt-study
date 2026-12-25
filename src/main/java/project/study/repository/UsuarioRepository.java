package project.study.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import project.study.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long > {
}
