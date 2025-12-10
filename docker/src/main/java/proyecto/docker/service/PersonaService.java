
package proyecto.docker.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import proyecto.docker.model.Persona;
import proyecto.docker.repository.IPersonaRepository;

@Service
public class PersonaService implements IPersonaService {

    @Autowired
    private IPersonaRepository persoRepo;
    
    
    
    
    @Override
    public List<Persona> getPersonas() {

    List<Persona>listaPersonas=persoRepo.findAll();
    return listaPersonas;
    }

    @Override
    public void savePersona(Persona perso) {
 
    persoRepo.save(perso);
        
    }

    @Override
    public void deletePersona(Long id) {

    persoRepo.deleteById(id);
        
    }

    @Override
    public Persona findPersona(Long id) {

    
    Persona per=persoRepo.findById(id).orElse(null); 
    return per ;
    }

    @Override
    public void editPersona(Persona pe) {

    this.savePersona(pe);
    }
    
}
