package com.peluqueria.usuario.service;

import com.peluqueria.usuario.model.Usuario;
import com.peluqueria.usuario.dto.DTOUsuario;
import com.peluqueria.usuario.dto.DTOUsuarioVerificado;
import com.peluqueria.usuario.repository.IUsuarioRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService implements IUsuarioService{
    
   
    private final IUsuarioRepository usuarioRepo;
    private final  PasswordEncoder passwordEncoder; // inyectado desde SecurityConfig
    
    
    @Override
    public List<Usuario> getUsuarios() {
        return usuarioRepo.findAll();
    }

    @Override
    public void saveUsuario(Usuario user) {
         // Encriptar la contraseña antes de guardar
        user.setClave(passwordEncoder.encode(user.getClave()));
        
        usuarioRepo.save(user);
    }     

    @Override
    public Usuario findUsuario(Long id) {
        return usuarioRepo.findById(id).orElse(null);
    }
    
    @Override
    public Usuario findUsuarioByCedula(String cedula) {
        return usuarioRepo.findByCedula(cedula).orElse(null);
    }

    @Override
    public Usuario editUsuario(Long id, Usuario user) {
        this.saveUsuario(user);
        Usuario usuarioEditado = this.findUsuario(id);
       
        return usuarioEditado;
    }

    @Override
    public void deleteUsuario(Long id) {
        usuarioRepo.deleteById(id);
    }
    
    
}
