package Sistema.de.reservas.demo.Repositorios;

import Sistema.de.reservas.demo.Modelos.rol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface repo_rol extends JpaRepository<rol, Integer> {
}
