package Sistema.de.reservas.demo.Repositorios;

import Sistema.de.reservas.demo.Modelos.ruta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface repo_ruta extends JpaRepository<ruta, Integer> {
}
