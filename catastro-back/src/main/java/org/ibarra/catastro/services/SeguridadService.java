package org.ibarra.catastro.services;

import org.ibarra.catastro.dto.Token;
import org.ibarra.catastro.dto.UsuarioInicioSesion;
import org.springframework.stereotype.Service;

@Service
public class SeguridadService {

    public Token login(UsuarioInicioSesion usuarioInicioSesion) {
        try {
            return new Token(null);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new Token(null);
    }
}
