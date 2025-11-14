package org.ibarra.catastro.resource;

import jakarta.servlet.http.HttpServletResponse;
import org.ibarra.catastro.dto.Token;
import org.ibarra.catastro.dto.UsuarioInicioSesion;
import org.ibarra.catastro.services.SeguridadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/seguridad")
public class Seguridad {

    @Autowired
    private SeguridadService seguridadService;

    @PostMapping(path = "login")
    public ResponseEntity<Token> reporte(@RequestBody UsuarioInicioSesion data, HttpServletResponse response) {
        try {
            return new ResponseEntity(seguridadService.login(data), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity(null, HttpStatus.OK);

    }
}
