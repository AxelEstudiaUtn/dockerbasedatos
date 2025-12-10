
package proyecto.docker.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import proyecto.docker.model.Persona;
import proyecto.docker.service.IPersonaService;


@RestController
public class PersonaController {
 
   @Autowired
   private IPersonaService persoServi;
   
   @GetMapping("/personas/traer")
   public List<Persona>getPersonas(Persona perso){
      
   return persoServi.getPersonas();
   }
   
   
   @PostMapping("/personas/save")
   public String savePersona(@RequestBody Persona perso){
   
   persoServi.savePersona(perso);
       
   return "Creado con exito/save";
   }
   
   @DeleteMapping("/personas/delete/{id}")
   public String deletePersona(@PathVariable Long id ){
   
       persoServi.deletePersona(id);
   
   return "Persona eliminada";
   }
   
   @PutMapping("Personas/edit")
   public Persona editPersona(@RequestBody Persona pe){
   
   persoServi.editPersona(pe);
   
   return persoServi.findPersona(pe.getId());
   }
    
}
