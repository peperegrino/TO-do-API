package Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Entity.Tarefa;
@Repository
public interface Tarefarepository  extends JpaRepository<Tarefa, Long>{


}
