
package proyecto.docker.service;

import java.util.List;
import proyecto.docker.model.Persona;

public interface IPersonaService {
 
//metodo para traer todas las personas
 public List<Persona>getPersonas();
   
//metodo para guardar persona
 public void savePersona(Persona perso);
 
 //metodo para eliminar
 public void deletePersona(Long id);
 
 //metodo para traer una persona
 public Persona findPersona(Long id);
 
 //metodo para editar una persona
 public void editPersona(Persona perso);
    
}
