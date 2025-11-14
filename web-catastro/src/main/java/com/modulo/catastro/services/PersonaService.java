package com.modulo.catastro.services;

import com.google.gson.Gson;
import com.modulo.catastro.entities.CatEnte;
import com.modulo.catastro.models.RespuestaWs;
import com.modulo.catastro.models.session.Persona;
import com.modulo.catastro.services.interfaces.RestService;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.SisVars;
import com.modulo.catastro.utils.Utils;
import com.origami.entitymanager.Entitymanager;
import com.origami.sgm.database.Querys;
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


    public RespuestaWs listadoCorreos(RespuestaWs cedula) {
        try {
            RespuestaWs rw = (RespuestaWs) service.methodPOST(cedula,
                    SisVars.wsInterna + "persona/listaCorreos", RespuestaWs.class);
//            if (rw != null) {
//                RespuestaWs data = (RespuestaWs) Utils.gsonTransformDto(new Gson().toJson(rw.getData()), RespuestaWs.class);
//                System.out.println("Correos " + data.getData());
//                return data;
//            } else {
//                return null;
//            }
            return rw;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Persona personaByCedulaAndId(RespuestaWs data) {
        try {
            RespuestaWs rw = (RespuestaWs) service.methodPOST(data,
                    SisVars.wsInterna + "persona", RespuestaWs.class);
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
}
