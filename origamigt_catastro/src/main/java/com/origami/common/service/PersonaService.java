package com.origami.common.service;

import com.google.gson.Gson;
import com.origami.common.models.RequestWs;
import com.origami.common.models.commons.RespuestaWsBddimi;
import com.origami.common.service.interfaces.RestService;
import com.origami.common.util.Utils;
import com.origami.app.config.SisVars;
import com.origami.session.UserSession;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.CatEnte;
import com.origami.catastro.extras.procesos.ventanilla.models.Persona;
import com.origami.entitymanager.Entitymanager;

import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.util.Date;

@Stateless(name = "personaService")
public class PersonaService {
    @Inject
    private RestService service;
    @Inject
    private Entitymanager aclServices;
    @Inject
    private UserSession session;

    public RequestWs listadoCorreos(RequestWs cedula) {
        try {
            RespuestaWsBddimi rw = (RespuestaWsBddimi) service.methodPOST(cedula,
                    SisVars.wsInterna + "persona/listaCorreos", RespuestaWsBddimi.class);
            if (rw != null) {
                RequestWs data = (RequestWs) Utils.gsonTransformDto(new Gson().toJson(rw.getData()), RequestWs.class);
                System.out.println("Correos " + data.getData());
                return data;
            } else {
                return null;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Persona personaByCedulaAndId(RequestWs data) {
        try {
            RespuestaWsBddimi rw = (RespuestaWsBddimi) service.methodPOST(data,
                    SisVars.wsInterna + "persona", RespuestaWsBddimi.class);
            if (rw != null) {
                Persona persona = (Persona) Utils.gsonTransformDto(new Gson().toJson(rw.getData()), Persona.class);
                return persona;
            } else {
                return null;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Persona personaDinardap(Persona data) {
        try {
            Persona rw = (Persona) service.methodPOST(data,
                    SisVars.wsAdministrativo + "/cliente/findPersonaDto/consultarDinardapGad", Persona.class);
            return rw;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public CatEnte buscarPersona(Persona data) {
        try {
            CatEnte ente = (CatEnte) aclServices.find(Querys.getEnteByIdent, new String[]{"ciRuc"}, new Object[]{data.getNumIdentificacion()});
            if (ente == null) {
                Persona persona = personaDinardap(data);
                if (persona != null) {
                    CatEnte nuevo = new CatEnte(null, data.getNumIdentificacion().length() == 10, "A");
                    nuevo.setCondicionCiudadano(persona.getCondicionCiudadano());
                    nuevo.setFechaCre(new Date());
                    nuevo.setUserCre(session.getName_user());
                    nuevo.setUserCre(data.getUserCre());
                    nuevo.setCiRuc(persona.getNumIdentificacion());
                    nuevo.setApellidos(persona.getApellido());
                    nuevo.setNombres(persona.getNombre());
                    nuevo.setDireccion(persona.getDomicilio());
                    nuevo.setTelefono(persona.getTelefono());
                    nuevo.setFechaNacimiento(persona.getFechaNacimiento());
                    nuevo.setTituloProf(persona.getTituloProfesional());
                    nuevo.setTipoDocumento(null);
                    ente = aclServices.persist(nuevo);
                }
            }
            if (ente != null) {
                if (ente.getCondicionCiudadano() == null) {
                    ente.setCondicionCiudadano("CIUDADANO");
                }
            }
            return ente;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


}
