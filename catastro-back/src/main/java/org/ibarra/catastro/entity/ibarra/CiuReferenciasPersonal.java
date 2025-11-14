/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity.ibarra;


import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.util.Date;

/**
 * @author Origami13
 */
@Entity
@Table(schema = EsquemaConfig.PCIUDADANO, name = "ciu_referencias_personal")
public class CiuReferenciasPersonal implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @EmbeddedId
    protected CiuReferenciasPersonalPK ciuReferenciasPersonalPK;
    @Column(name = "rp_nombre", nullable = false, length = 70)
    private String rpNombre;
    @Column(name = "rp_relacion")
    private Integer rpRelacion;
    @Column(name = "rp_telefono", length = 20)
    private String rpTelefono;
    @Column(name = "rp_direccion", length = 70)
    private String rpDireccion;
    @Column(name = "rp_usuario", length = 25)
    private String rpUsuario;
    @Column(name = "rp_fecha")
    @Temporal(TemporalType.DATE)
    private Date rpFecha;
    @Column(name = "rp_estado", length = 2)
    private String rpEstado;
    @Column(name = "rp_documento", length = 250)
    private String rpDocumento;
    @Column(name = "rp_movil", length = 13)
    private String rpMovil;
    @JoinColumn(name = "rp_ciudadano", nullable = false, insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private CiuCiudadano ciuCiudadano;

    /**
     *
     */
    public CiuReferenciasPersonal() {
    }

    /**
     * @param ciuReferenciasPersonalPK
     */
    public CiuReferenciasPersonal(CiuReferenciasPersonalPK ciuReferenciasPersonalPK) {
        this.ciuReferenciasPersonalPK = ciuReferenciasPersonalPK;
    }

    /**
     * @param ciuReferenciasPersonalPK
     * @param rpNombre
     * @param rpRelacion
     * @param rpDocumento
     */
    public CiuReferenciasPersonal(CiuReferenciasPersonalPK ciuReferenciasPersonalPK, String rpNombre, Integer rpRelacion, String rpDocumento) {
        this.ciuReferenciasPersonalPK = ciuReferenciasPersonalPK;
        this.rpNombre = rpNombre;
        this.rpRelacion = rpRelacion;
        this.rpDocumento = rpDocumento;
    }

    /**
     * @param rpCiudadano
     * @param rpCedRuc
     */
    public CiuReferenciasPersonal(String rpCiudadano, String rpCedRuc) {
        this.ciuReferenciasPersonalPK = new CiuReferenciasPersonalPK(rpCiudadano, rpCedRuc);
    }

    /**
     * @return
     */
    public CiuReferenciasPersonalPK getCiuReferenciasPersonalPK() {
        return ciuReferenciasPersonalPK;
    }

    /**
     * @param ciuReferenciasPersonalPK
     */
    public void setCiuReferenciasPersonalPK(CiuReferenciasPersonalPK ciuReferenciasPersonalPK) {
        this.ciuReferenciasPersonalPK = ciuReferenciasPersonalPK;
    }

    /**
     * @return
     */
    public String getRpNombre() {
        return rpNombre;
    }

    /**
     * @param rpNombre
     */
    public void setRpNombre(String rpNombre) {
        this.rpNombre = rpNombre;
    }

    /**
     * @return
     */
    public Integer getRpRelacion() {
        return rpRelacion;
    }

    /**
     * @param rpRelacion
     */
    public void setRpRelacion(Integer rpRelacion) {
        this.rpRelacion = rpRelacion;
    }

    /**
     * @return
     */
    public String getRpTelefono() {
        return rpTelefono;
    }

    /**
     * @param rpTelefono
     */
    public void setRpTelefono(String rpTelefono) {
        this.rpTelefono = rpTelefono;
    }

    /**
     * @return
     */
    public String getRpDireccion() {
        return rpDireccion;
    }

    /**
     * @param rpDireccion
     */
    public void setRpDireccion(String rpDireccion) {
        this.rpDireccion = rpDireccion;
    }

    /**
     * @return
     */
    public String getRpUsuario() {
        return rpUsuario;
    }

    /**
     * @param rpUsuario
     */
    public void setRpUsuario(String rpUsuario) {
        this.rpUsuario = rpUsuario;
    }

    /**
     * @return
     */
    public Date getRpFecha() {
        return rpFecha;
    }

    /**
     * @param rpFecha
     */
    public void setRpFecha(Date rpFecha) {
        this.rpFecha = rpFecha;
    }

    /**
     * @return
     */
    public String getRpEstado() {
        return rpEstado;
    }

    /**
     * @param rpEstado
     */
    public void setRpEstado(String rpEstado) {
        this.rpEstado = rpEstado;
    }

    /**
     * @return
     */
    public String getRpDocumento() {
        return rpDocumento;
    }

    /**
     * @param rpDocumento
     */
    public void setRpDocumento(String rpDocumento) {
        this.rpDocumento = rpDocumento;
    }

    /**
     * @return
     */
    public String getRpMovil() {
        return rpMovil;
    }

    /**
     * @param rpMovil
     */
    public void setRpMovil(String rpMovil) {
        this.rpMovil = rpMovil;
    }

    /**
     * @return
     */
    public CiuCiudadano getCiuCiudadano() {
        return ciuCiudadano;
    }

    /**
     * @param ciuCiudadano
     */
    public void setCiuCiudadano(CiuCiudadano ciuCiudadano) {
        this.ciuCiudadano = ciuCiudadano;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (ciuReferenciasPersonalPK != null ? ciuReferenciasPersonalPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CiuReferenciasPersonal other)) {
            return false;
        }
        return (this.ciuReferenciasPersonalPK != null || other.ciuReferenciasPersonalPK == null) && (this.ciuReferenciasPersonalPK == null || this.ciuReferenciasPersonalPK.equals(other.ciuReferenciasPersonalPK));
    }

    @Override
    public String toString() {
        return "CiuReferenciasPersonal[ ciuReferenciasPersonalPK=" + ciuReferenciasPersonalPK + " ]";
    }

}
