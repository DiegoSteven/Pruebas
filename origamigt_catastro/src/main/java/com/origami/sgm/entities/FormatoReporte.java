/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import com.origami.sgm.database.SchemasConfig;
import jakarta.persistence.Table;

import java.io.Serializable;
import java.util.Date;

/**
 * @author AngelNavarro
 */


public class FormatoReporte implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    
    private Long id;
    
    private String codigo;
    
    private String formato;
    
    
    private Date fecCre;
    
    
    private Date fecAct;
    
    private Boolean estado;
    
    private String reporte;
    
    private Boolean ventanilla = Boolean.FALSE;
    
    private Boolean generaCobro = Boolean.FALSE;

    /**
     *
     */
    public FormatoReporte() {
    }

    /**
     * @param id
     */
    public FormatoReporte(Long id) {
        this.id = id;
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
    public String getCodigo() {
        return codigo;
    }

    /**
     * @param codigo
     */
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    /**
     * @return
     */
    public String getFormato() {
        return formato;
    }

    /**
     * @param formato
     */
    public void setFormato(String formato) {
        this.formato = formato;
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
    public Boolean getEstado() {
        return estado;
    }

    /**
     * @param estado
     */
    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    /**
     * @return
     */
    public String getReporte() {
        return reporte;
    }

    /**
     * @param reporte
     */
    public void setReporte(String reporte) {
        this.reporte = reporte;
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
        if (!(object instanceof FormatoReporte)) {
            return false;
        }
        FormatoReporte other = (FormatoReporte) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "FormatoReporte[ id=" + id + " ]";
    }

    /**
     * @return
     */
    public Boolean getVentanilla() {
        return ventanilla;
    }

    /**
     * @param ventanilla
     */
    public void setVentanilla(Boolean ventanilla) {
        this.ventanilla = ventanilla;
    }

    /**
     * @return
     */
    public Boolean getGeneraCobro() {
        return generaCobro;
    }

    /**
     * @param generaCobro
     */
    public void setGeneraCobro(Boolean generaCobro) {
        this.generaCobro = generaCobro;
    }

}
