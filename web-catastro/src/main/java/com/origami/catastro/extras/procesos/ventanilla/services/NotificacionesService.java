package com.origami.catastro.extras.procesos.ventanilla.services;


import com.modulo.catastro.models.configuracion.Servidor;
import com.modulo.catastro.models.session.ServidorDatos;
import com.modulo.catastro.services.interfaces.RestService;
import com.modulo.catastro.utils.SisVars;
import com.origami.catastro.extras.procesos.ventanilla.models.*;
import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;

import java.io.Serializable;
import java.util.List;

@Stateless(name = "notificacionesEjb")
@Dependent
public class NotificacionesService implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private RestService service;

    public NotificacionDoc findNotificacion(Long id) {
        return (NotificacionDoc) service.methodPOST(id, SisVars.wsNotificaciones + "comunicaciones/findEntity",
                NotificacionDoc.class);
    }

    public ServidorDatos findServidorDatos(Servidor data) {
        return (ServidorDatos) service.methodPOST(data, SisVars.wsTalentoHumano + "servidor/servidorDatos/find",
                ServidorDatos.class);
    }

    public List<NotificacionDestinatarios> findResponsables(Long id) {
        return (List<NotificacionDestinatarios>) service.methodListPOST(id, SisVars.wsNotificaciones
                + "comunicaciones/findResposables", NotificacionDestinatarios[].class);
    }

    public List<NotificacionDestinatarios> findDestinatariosPara(Long id) {
        return (List<NotificacionDestinatarios>) service.methodListPOST(id, SisVars.wsNotificaciones
                + "comunicaciones/findDestinatariosPara", NotificacionDestinatarios[].class);
    }

    public List<NotificacionDestinatarios> findDestinatariosCC(Long id) {
        return (List<NotificacionDestinatarios>) service.methodListPOST(id, SisVars.wsNotificaciones
                + "comunicaciones/findDestinatariosCC", NotificacionDestinatarios[].class);
    }

    public List<NotificacionAnexos> findAnexos(Long id) {
        return (List<NotificacionAnexos>) service.methodListPOST(id, SisVars.wsNotificaciones
                + "comunicaciones/findAnexos", NotificacionAnexos[].class);
    }

    public List<NotificacionReferencias> findReferencias(Long id) {
        return (List<NotificacionReferencias>) service.methodListPOST(id, SisVars.wsNotificaciones
                + "comunicaciones/findReferencias", NotificacionReferencias[].class);
    }

    public List<TipoDocumento> findTiposDocumentoActivos() {
        return service.methodListGET(SisVars.wsNotificaciones + "tipoDocumento/findActivos",
                TipoDocumento[].class);
    }

    public NotificacionDestinatarios guardarDestinatario(NotificacionDestinatarios objeto) {
        return (NotificacionDestinatarios) service.methodPOST(objeto, SisVars.wsNotificaciones + "comunicaciones/saveDestinatario",
                NotificacionDoc.class);
    }

    public NotificacionDoc guardarNotificacion(NotificacionDoc objeto) {
        return (NotificacionDoc) service.methodPOST(objeto, SisVars.wsNotificaciones + "comunicaciones/saveNotificacion",
                NotificacionDoc.class);
    }

    public List<NotificacionDestinatarios> guardarDestinatarios(List<NotificacionDestinatarios> lista) {
        return (List<NotificacionDestinatarios>) service.methodListPOST(lista, SisVars.wsNotificaciones
                + "comunicaciones/saveDestinatarios", NotificacionDestinatarios[].class);
    }

    public NotificacionDoc registrarArchivo(NotificacionDoc objeto) {
        return (NotificacionDoc) service.methodPOST(objeto, SisVars.wsNotificaciones + "comunicaciones/registrarArchivo",
                NotificacionDoc.class);
    }

    public NotificacionDoc updateComunicacion(NotificacionDoc objeto) {
        return (NotificacionDoc) service.methodPOST(objeto, SisVars.wsNotificaciones + "comunicaciones/saveEntity",
                NotificacionDoc.class);
    }

    public NotificacionAnexos guardarAnexo(NotificacionAnexos objeto) {
        return (NotificacionAnexos) service.methodPOST(objeto, SisVars.wsNotificaciones + "comunicaciones/saveAnexo",
                NotificacionAnexos.class);
    }

    public NotificacionReferencias guardarReferencia(NotificacionReferencias objeto) {
        return (NotificacionReferencias) service.methodPOST(objeto, SisVars.wsNotificaciones + "comunicaciones/saveReferencia",
                NotificacionReferencias.class);
    }
}
