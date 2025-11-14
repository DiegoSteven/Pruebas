/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.tramite.service;

import com.modulo.catastro.entities.HistoricoTramites;
import com.modulo.catastro.services.AbstractService;
import com.modulo.catastro.utils.Utils;
import jakarta.ejb.Stateless;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author gutya
 */
@Stateless
@jakarta.enterprise.context.Dependent
public class HistoricoTramiteService extends AbstractService<HistoricoTramites> {

    private static final Logger LOG = Logger.getLogger(HistoricoTramiteService.class.getName());

    /**
     *
     */
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    public HistoricoTramiteService() {
        super(HistoricoTramites.class);
    }

    /**
     * @param processInstanceId
     * @return
     */
    public HistoricoTramites findByProcessId(String processInstanceId) {
        try {
//            List<HistoricoTramites> result = (List<HistoricoTramites>) em.createQuery("SELECT h FROM HistoricoTramites h WHERE h.idProceso = :idProceso ORDER BY h.idTramite DESC")
//                    .setParameter("idProceso", processInstanceId)
//                    .getResultList();
//            return result == null ? null : result.get(0);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Buscando proceso: " + processInstanceId, e);
        }
        return null;
    }

    /**
     * @param tramite
     * @return
     */
    public String findReferencia(HistoricoTramites tramite) {
        String nombreBeneficiario = null;
        try {
//            if (tramite.getIdReferencia() != null) {
//                try {
//                    Object d = getEntityManager().find(Class.forName(tramite.getNameReferencia()), tramite.getIdReferencia().longValue());
//                    if (d instanceof Servidor) {
//                        Servidor serv = (Servidor) d;
//                        nombreBeneficiario = "<p><strong>CÉDULA: </strong>" + serv.getPersona().getIdentificacionCompleta().toUpperCase() + "</p>\n"
//                                + "<p><strong>NOMBRES: </strong>" + serv.getPersona().getNombreCompleto().toUpperCase() + "</p>";
//                    } else if (d instanceof Cliente) {
//                        Cliente cl = (Cliente) d;
//                        nombreBeneficiario = "<p><strong>CÉDULA/RUC: </strong>" + cl.getIdentificacionCompleta().toUpperCase() + "</p>\n"
//                                + "<p><strong>NOMBRES: </strong>" + cl.getNombreCompleto().toUpperCase() + "</p>";
//                    } else if (d instanceof Proveedor) {
//                        Proveedor cl = (Proveedor) d;
//                        nombreBeneficiario = "<p><strong>CÉDULA/RUC: </strong>" + cl.getCliente().getIdentificacionCompleta().toUpperCase() + "</p>\n"
//                                + "<p><strong>NOMBRES: </strong>" + cl.getCliente().getNombreCompleto().toUpperCase() + "</p>";
//                    } else if (d instanceof Adquisiciones) {
//                        Adquisiciones cl = (Adquisiciones) d;
//                        nombreBeneficiario = "<p><strong>No. CONTRATO:</strong>" + cl.getNumeroContrato().toUpperCase() + "</p>\n"
//                                + "<p><strong>DESCRIPCIÓN:</strong>" + cl.getDescripcion().toUpperCase() + "</p>\n"
//                                + "<p><strong>PROVEEDOR:</strong>" + cl.getProveedor().getCliente().getNombreCompleto().toUpperCase() + "</p>";
//                    } else {
//                        nombreBeneficiario = "<p><strong>IDENTIFICADOR SELECCIONADO: </strong>" + tramite.getIdReferencia() + "</p>";
//                    }
//                } catch (ClassNotFoundException ex) {
//                    Logger.getLogger(BpmnBaseRoot.class.getName()).log(Level.SEVERE, null, ex);
//                }
//            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Buscando Referencia del trámite : " + tramite.getNumTramite(), e);
        }
        return nombreBeneficiario;
    }

    public List<Integer> getAniosTramites() {
        List<Integer> result = new ArrayList<>();
        for (int anio = 2017; anio <= Utils.getAnio(new Date()); anio++) {
            result.add(anio);
        }
        return result;
    }

}
