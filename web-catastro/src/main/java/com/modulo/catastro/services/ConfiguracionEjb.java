package com.modulo.catastro.services;

import com.modulo.catastro.config.AppCache;
import com.modulo.catastro.entities.AclUser;
import com.modulo.catastro.entities.CatEnte;
import com.modulo.catastro.models.*;
import com.modulo.catastro.models.configuracion.CatalogoItem;
import com.modulo.catastro.models.session.Canton;
import com.modulo.catastro.models.session.Persona;
import com.modulo.catastro.models.session.PersonaContacto;
import com.modulo.catastro.models.session.ServidorDatos;
import com.modulo.catastro.services.interfaces.ConfiguracionService;
import com.modulo.catastro.services.interfaces.RestService;
import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.SisVars;
import com.modulo.catastro.utils.Utils;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;

import java.time.Duration;
import java.util.Date;
import java.util.List;

@Stateless
public class ConfiguracionEjb implements ConfiguracionService {
    @Inject
    private RestService service;
    @Inject
    private AppCache cache;

    @Override
    public List<CatalogoItem> listaItems(String codigo) {
        return cache.getOrLoad(
                "CatalogoItem",
                codigo,
                () -> {
                    BusquedaModel b = BusquedaModel.builder("CatalogoItem")
                            .where("catalogo.codigo", codigo)
                            .where("estado", SisVars.estadoActivo).build();
                    List<CatalogoItem> resultado = service.methodListPOST(b, SisVars.wsAdministrativo.concat("busquedas/findBy"), CatalogoItem[].class);
                    return resultado;
                },
                Duration.ofHours(24)
        );
    }

    @Override
    public List<CatalogoItem> catalogoItem(String codigo) {
        return listaItems(codigo);
    }

    @Override
    public Persona guardarPersona(Persona p) {
        try {
            if (p.getId() == null) {
                p.setEstado(true);
                p.setFechaCreacion(new Date());
            }

            GuardarModel md = new GuardarModel(p.getClass().getSimpleName());
            md.setData(Utils.toJsonObjectMapper(p));

            RespuestaWs resultado = service.guardarEntity(md);
            if (resultado.getEstado()) {
                return (Persona) Utils.fromJsonObjectMapper(resultado.getData(), Persona.class);
            } else {
                JsfUtil.messageError(null, resultado.getMensaje(), "");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public Persona getPersonaDinardap(Persona persona) {
        return (Persona) service.methodPOST(persona, SisVars.wsAdministrativo + "cliente/actualizar/datosDinardap", Persona.class);
    }

    @Override
    public Persona getPersona(String numIdentificacion, String tipo) {
        try {
            if (numIdentificacion == null) {
                return null;
            }
            Persona pc = new Persona(numIdentificacion.trim());
            Persona p = (Persona) service.methodPOST(pc, SisVars.wsAdministrativo + "cliente/consultar", Persona.class);
            if (p != null) {
                if (p.getTipoIdentificacion() != null) {
                    CatalogoItem tipoIdentificacion = getItem(p.getTipoIdentificacion());
                    p.setTipoDoc(tipoIdentificacion);
                }
            }
            return p;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Persona getPersonaIdentificacion(String numIdentificacion) {
        return getPersona(numIdentificacion, null);
    }

    @Override
    public Persona buscarPersona(Persona persona) {
        return getPersona(persona.getNumIdentificacion(), null);
    }

    @Override
    public List<PersonaContacto> personaContacto(Long personaId) {
        BusquedaModel b = BusquedaModel.builder("PersonaContacto")
                .where("persona.id", personaId).unicoResultado(true).build();
        List<PersonaContacto> resultado = service.methodListPOST(b, SisVars.wsAdministrativo.concat("busquedas/findBy"), PersonaContacto[].class);
        return resultado;
    }

    @Override
    public ServidorDatos getDatoServidorXpersona(Long idPersona, String numIdentificacion) {
        try {
            RespuestaWs rw = new RespuestaWs();
            rw.setId(idPersona);
            rw.setData(numIdentificacion);
            RespuestaWs ws = (RespuestaWs) service.methodPOST(rw, SisVars.wsAdministrativo + "servidor/informacionXpersona", RespuestaWs.class);
            if (ws != null && ws.getEstado()) {
                ServidorDatos serv = (ServidorDatos) Utils.toObjectFromJson(ws.getData(), ServidorDatos.class);
                return serv;
            } else {
                return null;
            }
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public UsuarioDetalle getByUsuario(RespuestaWs name_user) {
        return (UsuarioDetalle) service.methodPOST(name_user, SisVars.ws.concat("personaXusuario"), UsuarioDetalle.class);
    }

    @Override
    public CatalogoItem getItem(Long tipoIdentificacion) {
        return cache.getOrLoad(
                "CatalogoItem",
                tipoIdentificacion,
                () -> {
                    BusquedaModel b = BusquedaModel.builder("CatalogoItem")
                            .where("id", tipoIdentificacion).unicoResultado(true).build();
                    CatalogoItem resultado = (CatalogoItem) service.methodPOST(b, SisVars.wsAdministrativo.concat("busquedas/findBy"), CatalogoItem.class);
                    return resultado;
                },
                Duration.ofHours(24)
        );
    }

    @Override
    public CatalogoItem getItemCodigo(String catalogo, String itemCodigo) {
        return cache.getOrLoad(
                "CatalogoItem",
                catalogo + "-" + itemCodigo,
                () -> {
                    BusquedaModel b = BusquedaModel.builder("CatalogoItem")
                            .where("catalogo.codigo", catalogo)
                            .where("codigo", itemCodigo).unicoResultado(true).build();
                    CatalogoItem resultado = (CatalogoItem) service.methodPOST(b, SisVars.wsAdministrativo.concat("busquedas/findBy"), CatalogoItem.class);
                    return resultado;
                },
                Duration.ofHours(24)
        );
    }

    @Override
    public List<Provincia> provincias() {
        return cache.getOrLoad(
                "Provincia",
                "ALL",
                () -> {
                    BusquedaModel b = BusquedaModel.builder("Provincia").unicoResultado(true).build();
                    List<Provincia> resultado = service.methodListPOST(b, SisVars.wsAdministrativo.concat("busquedas/findBy"), Provincia[].class);
                    return resultado;
                },
                Duration.ofDays(7)
        );
    }

    @Override
    public List<Canton> cantones(Provincia provincia) {
        if (provincia == null) {
            return null;
        }
        return cache.getOrLoad(
                "CatalogoItem",
                provincia,
                () -> {
                    BusquedaModel b = BusquedaModel.builder("Canton").where("provincia.id", provincia.getId()).unicoResultado(true).build();
                    List<Canton> resultado = service.methodListPOST(b, SisVars.wsAdministrativo.concat("busquedas/findBy"), Canton[].class);
                    return resultado;
                },
                Duration.ofDays(7)
        );
    }


    @Override
    public Object guardarCatalogoItem(CatalogoItem parametroSeleccionado) {
        return null;
    }

    @Override
    public AclUser findByIdentificacion(String identificacion) {
        return null;
    }

    @Override
    public CatEnte findByIdentificacione(String identificacion) {
        return null;
    }

    @Override
    public List<AclUser> findAllOrderActivos() {
        return List.of();
    }

    @Override
    public AclUser findByUsuario(String nameUser) {
        return null;
    }

    @Override
    public List buscarUsuarioRol(String directorCatastro) {
        return List.of();
    }

    @Override
    public String nombreUsuarioByRol(String directorCatastro) {
        return directorCatastro;
    }
}
