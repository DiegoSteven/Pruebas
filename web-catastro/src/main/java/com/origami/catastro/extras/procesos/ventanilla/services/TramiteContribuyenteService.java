package com.origami.catastro.extras.procesos.ventanilla.services;

import com.modulo.catastro.models.RespuestaWs;
import com.modulo.catastro.utils.SisVars;
import com.origami.catastro.extras.procesos.ventanilla.models.SolicitudCodigo;
import com.origami.sgm.bpm.managedbeans.BpmManageBeanBaseRoot;
import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;

import java.io.Serializable;
import java.util.Date;

@Stateless
@Dependent
public class TramiteContribuyenteService extends BpmManageBeanBaseRoot implements Serializable {

    public SolicitudCodigo guardarSolicitudCodigo(RespuestaWs RespuestaWs) {
        SolicitudCodigo solicitudCodigo = new SolicitudCodigo();
        solicitudCodigo.setReferencia(RespuestaWs.getId().intValue());
        solicitudCodigo.setTipo(RespuestaWs.getEmail());
        solicitudCodigo.setCodigo(RespuestaWs.getMensaje());
        solicitudCodigo.setDocumento(RespuestaWs.getData());
        solicitudCodigo.setFechaRegistro(new Date());
        solicitudCodigo.setUsuarioRegistro(RespuestaWs.getReferencia());

        RespuestaWs rw = guardarEntity(solicitudCodigo, SisVars.wsInterna);
        if (rw != null && rw.getId() != null) {
            solicitudCodigo.setId(rw.getId());
        }
        return null;
    }
}
