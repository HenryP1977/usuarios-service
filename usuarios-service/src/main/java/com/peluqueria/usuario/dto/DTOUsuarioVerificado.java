package com.peluqueria.usuario.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
public class DTOUsuarioVerificado {
    
    private String usuario;
    private boolean verificado;
    
}
