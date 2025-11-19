/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import com.origami.app.config.SisVars;
import jakarta.persistence.NamedQueries;

import java.io.Serializable;

/**
 *
 * @author Anyelo
 */



public class MsgFormatoNotificacion implements Serializable {

    private static final long serialVersionUID = 1L;


    


    private Long id;
    

    private String header;
    

    private String footer;

    private Integer estado;
    
    
    private MsgTipoFormatoNotificacion tipo;

    /**
     *
     */
    public MsgFormatoNotificacion() {
    }

    /**
     *
     * @param id
     */
    public MsgFormatoNotificacion(Long id) {
        this.id = id;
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
    public String getHeader() {
        if (header.contains(":sistemaLogo")) {
            header = header.replace(":sistemaLogo", SisVars.urlPublica + SisVars.urlbase.substring(1) + "faces" + SisVars.logoReportes);
        }
        if (header.contains(":urlSistema")) {
            header = header.replace(":urlSistema", SisVars.urlPublica + SisVars.urlbase.substring(1));
        }
        return header;
    }

    /**
     *
     * @param header
     */
    public void setHeader(String header) {
        this.header = header;
    }

    /**
     *
     * @return
     */
    public String getFooter() {
        if (footer.contains(":urlSistema")) {
            footer = footer.replace(":urlSistema", SisVars.urlPublica + SisVars.urlbase.substring(1));
        }
        if (footer.contains(":nombreMunicipio")) {
            footer = footer.replace(":nombreMunicipio", SisVars.NOMBREMUNICIPIO);
        }
        return footer;
    }

    /**
     *
     * @param footer
     */
    public void setFooter(String footer) {
        this.footer = footer;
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
    public MsgTipoFormatoNotificacion getTipo() {
        return tipo;
    }

    /**
     *
     * @param tipo
     */
    public void setTipo(MsgTipoFormatoNotificacion tipo) {
        this.tipo = tipo;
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
        if (!(object instanceof MsgFormatoNotificacion)) {
            return false;
        }
        MsgFormatoNotificacion other = (MsgFormatoNotificacion) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "MsgFormatoNotificacion[ id=" + id + " ]";
    }

}
