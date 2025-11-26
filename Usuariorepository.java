package Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Entity.Usuario;
@Repository
public interface Usuariorepository  extends JpaRepository<Usuario, Long>{

	
	
}
