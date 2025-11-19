package com.origami.catastro.extras.procesos.ventanilla.services;

import com.origami.common.models.RequestWs;
import com.origami.common.models.commons.RespuestaWs;
import com.origami.app.config.SisVars;
import com.origami.sgm.bpm.managedbeans.BpmManageBeanBaseRoot;
import com.origami.catastro.extras.procesos.ventanilla.models.SolicitudCodigo;

import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;
import java.io.Serializable;
import java.util.Date;

@Stateless
@Dependent
public class TramiteContribuyenteService extends BpmManageBeanBaseRoot implements Serializable {

    public SolicitudCodigo guardarSolicitudCodigo(RequestWs requestWs) {
        SolicitudCodigo solicitudCodigo = new SolicitudCodigo();
        solicitudCodigo.setReferencia(requestWs.getId().intValue());
        solicitudCodigo.setTipo(requestWs.getEmail());
        solicitudCodigo.setCodigo(requestWs.getMensaje());
        solicitudCodigo.setDocumento(requestWs.getData());
        solicitudCodigo.setFechaRegistro(new Date());
        solicitudCodigo.setUsuarioRegistro(requestWs.getReferencia());

        RespuestaWs rw = guardarEntity(solicitudCodigo, SisVars.wsInterna);
        if (rw != null && rw.getId() != null) {
            solicitudCodigo.setId(rw.getId());
        }
        return null;
    }
}
