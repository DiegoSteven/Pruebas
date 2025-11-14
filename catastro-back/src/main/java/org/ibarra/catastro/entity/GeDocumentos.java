/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

/**
 * @author AngelNavarro
 */
@Entity
@Table(name = "ge_documentos", schema = EsquemaConfig.APP1)

public class GeDocumentos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "nombre", length = 255)
    private String nombre;
    @Column(name = "fecha_creacion", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCreacion;
    @Column(name = "fecha_hasta")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHasta;
    @Column(name = "estado")
    private Boolean estado;
    @Column(name = "reforma")
    private Boolean reforma;
    @Column(name = "descripcion", length = 4000)
    private String descripcion;
    @Column(name = "ruta_documento", length = 4000)
    private String rutaDocumento;
    @Column(name = "raiz", columnDefinition = "bigint")
    private BigInteger raiz;
    @Column(name = "inquilino", columnDefinition = "bigint")
    private BigInteger inquilino;
    @Column(name = "identificacion", length = 50)
    private String identificacion;
    @Column(name = "ident_docum", length = 50)
    private String identDocum;
    @Column(name = "departamento", length = 100)
    private String departamento;
    @Column(name = "visible")
    private Boolean visible;
    @Column(name = "tipo_legal", columnDefinition = "bigint")
    private BigInteger tipoLegal;

    /**
     *
     */
    public GeDocumentos() {
    }

    /**
     * @param id
     */
    public GeDocumentos(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param fechaCreacion
     */
    public GeDocumentos(Long id, Date fechaCreacion) {
        this.id = id;
        this.fechaCreacion = fechaCreacion;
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
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * @return
     */
    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    /**
     * @param fechaCreacion
     */
    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    /**
     * @return
     */
    public Date getFechaHasta() {
        return fechaHasta;
    }

    /**
     * @param fechaHasta
     */
    public void setFechaHasta(Date fechaHasta) {
        this.fechaHasta = fechaHasta;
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
    public Boolean getReforma() {
        return reforma;
    }

    /**
     * @param reforma
     */
    public void setReforma(Boolean reforma) {
        this.reforma = reforma;
    }

    /**
     * @return
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * @param descripcion
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * @return
     */
    public String getRutaDocumento() {
        return rutaDocumento;
    }

    /**
     * @param rutaDocumento
     */
    public void setRutaDocumento(String rutaDocumento) {
        this.rutaDocumento = rutaDocumento;
    }

    /**
     * @return
     */
    public BigInteger getRaiz() {
        return raiz;
    }

    /**
     * @param raiz
     */
    public void setRaiz(BigInteger raiz) {
        this.raiz = raiz;
    }

    /**
     * @return
     */
    public String getIdentificacion() {
        return identificacion;
    }

    /**
     * @param identificacion
     */
    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    /**
     * @return
     */
    public String getIdentDocum() {
        return identDocum;
    }

    /**
     * @param identDocum
     */
    public void setIdentDocum(String identDocum) {
        this.identDocum = identDocum;
    }

    /**
     * @return
     */
    public String getDepartamento() {
        return departamento;
    }

    /**
     * @param departamento
     */
    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    /**
     * @return
     */
    public Boolean getVisible() {
        return visible;
    }

    /**
     * @param visible
     */
    public void setVisible(Boolean visible) {
        this.visible = visible;
    }

    /**
     * @return
     */
    public BigInteger getTipoLegal() {
        return tipoLegal;
    }

    /**
     * @param tipoLegal
     */
    public void setTipoLegal(BigInteger tipoLegal) {
        this.tipoLegal = tipoLegal;
    }

    public BigInteger getInquilino() {
        return inquilino;
    }

    public void setInquilino(BigInteger inquilino) {
        this.inquilino = inquilino;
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
        if (!(object instanceof GeDocumentos)) {
            return false;
        }
        GeDocumentos other = (GeDocumentos) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "GeDocumentos{" + "id=" + id + ", nombre=" + nombre + ", fechaCreacion=" + fechaCreacion + ", estado=" + estado + ", descripcion=" + descripcion + ", rutaDocumento=" + rutaDocumento + ", raiz=" + raiz + ", identificacion=" + identificacion + ", identDocum=" + identDocum + ", tipoLegal=" + tipoLegal + '}';
    }

}
