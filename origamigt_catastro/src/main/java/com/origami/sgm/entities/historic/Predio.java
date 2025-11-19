/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities.historic;

import com.origami.annotations.Report;
import com.origami.annotations.ReportField;
import com.origami.common.util.JsonUtil;
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.entities.GeDocumentos;
import jakarta.persistence.NamedQueries;

import java.io.IOException;
import java.io.Serializable;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author AngelNavarro
 */
@Report(description = "Historico Predio")



public class Predio implements Serializable {

    private static final long serialVersionUID = 1L;


    


    private Long id;

    

    private long predio;


    private String fichaAnt;


    private String fichaAct;
    @ReportField(description = "Fecha Modificacion")

    
    private Date fecCre;

    
    @ReportField(description = "Usuario Modificacion")
    private Date fecAct;
    

    private String usuario;

    private String observacion;
    

    private String fichaEdificacionAnt;
    

    private String fichaEdificacionAct;
    

    private String fichaModelAnt;
    

    private String fichaModelAct;

    private Boolean migrado;
    
    
    private GeDocumentos geDocumento;

    @ReportField(description = "Cambios Realizados")

    private String cambios;
    
    private CatPredio catPredio;
    
    private CatPredio catPredioAnt;

    /**
     *
     */
    public Predio() {
    }

    /**
     * @param id
     */
    public Predio(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param predio
     */
    public Predio(Long id, long predio) {
        this.id = id;
        this.predio = predio;
    }

    /**
     * @return
     */
    public Long getId() {
        return id;
    }

    /**
     * @param id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * @return
     */
    public long getPredio() {
        return predio;
    }

    /**
     * @param predio
     */
    public void setPredio(long predio) {
        this.predio = predio;
    }

    /**
     * @return
     */
    public String getFichaAnt() {
        return fichaAnt;
    }

    /**
     * @param fichaAnt
     */
    public void setFichaAnt(String fichaAnt) {
        this.fichaAnt = fichaAnt;
    }

    /**
     * @return
     */
    public String getFichaAct() {
        return fichaAct;
    }

    /**
     * @param fichaAct
     */
    public void setFichaAct(String fichaAct) {
        this.fichaAct = fichaAct;
    }

    /**
     * @return
     */
    public Date getFecCre() {
        return fecCre;
    }

    /**
     * @param fecCre
     */
    public void setFecCre(Date fecCre) {
        this.fecCre = fecCre;
    }

    /**
     * @return
     */
    public Date getFecAct() {
        return fecAct;
    }

    /**
     * @param fecAct
     */
    public void setFecAct(Date fecAct) {
        this.fecAct = fecAct;
    }

    /**
     * @return
     */
    public String getUsuario() {
        return usuario;
    }

    /**
     * @param usuario
     */
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    /**
     * @return
     */
    public String getObservacion() {
        return observacion;
    }

    /**
     * @param observacion
     */
    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    /**
     * @return
     */
    public String getFichaEdificacionAnt() {
        return fichaEdificacionAnt;
    }

    /**
     * @param fichaEdificacionAnt
     */
    public void setFichaEdificacionAnt(String fichaEdificacionAnt) {
        this.fichaEdificacionAnt = fichaEdificacionAnt;
    }

    /**
     * @return
     */
    public String getFichaEdificacionAct() {
        return fichaEdificacionAct;
    }

    /**
     * @param fichaEdificacionAct
     */
    public void setFichaEdificacionAct(String fichaEdificacionAct) {
        this.fichaEdificacionAct = fichaEdificacionAct;
    }

    /**
     * @return
     */
    public Boolean getMigrado() {
        return migrado;
    }

    /**
     * @param migrado
     */
    public void setMigrado(Boolean migrado) {
        this.migrado = migrado;
    }

    /**
     * @return
     */
    public String getFichaModelAnt() {
        return fichaModelAnt;
    }

    /**
     * @param fichaModelAnt
     */
    public void setFichaModelAnt(String fichaModelAnt) {
        this.fichaModelAnt = fichaModelAnt;
    }

    /**
     * @return
     */
    public String getFichaModelAct() {
        return fichaModelAct;
    }

    /**
     * @param fichaModelAct
     */
    public void setFichaModelAct(String fichaModelAct) {
        this.fichaModelAct = fichaModelAct;
    }

    /**
     * @return
     */
    public GeDocumentos getGeDocumento() {
        return geDocumento;
    }

    /**
     * @param geDocumento
     */
    public void setGeDocumento(GeDocumentos geDocumento) {
        this.geDocumento = geDocumento;
    }

    /**
     * @return
     */
    public String getCambios() {
        return cambios;
    }

    /**
     * @param cambios
     */
    public void setCambios(String cambios) {
        this.cambios = cambios;
    }

    public CatPredio getCatPredio() {
        if (catPredio == null) {
            try {
                catPredio = (CatPredio) new JsonUtil().fromJson(getFichaAct(), CatPredio.class);
            } catch (IOException ex) {
                catPredio = new CatPredio();
                Logger.getLogger(Predio.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return catPredio;
    }

    public void setCatPredio(CatPredio catPredio) {
        this.catPredio = catPredio;
    }

    public CatPredio getCatPredioAnt() {
        if (catPredioAnt == null) {
            try {
                catPredioAnt = (CatPredio) new JsonUtil().fromJson(getFichaAnt(), CatPredio.class);
            } catch (IOException ex) {
                catPredioAnt = new CatPredio();
                Logger.getLogger(Predio.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return catPredioAnt;
    }

    public void setCatPredioAnt(CatPredio catPredioAnt) {
        this.catPredioAnt = catPredioAnt;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Predio)) {
            return false;
        }
        Predio other = (Predio) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "historic.Predio[ id=" + id + " ]";
    }

}
