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
@Table(schema = EsquemaConfig.PCIUDADANO, name = "ciu_relaciones")
public class CiuRelaciones implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @EmbeddedId
    protected CiuRelacionesPK ciuRelacionesPK;
    @Column(name = "rlf_nombre", length = 70)
    private String rlfNombre;
    @Column(name = "rlf_relacion")
    private Integer rlfRelacion;
    @Column(name = "rlf_telefono", length = 20)
    private String rlfTelefono;
    @Column(name = "rlf_direccion", length = 70)
    private String rlfDireccion;
    @Column(name = "rlf_grado_consan")
    private Integer rlfGradoConsan;
    @Column(name = "rlf_fecha")
    @Temporal(TemporalType.DATE)
    private Date rlfFecha;
    @Column(name = "rlf_usuario", length = 25)
    private String rlfUsuario;
    @Column(name = "rlf_estado", length = 2)
    private String rlfEstado;
    @Column(name = "rlf_apellido_pat", length = 25)
    private String rlfApellidoPat;
    @Column(name = "rlf_apellido_mat", length = 25)
    private String rlfApellidoMat;
    @Column(name = "rlf_nombres", length = 30)
    private String rlfNombres;
    @Column(name = "rlf_edad")
    private Integer rlfEdad;
    @Column(name = "rlf_documento", nullable = false, length = 250)
    private String rlfDocumento;
    @Column(name = "rlf_movil", length = 13)
    private String rlfMovil;
    @JoinColumn(name = "rlf_ciudadano", nullable = false, insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private CiuCiudadano ciuCiudadano;

    /**
     *
     */
    public CiuRelaciones() {
    }

    /**
     * @param ciuRelacionesPK
     */
    public CiuRelaciones(CiuRelacionesPK ciuRelacionesPK) {
        this.ciuRelacionesPK = ciuRelacionesPK;
    }

    /**
     * @param ciuRelacionesPK
     * @param rlfNombre
     * @param rlfRelacion
     * @param rlfApellidoPat
     * @param rlfApellidoMat
     * @param rlfNombres
     * @param rlfDocumento
     */
    public CiuRelaciones(CiuRelacionesPK ciuRelacionesPK, String rlfNombre, Integer rlfRelacion, String rlfApellidoPat, String rlfApellidoMat, String rlfNombres, String rlfDocumento) {
        this.ciuRelacionesPK = ciuRelacionesPK;
        this.rlfNombre = rlfNombre;
        this.rlfRelacion = rlfRelacion;
        this.rlfApellidoPat = rlfApellidoPat;
        this.rlfApellidoMat = rlfApellidoMat;
        this.rlfNombres = rlfNombres;
        this.rlfDocumento = rlfDocumento;
    }

    /**
     * @param rlfCiudadano
     * @param rlfCedRuc
     */
    public CiuRelaciones(String rlfCiudadano, String rlfCedRuc) {
        this.ciuRelacionesPK = new CiuRelacionesPK(rlfCiudadano, rlfCedRuc);
    }

    /**
     * @return
     */
    public CiuRelacionesPK getCiuRelacionesPK() {
        return ciuRelacionesPK;
    }

    /**
     * @param ciuRelacionesPK
     */
    public void setCiuRelacionesPK(CiuRelacionesPK ciuRelacionesPK) {
        this.ciuRelacionesPK = ciuRelacionesPK;
    }

    /**
     * @return
     */
    public String getRlfNombre() {
        return rlfNombre;
    }

    /**
     * @param rlfNombre
     */
    public void setRlfNombre(String rlfNombre) {
        this.rlfNombre = rlfNombre;
    }

    /**
     * @return
     */
    public Integer getRlfRelacion() {
        return rlfRelacion;
    }

    /**
     * @param rlfRelacion
     */
    public void setRlfRelacion(Integer rlfRelacion) {
        this.rlfRelacion = rlfRelacion;
    }

    /**
     * @return
     */
    public String getRlfTelefono() {
        return rlfTelefono;
    }

    /**
     * @param rlfTelefono
     */
    public void setRlfTelefono(String rlfTelefono) {
        this.rlfTelefono = rlfTelefono;
    }

    /**
     * @return
     */
    public String getRlfDireccion() {
        return rlfDireccion;
    }

    /**
     * @param rlfDireccion
     */
    public void setRlfDireccion(String rlfDireccion) {
        this.rlfDireccion = rlfDireccion;
    }

    /**
     * @return
     */
    public Integer getRlfGradoConsan() {
        return rlfGradoConsan;
    }

    /**
     * @param rlfGradoConsan
     */
    public void setRlfGradoConsan(Integer rlfGradoConsan) {
        this.rlfGradoConsan = rlfGradoConsan;
    }

    /**
     * @return
     */
    public Date getRlfFecha() {
        return rlfFecha;
    }

    /**
     * @param rlfFecha
     */
    public void setRlfFecha(Date rlfFecha) {
        this.rlfFecha = rlfFecha;
    }

    /**
     * @return
     */
    public String getRlfUsuario() {
        return rlfUsuario;
    }

    /**
     * @param rlfUsuario
     */
    public void setRlfUsuario(String rlfUsuario) {
        this.rlfUsuario = rlfUsuario;
    }

    /**
     * @return
     */
    public String getRlfEstado() {
        return rlfEstado;
    }

    /**
     * @param rlfEstado
     */
    public void setRlfEstado(String rlfEstado) {
        this.rlfEstado = rlfEstado;
    }

    /**
     * @return
     */
    public String getRlfApellidoPat() {
        return rlfApellidoPat;
    }

    /**
     * @param rlfApellidoPat
     */
    public void setRlfApellidoPat(String rlfApellidoPat) {
        this.rlfApellidoPat = rlfApellidoPat;
    }

    /**
     * @return
     */
    public String getRlfApellidoMat() {
        return rlfApellidoMat;
    }

    /**
     * @param rlfApellidoMat
     */
    public void setRlfApellidoMat(String rlfApellidoMat) {
        this.rlfApellidoMat = rlfApellidoMat;
    }

    /**
     * @return
     */
    public String getRlfNombres() {
        return rlfNombres;
    }

    /**
     * @param rlfNombres
     */
    public void setRlfNombres(String rlfNombres) {
        this.rlfNombres = rlfNombres;
    }

    /**
     * @return
     */
    public Integer getRlfEdad() {
        return rlfEdad;
    }

    /**
     * @param rlfEdad
     */
    public void setRlfEdad(Integer rlfEdad) {
        this.rlfEdad = rlfEdad;
    }

    /**
     * @return
     */
    public String getRlfDocumento() {
        return rlfDocumento;
    }

    /**
     * @param rlfDocumento
     */
    public void setRlfDocumento(String rlfDocumento) {
        this.rlfDocumento = rlfDocumento;
    }

    /**
     * @return
     */
    public String getRlfMovil() {
        return rlfMovil;
    }

    /**
     * @param rlfMovil
     */
    public void setRlfMovil(String rlfMovil) {
        this.rlfMovil = rlfMovil;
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
        hash += (ciuRelacionesPK != null ? ciuRelacionesPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CiuRelaciones other)) {
            return false;
        }
        return (this.ciuRelacionesPK != null || other.ciuRelacionesPK == null) && (this.ciuRelacionesPK == null || this.ciuRelacionesPK.equals(other.ciuRelacionesPK));
    }

    @Override
    public String toString() {
        return "CiuRelaciones[ ciuRelacionesPK=" + ciuRelacionesPK + " ]";
    }

}
