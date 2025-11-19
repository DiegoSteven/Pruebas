/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.cdi;

import com.modulo.catastro.entities.CatCanton;
import com.modulo.catastro.entities.CatEscritura;
import com.modulo.catastro.entities.CatPredio;
import com.modulo.catastro.entities.CatProvincia;
import com.modulo.catastro.entities.models.EstadosPredio;
import com.modulo.catastro.models.RespuestaWs;
import com.modulo.catastro.session.ServletSession;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.Utils;
import com.origami.catastro.extras.entities.CatEscrituraExtras;
import com.origami.entitymanager.Entitymanager;
import com.origami.sgm.enums.TipoProceso;
import com.origami.sgm.events.GenerarHistoricoPredioPost;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import com.origami.sgm.services.query.QuerysDB;
import jakarta.enterprise.event.Event;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author Angel Navarro
 */
@Named
@ViewScoped
public class Escrituras implements Serializable {
    public static final long serialVersionUID = 1l;

    /**
     **
     */
    @Inject
    protected CatastroServices services;

    /**
     *
     */
    @Inject
    protected Entitymanager manager;

    /**
     *
     */
    @Inject
    protected ServletSession ss;
    @Inject
    protected UserSession sess;

    private static final Logger LOG = Logger.getLogger(Escrituras.class.getName());

    /**
     *
     */
    protected CatEscritura escr;

    /**
     *
     */
    protected CatProvincia provincia;

    /**
     *
     */
    protected CatCanton canton;
    private Boolean coopropietarios;
    ///

    /**
     *
     */
    protected String idPredio;

    /**
     *
     */
    protected String idEscritura;

    /**
     *
     */
    protected String esNuevo;

    /**
     *
     */
    protected String editar;

    /**
     *
     */
    protected Boolean datosTemp = false;
    private TipoProceso proceso;
    //Variable para formulario escrituraRpi
    protected Boolean usuarioRpi = false;

    /**
     *
     */
    @Inject
    protected Event<GenerarHistoricoPredioPost> generarHistoricoEvent;

    /**
     *
     */
    public void initView() {
        try {
            if (idEscritura != null) {
                escr = manager.find(CatEscritura.class, Long.valueOf(idEscritura));
                canton = escr.getCanton();
                provincia = escr.getExtras().getProvincia();
            } else {
                escr = new CatEscritura();
                if (Utils.isNotEmptyString(idPredio)) {
                    escr.setPredio(new CatPredio(Long.valueOf(idPredio)));
                } else {
                    escr.setPredio(new CatPredio());
                }
            }
            if (ss.getParametros() != null && ss.getParametros().get("DatosTemp") != null) {
                datosTemp = Boolean.valueOf(ss.getParametros().get("DatosTemp").toString());
            }
            if (ss.getParametros() != null && ss.getParametros().get("proceso") != null) {
                proceso = (TipoProceso) ss.getParametros().get("proceso");
            }
            if (escr.getExtras() == null) {
                escr.setExtras(new CatEscrituraExtras());
            }
            if (datosTemp == true && escr.getExtras() != null) {
                if (escr.getExtras().getFechaAutorizacion() == null) {
                    escr.getExtras().setFechaAutorizacion(new Date());
                }
            }
            if (escr.getTipoProtocolizacion() == null) {
                escr.setTipoProtocolizacion(services.getDefaultItem("predio.tipo_protocolizacion"));
            }
            //agregado (Mali)
            if (sess.getRoles().contains(224L)) {
                //si es rol de rpi
                usuarioRpi = true;
            }
            //Hasta aqui
        } catch (NumberFormatException e) {
            LOG.log(Level.SEVERE, "initView", e);
        }
    }

