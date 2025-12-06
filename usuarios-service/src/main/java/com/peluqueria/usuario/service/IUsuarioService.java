package com.peluqueria.usuario.service;

import com.peluqueria.usuario.model.Usuario;
import java.util.List;

public interface IUsuarioService {
    
    public List<Usuario> getUsuarios();

    public void saveUsuario(Usuario user);

    public void deleteUsuario(Long id);

    public Usuario findUsuario(Long id);
    
    public Usuario findUsuarioByCedula(String cedula);

    public Usuario editUsuario (Long id, Usuario user);
    
    
}
