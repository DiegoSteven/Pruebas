package com.modulo.catastro.beans.utils;

import com.modulo.catastro.lazy.LazyModelWS;
import com.modulo.catastro.models.BusquedaModel;
import com.modulo.catastro.models.session.Persona;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.SisVars;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.PrimeFaces;

import java.io.Serializable;

@Named
@ViewScoped
public class PersonaLazyMB implements Serializable {

    public static final long serialVersionUID = 1l;
    @Inject
    private UserSession us;
    private LazyModelWS<Persona> personaLazy;


    @PostConstruct
    public void initView() {
        personaLazy = new LazyModelWS<>(Persona[].class, new BusquedaModel("Persona"), us.getToken(), us.getNameUser(), SisVars.wsRecaudacion);
    }

    public void closePer(Persona p) {
        PrimeFaces.current().dialog().closeDynamic(p);
    }

    public LazyModelWS<Persona> getPersonaLazy() {
        return personaLazy;
    }

    public void setPersonaLazy(LazyModelWS<Persona> personaLazy) {
        this.personaLazy = personaLazy;
    }
}