    /**
     *
     */
    public void saveEscritura() {
        try {

            if (usuarioRpi == true) {
                escr.setUsuarioRpi(sess.getName_user());
            }

            if (this.canton != null
                    && this.escr.getNotaria() != null) {
                escr.setCanton(canton);

                RespuestaWs respuesta = services.guardarEscritura();

                escr.setFecCre(new Date());
                if (escr.getEstado() == null) {
                    escr.setEstado(EstadosPredio.ACTIVO);
                }
                System.out.println("Datos Temp >. " + datosTemp);
                escr.getExtras().setProvincia(provincia);
                if (escr.getIdEscritura() != null) {
                    manager.persist(escr);
                    org.primefaces.PrimeFaces.current().dialog().closeDynamic(escr);
                } else {
                    if (datosTemp) {
                        if (escr.getIdEscritura() == null) {
                            escr.setIdEscritura(0L);
                            BigInteger bigInteger = new BigInteger(manager.getNativeQuery(QuerysDB.getNumeroAutorizacion).toString());
                            escr.getExtras().setNumeroActualizacion(bigInteger);
                            escr.setNumRepertorio(bigInteger.intValue());
                        }
                        JsfUtil.closeDialog(escr);
                    } else {
                        JsfUtil.closeDialog(manager.persist(escr));
                    }
                }
            } else {
                JsfUtil.addInformationMessage("Debe Registrar todos los campos Obligatorios (*)", "");
            }
        } catch (Exception e) {
            JsfUtil.addInformationMessage("Error al Guardar", e.getMessage());
            LOG.log(Level.SEVERE, "saveEscritura", e);
        }
    }

    /**
     * @return
     */
    public Boolean esProcesoActualizacionAreasLind() {
//        if (proceso == null) {
//            return false;
//        }
//
//        if (proceso.equals(TipoProceso.ACTIALIZAR_AREAS_LINDEROS)) {
//            return true;
//        } else {
        return false;
//        }
    }

    /**
     * @return
     */
    public CatEscritura getEscr() {
        return escr;
    }

    /**
     * @param escr
     */
    public void setEscr(CatEscritura escr) {
        this.escr = escr;
    }

    /**
     * @return
     */
    public CatProvincia getProvincia() {
        return provincia;
    }

    /**
     * @param provincia
     */
    public void setProvincia(CatProvincia provincia) {
        this.provincia = provincia;
    }

    /**
     * @return
     */
    public CatCanton getCanton() {
        return canton;
    }

    /**
     * @param canton
     */
    public void setCanton(CatCanton canton) {
        this.canton = canton;
    }

    /**
     * @return
     */
    public Boolean getCoopropietarios() {
        return coopropietarios;
    }

    /**
     * @param coopropietarios
     */
    public void setCoopropietarios(Boolean coopropietarios) {
        this.coopropietarios = coopropietarios;
    }

    /**
     * @return
     */
    public String getIdPredio() {
        return idPredio;
    }

    /**
     * @param idPredio
     */
    public void setIdPredio(String idPredio) {
        this.idPredio = idPredio;
    }

    /**
     * @return
     */
    public String getIdEscritura() {
        return idEscritura;
    }

    /**
     * @param idEscritura
     */
    public void setIdEscritura(String idEscritura) {
        this.idEscritura = idEscritura;
    }

    /**
     * @return
     */
    public String getEsNuevo() {
        return esNuevo;
    }

    /**
     * @param esNuevo
     */
    public void setEsNuevo(String esNuevo) {
        this.esNuevo = esNuevo;
    }

    /**
     * @return
     */
    public String getEditar() {
        return editar;
    }

    /**
     * @param editar
     */
    public void setEditar(String editar) {
        this.editar = editar;
    }

    /**
     * @return
     */
    public Boolean getDatosTemp() {
        return datosTemp;
    }

    /**
     * @param datosTemp
     */
    public void setDatosTemp(Boolean datosTemp) {
        this.datosTemp = datosTemp;
    }

    public Boolean getUsuarioRpi() {
        return usuarioRpi;
    }

    public void setUsuarioRpi(Boolean usuarioRpi) {
        this.usuarioRpi = usuarioRpi;
    }
}
