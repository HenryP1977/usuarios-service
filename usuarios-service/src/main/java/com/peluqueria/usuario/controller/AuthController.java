package com.peluqueria.usuario.controller;

import com.peluqueria.usuario.dto.DTOUsuario;
import com.peluqueria.usuario.model.Usuario;
import com.peluqueria.usuario.security.jwt.JwtUtils;
import com.peluqueria.usuario.service.IUsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final IUsuarioService usuarioServ;
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils; // utilidad para generar JWT

    // Registro de usuario
    @PostMapping("/register")
    public String register(@RequestBody Usuario user) {
        usuarioServ.saveUsuario(user);
        
        return "Usuario registrado con éxito"; 
    }

    // Login de usuario (genera JWT)
    @PostMapping("/login")
    public String login(@RequestBody DTOUsuario dto) {
        // Autentica el usuario con Spring Security
        Authentication auth = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(dto.getCedula(), dto.getClave())
        );

        // Genera JWT
        String token = jwtUtils.generateToken(auth);

        return token;
    }
}
