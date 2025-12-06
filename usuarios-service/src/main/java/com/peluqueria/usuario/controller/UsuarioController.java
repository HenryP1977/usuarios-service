package com.peluqueria.usuario.controller;

import com.peluqueria.usuario.model.Usuario;
import com.peluqueria.usuario.service.IUsuarioService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usuarios-service/")
public class UsuarioController {
    
    @Autowired
    private IUsuarioService usuarioServ;
    
       
    //3- traer todos los usuarios
    @GetMapping ("traer")
    public List<Usuario> traerUsuarios () {
        return usuarioServ.getUsuarios();
       
    }
    
    //4- Eliminar un usuario
    @DeleteMapping("borrar/{id}")
    public String deleteUsuario(@PathVariable Long id) {
        usuarioServ.deleteUsuario(id);
        
        return "El usuario fue eliminado correctamente";
    }
    
    //5- Editar un usuario
    @PutMapping ("editar/{id_original}")
    public Usuario editUsuario (@PathVariable Long id_original,
                                 @RequestBody Usuario usuarioEditar) {
      
       return usuarioServ.editUsuario(id_original, usuarioEditar);
       

    }
       
   //6- obtener un usuario en particular 
     @GetMapping ("traer/{id}")
    public Usuario traerUsuario (@PathVariable Long id) {
        return usuarioServ.findUsuario(id);
    }
    
    //7- obtener un usuario por cedula 
     @GetMapping ("traerbycedula{cedula}")
    public Usuario traerUsuario (@RequestParam String cedula) {
        return usuarioServ.findUsuarioByCedula(cedula);
    }
    
    


}
