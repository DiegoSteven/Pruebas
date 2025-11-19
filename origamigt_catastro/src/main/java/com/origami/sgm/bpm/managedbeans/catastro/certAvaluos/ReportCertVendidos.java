/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.bpm.managedbeans.catastro.certAvaluos;

import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.sgm.entities.AclUser;
import com.origami.sgm.entities.CatCertificadoAvaluo;
import com.origami.sgm.entities.GeDepartamento;
import com.origami.sgm.entities.models.ModelUsuarios;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author TIC
 */
@Named
@ViewScoped
public class ReportCertVendidos implements Serializable {

    private static final Logger LOG = Logger.getLogger(ReportCertVendidos.class.getName());

    private BaseLazyDataModel<CatCertificadoAvaluo> lazyCertificados;
    private Date fechaInicio;
    private Date fechaFin;
    private String usuario;
    private List<AclUser> usuariosCatastros;
    private List<ModelUsuarios> model;
    @Inject
    private CatastroServices cs;

    /**
     *
     */
    @PostConstruct
    public void initView() {
        if (!JsfUtil.isAjaxRequest()) {
            lazyCertificados = new BaseLazyDataModel<>(CatCertificadoAvaluo.class);
            lazyCertificados.addSorted("numCert", "DESC");
            Calendar ffin = Calendar.getInstance();
            Date tempFechaInicio = ffin.getTime();
            ffin.add(Calendar.DAY_OF_MONTH, 1);
            model = cs.getCertificadosPorUsuario(Utils.dateFormatPattern("yyyy-MM-dd", tempFechaInicio), Utils.dateFormatPattern("yyyy-MM-dd", ffin.getTime()));
            fechaInicio = new Date();
        }
    }

    /**
     *
     */
    public void parametros() {
        try {
            GeDepartamento dptoByName = cs.getDptoByName("CATASTRO");
            usuariosCatastros = cs.getUser(dptoByName);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Error al buscar Usuarios", e);
        }
        fechaInicio = new Date();
        fechaFin = new Date();
        JsfUtil.executeJS("PF('dlgReporte').show()");
    }

    /**
     *
     */
    public void generarReporte() {
        Calendar ffin = Calendar.getInstance();
        ffin.setTime(fechaFin);
        ffin.add(Calendar.DAY_OF_MONTH, 1);
        if (usuario == null || usuario.trim().isEmpty()) {
            model = cs.getCertificadosPorUsuario(Utils.dateFormatPattern("yyyy-MM-dd", fechaInicio), Utils.dateFormatPattern("yyyy-MM-dd", fechaFin));
        } else {
            model = cs.getCertificadosPorUsuario(Utils.dateFormatPattern("yyyy-MM-dd", fechaInicio), Utils.dateFormatPattern("yyyy-MM-dd", fechaFin), usuario);
        }
    }

    /**
     *
     * @return
     */
    public BaseLazyDataModel<CatCertificadoAvaluo> getLazyCertificados() {
        return lazyCertificados;
    }

    /**
     *
     * @param lazyCertificados
     */
    public void setLazyCertificados(BaseLazyDataModel<CatCertificadoAvaluo> lazyCertificados) {
        this.lazyCertificados = lazyCertificados;
    }

    /**
     *
     * @return
     */
    public Date getFechaInicio() {
        return fechaInicio;
    }

    /**
     *
     * @param fechaInicio
     */
    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    /**
     *
     * @return
     */
    public Date getFechaFin() {
        return fechaFin;
    }

    /**
     *
     * @param fechaFin
     */
    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    /**
     *
     * @return
     */
    public String getUsuario() {
        return usuario;
    }

    /**
     *
     * @param usuario
     */
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    /**
     *
     * @return
     */
    public List<AclUser> getUsuariosCatastros() {
        return usuariosCatastros;
    }

    /**
     *
     * @param usuariosCatastros
     */
    public void setUsuariosCatastros(List<AclUser> usuariosCatastros) {
        this.usuariosCatastros = usuariosCatastros;
    }

    /**
     *
     * @return
     */
    public List<ModelUsuarios> getModel() {
        return model;
    }

    /**
     *
     * @param model
     */
    public void setModel(List<ModelUsuarios> model) {
        this.model = model;
    }

}
