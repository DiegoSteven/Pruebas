/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entities;

import com.google.gson.annotations.Expose;
import com.origami.annotations.ReportField;
import com.origami.enums.FieldType;
import jakarta.persistence.*;
import org.ibarra.catastro.entity.CatProvincia;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

/**
 * @author Angel Navarro
 */
@Embeddable
public class CatEscrituraExtras implements Serializable {

    @JoinColumn(name = "provincia", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Provincia", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CatProvincia provincia;

    @Column(name = "nombre_notario")
    @Expose
    @ReportField(description = "Nombre Notario")
    private String nombreNotario;
    @Column(name = "fec_protocolizacion")
    @Temporal(TemporalType.DATE)
    @Expose
    private Date fechProtocolizacion;

    @Column(name = "numero_actualizacion")
    @Expose
    private BigInteger numeroActualizacion;
    @Column(name = "fecha_autorizacion")
    @Temporal(TemporalType.DATE)
    @Expose
    @ReportField(description = "Fecha. Actualizacion")
    private Date fechaAutorizacion;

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
    public String getNombreNotario() {
        return nombreNotario;
    }

    /**
     * @param nombreNotario
     */
    public void setNombreNotario(String nombreNotario) {
        this.nombreNotario = nombreNotario;
    }

    /**
     * @return
     */
    public Date getFechProtocolizacion() {
        return fechProtocolizacion;
    }

    /**
     * @param fechProtocolizacion
     */
    public void setFechProtocolizacion(Date fechProtocolizacion) {
        this.fechProtocolizacion = fechProtocolizacion;
    }

    /**
     * @return
     */
    public BigInteger getNumeroActualizacion() {
        return numeroActualizacion;
    }

    /**
     * @param numeroActualizacion
     */
    public void setNumeroActualizacion(BigInteger numeroActualizacion) {
        this.numeroActualizacion = numeroActualizacion;
    }

    /**
     * @return
     */
    public Date getFechaAutorizacion() {
        return fechaAutorizacion;
    }

    /**
     * @param fechaAutorizacion
     */
    public void setFechaAutorizacion(Date fechaAutorizacion) {
        this.fechaAutorizacion = fechaAutorizacion;
    }

}
