/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.ibarra.catastro.entity;

import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

/**
 * @author ORIGAMIEC
 */
@Entity
@Table(name = "inquilinato_detalle", schema = EsquemaConfig.APP1)
public class InquilinatoDetalle implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    @JoinColumn(name = "inquilinato_cabecera", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private InquilinatoCabecera inquilinatoCabecera;
    @Column(name = "cedula_inquilino")
    private String cedulaInquilino;
    @Column(name = "nombre_completo_inquilino")
    private String nombreInquilino;
    @Column(name = "nacionalidad_inquilino")
    private String nacionalidadInquilino;
    @Column(name = "area_terreno_arrendada")
    private BigDecimal areaTerrenoArrendada;
    @Column(name = "area_construccion_arrendada")
    private BigDecimal areaConstruccionArrendada;
    @Column(name = "numero_bloque")
    private BigInteger numeroBloque;
    @Column(name = "nivel_construccion")
    private BigInteger nivelConstruccion;
    @Column(name = "valor_arriendo")
    private BigDecimal valorArriendo;
    @Column(name = "observacion")
    private String observacion;
    @Column(name = "estado")
    private Boolean estado;
    @Column(name = "ocupacion_construccion")
    private String ocupacionConstruccion;
    @Column(name = "ocupacion_terreno")
    private String ocupacionTerreno;
    @Column(name = "tipo_ocupacion")
    private String tipoOcupacion;
    @Column(name = "espacio_arrendamiento")
    private String espacioArrendamiento;
    @Column(name = "condicion_arrendamiento")
    private String condicionArrendamiento;
    @Column(name = "piezas")
    private BigInteger piezas;
    @Column(name = "banios")
    private BigInteger banios;

    public InquilinatoDetalle() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public InquilinatoCabecera getInquilinatoCabecera() {
        return inquilinatoCabecera;
    }

    public void setInquilinatoCabecera(InquilinatoCabecera inquilinatoCabecera) {
        this.inquilinatoCabecera = inquilinatoCabecera;
    }

    public String getCedulaInquilino() {
        return cedulaInquilino;
    }

    public void setCedulaInquilino(String cedulaInquilino) {
        this.cedulaInquilino = cedulaInquilino;
    }


    public String getNombreInquilino() {
        return nombreInquilino;
    }

    public void setNombreInquilino(String nombreInquilino) {
        this.nombreInquilino = nombreInquilino;
    }

    public String getNacionalidadInquilino() {
        return nacionalidadInquilino;
    }

    public void setNacionalidadInquilino(String nacionalidadInquilino) {
        this.nacionalidadInquilino = nacionalidadInquilino;
    }

    public BigDecimal getAreaTerrenoArrendada() {
        return areaTerrenoArrendada;
    }

    public void setAreaTerrenoArrendada(BigDecimal areaTerrenoArrendada) {
        this.areaTerrenoArrendada = areaTerrenoArrendada;
    }

    public BigDecimal getAreaConstruccionArrendada() {
        return areaConstruccionArrendada;
    }

    public void setAreaConstruccionArrendada(BigDecimal areaConstruccionArrendada) {
        this.areaConstruccionArrendada = areaConstruccionArrendada;
    }

    public BigInteger getNumeroBloque() {
        return numeroBloque;
    }

    public void setNumeroBloque(BigInteger numeroBloque) {
        this.numeroBloque = numeroBloque;
    }

    public BigInteger getNivelConstruccion() {
        return nivelConstruccion;
    }

    public void setNivelConstruccion(BigInteger nivelConstruccion) {
        this.nivelConstruccion = nivelConstruccion;
    }

    public BigDecimal getValorArriendo() {
        return valorArriendo;
    }

    public void setValorArriendo(BigDecimal valorArriendo) {
        this.valorArriendo = valorArriendo;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public String getOcupacionConstruccion() {
        return ocupacionConstruccion;
    }

    public void setOcupacionConstruccion(String ocupacionConstruccion) {
        this.ocupacionConstruccion = ocupacionConstruccion;
    }

    public String getOcupacionTerreno() {
        return ocupacionTerreno;
    }

    public void setOcupacionTerreno(String ocupacionTerreno) {
        this.ocupacionTerreno = ocupacionTerreno;
    }

    public String getTipoOcupacion() {
        return tipoOcupacion;
    }

    public void setTipoOcupacion(String tipoOcupacion) {
        this.tipoOcupacion = tipoOcupacion;
    }

    public String getEspacioArrendamiento() {
        return espacioArrendamiento;
    }

    public void setEspacioArrendamiento(String espacioArrendamiento) {
        this.espacioArrendamiento = espacioArrendamiento;
    }

    public String getCondicionArrendamiento() {
        return condicionArrendamiento;
    }

    public void setCondicionArrendamiento(String condicionArrendamiento) {
        this.condicionArrendamiento = condicionArrendamiento;
    }

    public BigInteger getPiezas() {
        return piezas;
    }

    public void setPiezas(BigInteger piezas) {
        this.piezas = piezas;
    }

    public BigInteger getBanios() {
        return banios;
    }

    public void setBanios(BigInteger banios) {
        this.banios = banios;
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
        if (!(object instanceof InquilinatoDetalle)) {
            return false;
        }
        InquilinatoDetalle other = (InquilinatoDetalle) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    public String toString() {
        return "id: " + id;
    }
}
