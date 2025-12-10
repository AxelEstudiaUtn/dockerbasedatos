package proyecto.docker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import proyecto.docker.model.Persona;

@Repository
public interface IPersonaRepository extends JpaRepository<Persona,Long>{
 
    
    
}
