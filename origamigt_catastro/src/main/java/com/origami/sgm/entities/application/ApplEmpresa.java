/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities.application;

import com.origami.sgm.database.SchemasConfig;
import jakarta.persistence.SequenceGenerator;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/**
 *
 * @author Fernando
 */



public class ApplEmpresa implements Serializable {

    
    
    
    private Long id;

    
    private String razonSocial;

    
    private String nombreComercial;

    
    
    private ApplTipoEmpresa tipoEmpresa;

    
    
    private ApplActividadEconomica actEcon;

    
    private String sitioWeb;

    
    
    private Date fecCre;

    
    private Integer estado;

    
    private Long codigoCanton;

    
    private Long codigoProvincia;

    
    private String urlPredio;

    /**
     *
     * @return
     */
    public String getUrlPredio() {
        return urlPredio;
    }

    /**
     *
     * @param urlPredio
     */
    public void setUrlPredio(String urlPredio) {
        this.urlPredio = urlPredio;
    }

    /**
     *
     */
    public ApplEmpresa() {
    }

    /**
     *
     * @return
     */
    public Long getId() {
        return id;
    }

    /**
     *
     * @param id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     *
     * @return
     */
    public String getRazonSocial() {
        return razonSocial;
    }

    /**
     *
     * @param razonSocial
     */
    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    /**
     *
     * @return
     */
    public String getNombreComercial() {
        return nombreComercial;
    }

    /**
     *
     * @param nombreComercial
     */
    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }

    /**
     *
     * @return
     */
    public ApplTipoEmpresa getTipoEmpresa() {
        return tipoEmpresa;
    }

    /**
     *
     * @param tipoEmpresa
     */
    public void setTipoEmpresa(ApplTipoEmpresa tipoEmpresa) {
        this.tipoEmpresa = tipoEmpresa;
    }

    /**
     *
     * @return
     */
    public ApplActividadEconomica getActEcon() {
        return actEcon;
    }

    /**
     *
     * @param actEcon
     */
    public void setActEcon(ApplActividadEconomica actEcon) {
        this.actEcon = actEcon;
    }

    /**
     *
     * @return
     */
    public String getSitioWeb() {
        return sitioWeb;
    }

    /**
     *
     * @param sitioWeb
     */
    public void setSitioWeb(String sitioWeb) {
        this.sitioWeb = sitioWeb;
    }

    /**
     *
     * @return
     */
    public Date getFecCre() {
        return fecCre;
    }

    /**
     *
     * @param fecCre
     */
    public void setFecCre(Date fecCre) {
        this.fecCre = fecCre;
    }

    /**
     *
     * @return
     */
    public Integer getEstado() {
        return estado;
    }

    /**
     *
     * @param estado
     */
    public void setEstado(Integer estado) {
        this.estado = estado;
    }

    /**
     *
     * @return
     */
    public Long getCodigoCanton() {
        return codigoCanton;
    }

    /**
     *
     * @param codigoCanton
     */
    public void setCodigoCanton(Long codigoCanton) {
        this.codigoCanton = codigoCanton;
    }

    /**
     *
     * @return
     */
    public Long getCodigoProvincia() {
        return codigoProvincia;
    }

    /**
     *
     * @param codigoProvincia
     */
    public void setCodigoProvincia(Long codigoProvincia) {
        this.codigoProvincia = codigoProvincia;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 29 * hash + Objects.hashCode(this.id);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final ApplEmpresa other = (ApplEmpresa) obj;
        if (!Objects.equals(this.id, other.id)) {
            return false;
        }
        return true;
    }

}
