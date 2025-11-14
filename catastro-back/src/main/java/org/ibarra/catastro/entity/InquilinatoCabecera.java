/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.ibarra.catastro.entity;

import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

/**
 * @author ORIGAMIEC
 */
@Entity
@Table(name = "inquilinato_cabecera", schema = EsquemaConfig.APP1)
public class InquilinatoCabecera implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    @JoinColumn(name = "predio", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CatPredio predio;
    @JoinColumn(name = "propietario", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CatPredioPropietario propietario;
    @Column(name = "celular_propietario")
    private String celularPropietario;
    @Column(name = "correo_propietario")
    private String correoPropietario;
    @Column(name = "servicios_basicos")
    private String serviciosBasicos;
    @Column(name = "telefono_propietario")
    private String telefonoPropietario;
    @Column(name = "numero_contrato")
    private String numeroContrato;
    @Column(name = "nivel_construccion")
    private BigInteger nivelConstruccion;
    @Column(name = "fecha")
    private Date fecha;
    @Column(name = "usuario_ingreso")
    private String usuarioIngreso;
    @Column(name = "codigo")
    private String codigo;
    @Column(name = "estado")
    private Boolean estado;

    public InquilinatoCabecera() {
    }

    public InquilinatoCabecera(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public CatPredio getPredio() {
        return predio;
    }

    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

    public CatPredioPropietario getPropietario() {
        return propietario;
    }

    public void setPropietario(CatPredioPropietario propietario) {
        this.propietario = propietario;
    }

    public String getCelularPropietario() {
        return celularPropietario;
    }

    public void setCelularPropietario(String celularPropietario) {
        this.celularPropietario = celularPropietario;
    }

    public String getCorreoPropietario() {
        return correoPropietario;
    }

    public void setCorreoPropietario(String correoPropietario) {
        this.correoPropietario = correoPropietario;
    }

    public String getServiciosBasicos() {
        return serviciosBasicos;
    }

    public void setServiciosBasicos(String serviciosBasicos) {
        this.serviciosBasicos = serviciosBasicos;
    }

    public String getTelefonoPropietario() {
        return telefonoPropietario;
    }

    public void setTelefonoPropietario(String telefonoPropietario) {
        this.telefonoPropietario = telefonoPropietario;
    }

    public String getNumeroContrato() {
        return numeroContrato;
    }

    public void setNumeroContrato(String numeroContrato) {
        this.numeroContrato = numeroContrato;
    }

    public BigInteger getNivelConstruccion() {
        return nivelConstruccion;
    }

    public void setNivelConstruccion(BigInteger nivelConstruccion) {
        this.nivelConstruccion = nivelConstruccion;
    }


    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getUsuarioIngreso() {
        return usuarioIngreso;
    }

    public void setUsuarioIngreso(String usuarioIngreso) {
        this.usuarioIngreso = usuarioIngreso;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public String toString() {
        return "id: " + id;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof InquilinatoCabecera)) {
            return false;
        }
        InquilinatoCabecera other = (InquilinatoCabecera) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }


}
