package Sistema.de.reservas.demo.Repositorios;

import Sistema.de.reservas.demo.Modelos.usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface repo_usuario extends JpaRepository<usuario, Integer> {
}
