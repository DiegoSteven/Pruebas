/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.app;

import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.Utils;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.util.logging.Logger;

/**
 * @author Angel Navarro
 */
@Named
@ApplicationScoped
public class AcesosFicha {

    private static final Logger LOG = Logger.getLogger(AcesosFicha.class.getName());

    private final Long tecnico_catastro = 66L;
    private final Long director_catastro = 68L;
    private final Long verificador = 174L;
    private final String EDITAR = "editar";
    private final String IMPRIMIR = "imprimir";
    private final String TRANSFERENCIA = "transferencia";
    private final String HISTORICO = "historico";

    @Inject
    private UserSession session;

    /**
     * @return true si el rol tiene habilitado la visualizacion, caso contrario false.
     */
    public Boolean ver() {
        // Para pruebas
        if(Utils.isEmpty(session.getRoles())){
            session.getRoles().add(9L);
        }
        if (session.getIsAdmin()) {
            return true;
        } else {
            if (session.getDepts().contains(2L)) {
                if (session.getRoles().contains(tecnico_catastro)) {
                    return true;
                } else if (session.getRoles().contains(director_catastro)) {
                    return true;
                } else if (session.getRoles().contains(verificador)) {
                    return true;
                }
            } else { // Solo ver los otros departamentos...
                return true;
            }
        }
        return true;
//        return session.getOpcionesFicha().contains(VER);
    }

    /**
     * @return
     */
    public Boolean editar() {
        if (session.getIsAdmin()) {
            return true;
        } else {
            if (session.getDepts().contains(2L)) {
                return session.getOpcionesFicha().contains(EDITAR);
            } else {
                return false;
            }
        }
    }

    /**
     * @return
     */
    public Boolean imprimir() {
        if (session.getIsAdmin()) {
            return true;
        } else {
//            if (session.getDepts().contains(2L)) {
            return session.getOpcionesFicha().contains(IMPRIMIR);
//            } else {
//                return false;
//            }
        }
    }

    /**
     * @return
     */
    public Boolean historico() {
        if (session.getIsAdmin()) {
            return true;
        } else {
            if (session.getDepts().contains(2L)) {
                return session.getOpcionesFicha().contains(HISTORICO);
            } else {
                return false;
            }
        }
    }


    /**
     * @return
     */
    public Boolean eliminar() {
        if (session.getIsAdmin()) {
            return true;
        } else {
            if (session.getDepts().contains(2L)) {
                if (session.getRoles().contains(tecnico_catastro)) {
                    return true;
                } else if (session.getRoles().contains(director_catastro)) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return false;
    }

    /**
     * @return
     */
    public Boolean cession() {
        if (session.getIsAdmin()) {
            return true;
        } else {
            if (session.getDepts().contains(2L)) {
                if (session.getRoles().contains(tecnico_catastro)) {
                    return true;
                } else if (session.getRoles().contains(director_catastro)) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return false;
    }

    /**
     * @return
     */
    public Boolean trasnferenciaDominio() {
        if (session.getIsAdmin()) {
            return true;
        } else {
            if (session.getDepts().contains(2L)) {
                return session.getOpcionesFicha().contains(TRANSFERENCIA);
            } else {
                return false;
            }
        }
    }


    /**
     * @return
     */
    public boolean getEsCatastro() {
        return session.getDepts().contains(2L) || session.getIsAdmin();
    }

}
