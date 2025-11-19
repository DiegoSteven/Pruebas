/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import com.google.gson.annotations.Expose;
import com.origami.annotations.Report;
import com.origami.annotations.ReportField;
import com.origami.enums.FieldType;
import com.origami.sgm.database.SchemasConfig;
import jakarta.persistence.Table;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author AngelNavarro
 */
@Report(description = "Caracteristicas del bloque")



public class CatPredioEdificacionProp implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    
    @Expose
    private Long id;
    
    private BigDecimal porcentaje;
    
    
    @ReportField(description = "Edificacion", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CatPredioEdificacion edificacion;

    
    
    @Expose
    @ReportField(description = "Propiedad", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CatEdfProp prop;

    
    
    @Expose
    
    @ReportField(description = "Estado", filter = "true")
    private Boolean estado;
    @ReportField(description = "Fecha Ingreso")
    
    @Expose
    
    private Date fecha;
    
    @Expose
    @ReportField(description = "Usuario Ingreso")
    private String usuario;

    
    @Expose
    private Long idCategoria;

    /**
     *
     */
    public CatPredioEdificacionProp() {
    }

    /**
     *
     * @param id
     */
    public CatPredioEdificacionProp(Long id) {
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
    public BigDecimal getPorcentaje() {
        return porcentaje;
    }

    /**
     *
     * @param porcentaje
     */
    public void setPorcentaje(BigDecimal porcentaje) {
        this.porcentaje = porcentaje;
    }

    /**
     *
     * @return
     */
    public CatPredioEdificacion getEdificacion() {
        return edificacion;
    }

    /**
     *
     * @param edificacion
     */
    public void setEdificacion(CatPredioEdificacion edificacion) {
        this.edificacion = edificacion;
    }

    /**
     *
     * @return
     */
    public CatEdfProp getProp() {
        return prop;
    }

    /**
     *
     * @param prop
     */
    public void setProp(CatEdfProp prop) {
        this.prop = prop;
    }

    /**
     *
     * @return
     */
    public Boolean getEstado() {
        return estado;
    }

    /**
     *
     * @param estado
     */
    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    /**
     *
     * @return
     */
    public Date getFecha() {
        return fecha;
    }

    /**
     *
     * @param fecha
     */
    public void setFecha(Date fecha) {
        this.fecha = fecha;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CatPredioEdificacionProp)) {
            return false;
        }
        CatPredioEdificacionProp other = (CatPredioEdificacionProp) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CatPredioEdificacionProp[ id=" + id + " ]";
    }

    /**
     *
     * @return
     */
    public Long getIdCategoria() {
        return idCategoria;
    }

    /**
     *
     * @param idCategoria
     */
    public void setIdCategoria(Long idCategoria) {
        this.idCategoria = idCategoria;
    }

}
