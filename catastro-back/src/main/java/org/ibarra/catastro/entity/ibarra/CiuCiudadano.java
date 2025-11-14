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
import java.util.List;

/**
 * @author Origami13
 */
@Entity
@Table(schema = EsquemaConfig.PCIUDADANO, name = "ciu_ciudadano", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"ciu_codigo"})})
public class CiuCiudadano implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    private String ciuCedRuc;
    @Column(name = "ciu_codigo", nullable = false)
    private Integer ciuCodigo;
    @Column(name = "ciu_tipo_identificacion")
    private Character ciuTipoIdentificacion;
    private String ciuApellidoPat;
    private String ciuApellidoMat;
    private String ciuPrimerNombre;
    private String ciuSegundoNombre;
    private String ciuNombreCompleto;
    @Column(name = "ciu_fecha_nacimiento")
    @Temporal(TemporalType.DATE)
    private Date ciuFechaNacimiento;
    @Column(name = "ciu_estado_civil")
    private String ciuEstadoCivil;
    private String ciuPais;
    private String ciuSexo;
    @Column(name = "ciu_estado")
    private Character ciuEstado;
    private String ciuTipo;
    @Column(name = "ciu_fecha_defuncion")
    @Temporal(TemporalType.DATE)
    private Date ciuFechaDefuncion;
    @Column(name = "ciu_capacidad_diferente")
    private Character ciuCapacidadDiferente;
    private String ciuObservaciones;
    @Column(name = "ciu_fecha_ingreso")
    @Temporal(TemporalType.TIMESTAMP)
    private Date ciuFechaIngreso;
    private String ciuCerVotacion;
    @Column(name = "ciu_porcentaje_discapacidad")
    private Integer ciuPorcentajeDiscapacidad;
    private String ciuDescripcionDiscapacidad;
    private String ciuCuidadosDiscapacidad;
    private String ciuCarnetDiscapacidad;
    @Column(name = "ciu_fecha_discapacidad")
    @Temporal(TemporalType.DATE)
    private Date ciuFechaDiscapacidad;
    private String ciuIdRepresentante;
    private String ciuNombreRepresentante;
    @Column(name = "ciu_fecha_constitucion")
    @Temporal(TemporalType.DATE)
    private Date ciuFechaConstitucion;
    @Column(name = "ciu_folio")
    private Integer ciuFolio;
    private String ciuEmail;
    private String ciuMovil;
    private String ciuDocumento;
    private String ciuGenero;
    @Column(name = "ciu_cuida_discapacitado")
    private Character ciuCuidaDiscapacitado;
    @Transient
    private List<CiuDireccion> ciuDireccionList;
    @Transient
    private List<CiuRelaciones> ciuRelacionesList;
    @Transient
    private List<CiuTelefono> ciuTelefonoList;
    @Transient
    private List<CiuReferenciasPersonal> ciuReferenciasPersonalList;

    /**
     *
     */
    public CiuCiudadano() {
    }

    /**
     * @param ciuCedRuc
     */
    public CiuCiudadano(String ciuCedRuc) {
        this.ciuCedRuc = ciuCedRuc;
    }

    /**
     * @param ciuCedRuc
     * @param ciuCodigo
     */
    public CiuCiudadano(String ciuCedRuc, Integer ciuCodigo) {
        this.ciuCedRuc = ciuCedRuc;
        this.ciuCodigo = ciuCodigo;
    }

    /**
     * @return
     */
    public Integer getCiuCodigo() {
        return ciuCodigo;
    }

    /**
     * @param ciuCodigo
     */
    public void setCiuCodigo(Integer ciuCodigo) {
        this.ciuCodigo = ciuCodigo;
    }

    /**
     * @return
     */
    public Character getCiuTipoIdentificacion() {
        return ciuTipoIdentificacion;
    }

    /**
     * @param ciuTipoIdentificacion
     */
    public void setCiuTipoIdentificacion(Character ciuTipoIdentificacion) {
        this.ciuTipoIdentificacion = ciuTipoIdentificacion;
    }

    /**
     * @return
     */
    public String getCiuCedRuc() {
        return ciuCedRuc;
    }

    /**
     * @param ciuCedRuc
     */
    public void setCiuCedRuc(String ciuCedRuc) {
        this.ciuCedRuc = ciuCedRuc;
    }

    /**
     * @return
     */
    public String getCiuApellidoPat() {
        return ciuApellidoPat;
    }

    /**
     * @param ciuApellidoPat
     */
    public void setCiuApellidoPat(String ciuApellidoPat) {
        this.ciuApellidoPat = ciuApellidoPat;
    }

    /**
     * @return
     */
    public String getCiuApellidoMat() {
        return ciuApellidoMat;
    }

    /**
     * @param ciuApellidoMat
     */
    public void setCiuApellidoMat(String ciuApellidoMat) {
        this.ciuApellidoMat = ciuApellidoMat;
    }

    /**
     * @return
     */
    public String getCiuPrimerNombre() {
        return ciuPrimerNombre;
    }

    /**
     * @param ciuPrimerNombre
     */
    public void setCiuPrimerNombre(String ciuPrimerNombre) {
        this.ciuPrimerNombre = ciuPrimerNombre;
    }

    /**
     * @return
     */
    public String getCiuSegundoNombre() {
        return ciuSegundoNombre;
    }

    /**
     * @param ciuSegundoNombre
     */
    public void setCiuSegundoNombre(String ciuSegundoNombre) {
        this.ciuSegundoNombre = ciuSegundoNombre;
    }

    /**
     * @return
     */
    public String getCiuNombreCompleto() {
        return ciuNombreCompleto;
    }

    /**
     * @param ciuNombreCompleto
     */
    public void setCiuNombreCompleto(String ciuNombreCompleto) {
        this.ciuNombreCompleto = ciuNombreCompleto;
    }

    /**
     * @return
     */
    public Date getCiuFechaNacimiento() {
        return ciuFechaNacimiento;
    }

    /**
     * @param ciuFechaNacimiento
     */
    public void setCiuFechaNacimiento(Date ciuFechaNacimiento) {
        this.ciuFechaNacimiento = ciuFechaNacimiento;
    }

    /**
     * @return
     */
    public String getCiuEstadoCivil() {
        return ciuEstadoCivil;
    }

    /**
     * @param ciuEstadoCivil
     */
    public void setCiuEstadoCivil(String ciuEstadoCivil) {
        this.ciuEstadoCivil = ciuEstadoCivil;
    }

    /**
     * @return
     */
    public String getCiuPais() {
        return ciuPais;
    }

    /**
     * @param ciuPais
     */
    public void setCiuPais(String ciuPais) {
        this.ciuPais = ciuPais;
    }

    /**
     * @return
     */
    public String getCiuSexo() {
        return ciuSexo;
    }

    /**
     * @param ciuSexo
     */
    public void setCiuSexo(String ciuSexo) {
        this.ciuSexo = ciuSexo;
    }

    /**
     * @return
     */
    public Character getCiuEstado() {
        return ciuEstado;
    }

    /**
     * @param ciuEstado
     */
    public void setCiuEstado(Character ciuEstado) {
        this.ciuEstado = ciuEstado;
    }

    /**
     * @return
     */
    public String getCiuTipo() {
        return ciuTipo;
    }

    /**
     * @param ciuTipo
     */
    public void setCiuTipo(String ciuTipo) {
        this.ciuTipo = ciuTipo;
    }

    /**
     * @return
     */
    public Date getCiuFechaDefuncion() {
        return ciuFechaDefuncion;
    }

    /**
     * @param ciuFechaDefuncion
     */
    public void setCiuFechaDefuncion(Date ciuFechaDefuncion) {
        this.ciuFechaDefuncion = ciuFechaDefuncion;
    }

    /**
     * @return
     */
    public Character getCiuCapacidadDiferente() {
        return ciuCapacidadDiferente;
    }

    /**
     * @param ciuCapacidadDiferente
     */
    public void setCiuCapacidadDiferente(Character ciuCapacidadDiferente) {
        this.ciuCapacidadDiferente = ciuCapacidadDiferente;
    }

    /**
     * @return
     */
    public String getCiuObservaciones() {
        return ciuObservaciones;
    }

    /**
     * @param ciuObservaciones
     */
    public void setCiuObservaciones(String ciuObservaciones) {
        this.ciuObservaciones = ciuObservaciones;
    }

    /**
     * @return
     */
    public Date getCiuFechaIngreso() {
        return ciuFechaIngreso;
    }

    /**
     * @param ciuFechaIngreso
     */
    public void setCiuFechaIngreso(Date ciuFechaIngreso) {
        this.ciuFechaIngreso = ciuFechaIngreso;
    }

    /**
     * @return
     */
    public String getCiuCerVotacion() {
        return ciuCerVotacion;
    }

    /**
     * @param ciuCerVotacion
     */
    public void setCiuCerVotacion(String ciuCerVotacion) {
        this.ciuCerVotacion = ciuCerVotacion;
    }

    /**
     * @return
     */
    public Integer getCiuPorcentajeDiscapacidad() {
        return ciuPorcentajeDiscapacidad;
    }

    /**
     * @param ciuPorcentajeDiscapacidad
     */
    public void setCiuPorcentajeDiscapacidad(Integer ciuPorcentajeDiscapacidad) {
        this.ciuPorcentajeDiscapacidad = ciuPorcentajeDiscapacidad;
    }

    /**
     * @return
     */
    public String getCiuDescripcionDiscapacidad() {
        return ciuDescripcionDiscapacidad;
    }

    /**
     * @param ciuDescripcionDiscapacidad
     */
    public void setCiuDescripcionDiscapacidad(String ciuDescripcionDiscapacidad) {
        this.ciuDescripcionDiscapacidad = ciuDescripcionDiscapacidad;
    }

    /**
     * @return
     */
    public String getCiuCuidadosDiscapacidad() {
        return ciuCuidadosDiscapacidad;
    }

    /**
     * @param ciuCuidadosDiscapacidad
     */
    public void setCiuCuidadosDiscapacidad(String ciuCuidadosDiscapacidad) {
        this.ciuCuidadosDiscapacidad = ciuCuidadosDiscapacidad;
    }

    /**
     * @return
     */
    public String getCiuCarnetDiscapacidad() {
        return ciuCarnetDiscapacidad;
    }

    /**
     * @param ciuCarnetDiscapacidad
     */
    public void setCiuCarnetDiscapacidad(String ciuCarnetDiscapacidad) {
        this.ciuCarnetDiscapacidad = ciuCarnetDiscapacidad;
    }

    /**
     * @return
     */
    public Date getCiuFechaDiscapacidad() {
        return ciuFechaDiscapacidad;
    }

    /**
     * @param ciuFechaDiscapacidad
     */
    public void setCiuFechaDiscapacidad(Date ciuFechaDiscapacidad) {
        this.ciuFechaDiscapacidad = ciuFechaDiscapacidad;
    }

    /**
     * @return
     */
    public String getCiuIdRepresentante() {
        return ciuIdRepresentante;
    }

    /**
     * @param ciuIdRepresentante
     */
    public void setCiuIdRepresentante(String ciuIdRepresentante) {
        this.ciuIdRepresentante = ciuIdRepresentante;
    }

    /**
     * @return
     */
    public String getCiuNombreRepresentante() {
        return ciuNombreRepresentante;
    }

    /**
     * @param ciuNombreRepresentante
     */
    public void setCiuNombreRepresentante(String ciuNombreRepresentante) {
        this.ciuNombreRepresentante = ciuNombreRepresentante;
    }

    /**
     * @return
     */
    public Date getCiuFechaConstitucion() {
        return ciuFechaConstitucion;
    }

    /**
     * @param ciuFechaConstitucion
     */
    public void setCiuFechaConstitucion(Date ciuFechaConstitucion) {
        this.ciuFechaConstitucion = ciuFechaConstitucion;
    }

    /**
     * @return
     */
    public Integer getCiuFolio() {
        return ciuFolio;
    }

    /**
     * @param ciuFolio
     */
    public void setCiuFolio(Integer ciuFolio) {
        this.ciuFolio = ciuFolio;
    }

    /**
     * @return
     */
    public String getCiuEmail() {
        return ciuEmail;
    }

    /**
     * @param ciuEmail
     */
    public void setCiuEmail(String ciuEmail) {
        this.ciuEmail = ciuEmail;
    }

    /**
     * @return
     */
    public String getCiuMovil() {
        return ciuMovil;
    }

    /**
     * @param ciuMovil
     */
    public void setCiuMovil(String ciuMovil) {
        this.ciuMovil = ciuMovil;
    }

    /**
     * @return
     */
    public String getCiuDocumento() {
        return ciuDocumento;
    }

    /**
     * @param ciuDocumento
     */
    public void setCiuDocumento(String ciuDocumento) {
        this.ciuDocumento = ciuDocumento;
    }

    /**
     * @return
     */
    public String getCiuGenero() {
        return ciuGenero;
    }

    /**
     * @param ciuGenero
     */
    public void setCiuGenero(String ciuGenero) {
        this.ciuGenero = ciuGenero;
    }

    /**
     * @return
     */
    public Character getCiuCuidaDiscapacitado() {
        return ciuCuidaDiscapacitado;
    }

    /**
     * @param ciuCuidaDiscapacitado
     */
    public void setCiuCuidaDiscapacitado(Character ciuCuidaDiscapacitado) {
        this.ciuCuidaDiscapacitado = ciuCuidaDiscapacitado;
    }

    /**
     * @return
     */


    public List<CiuDireccion> getCiuDireccionList() {
        return ciuDireccionList;
    }

    /**
     * @param ciuDireccionList
     */
    public void setCiuDireccionList(List<CiuDireccion> ciuDireccionList) {
        this.ciuDireccionList = ciuDireccionList;
    }

    /**
     * @return
     */


    public List<CiuRelaciones> getCiuRelacionesList() {
        return ciuRelacionesList;
    }

    /**
     * @param ciuRelacionesList
     */
    public void setCiuRelacionesList(List<CiuRelaciones> ciuRelacionesList) {
        this.ciuRelacionesList = ciuRelacionesList;
    }

    /**
     * @return
     */


    public List<CiuTelefono> getCiuTelefonoList() {
        return ciuTelefonoList;
    }

    /**
     * @param ciuTelefonoList
     */
    public void setCiuTelefonoList(List<CiuTelefono> ciuTelefonoList) {
        this.ciuTelefonoList = ciuTelefonoList;
    }

    /**
     * @return
     */


    public List<CiuReferenciasPersonal> getCiuReferenciasPersonalList() {
        return ciuReferenciasPersonalList;
    }

    /**
     * @param ciuReferenciasPersonalList
     */
    public void setCiuReferenciasPersonalList(List<CiuReferenciasPersonal> ciuReferenciasPersonalList) {
        this.ciuReferenciasPersonalList = ciuReferenciasPersonalList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (ciuCedRuc != null ? ciuCedRuc.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CiuCiudadano other)) {
            return false;
        }
        return (this.ciuCedRuc != null || other.ciuCedRuc == null) && (this.ciuCedRuc == null || this.ciuCedRuc.equals(other.ciuCedRuc));
    }

    @Override
    public String toString() {
        return "CiuCiudadano[ ciuCedRuc=" + ciuCedRuc + " ]";
    }


}
