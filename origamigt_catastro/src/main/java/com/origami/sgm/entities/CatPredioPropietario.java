/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import com.google.gson.annotations.Expose;
import com.origami.annotations.Report;
import com.origami.annotations.ReportField;
import com.origami.catastro.extras.entities.CatPredioropietariosExtras;
import com.origami.enums.FieldType;
import jakarta.persistence.NamedQueries;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @author AngelNavarro
 */
@Report(description = "Propietarios Predio")



public class CatPredioPropietario implements Serializable {

    private static final long serialVersionUID = 8799656478674716638L;
    
    
    
    
    
    @Expose
    private Long id;
    @ReportField(description = "Es Residente")
    
    private Boolean esResidente;
    
    private String correo;
    
    private String celular;
    
    
    @ReportField(description = "Usuario Modificacion")
    private String modificado;
    
    
    @ReportField(description = "Estado", filter = "A")
    private String estado = "A";
    
    private String usuario;

    @ReportField(description = "Fecha")
    
    
    private Date fecha;
    @ReportField(description = "Tipo Propietario", type = FieldType.COLLECTION_ONE_TO_ONE)
    
    
    @Expose(serialize = true, deserialize = true)
    private CtlgItem tipo;

    @ReportField(description = "Predio", type = FieldType.COLLECTION_ONE_TO_ONE)
    
    
    private CatPredio predio;

    
    
    @Expose(serialize = true, deserialize = true)
    private CatEnte ente;
    @ReportField(description = "Porcentaje Posesion")
    
    @Expose
    private BigDecimal porcentajePosecion = BigDecimal.ZERO;
    
    @Expose
    private String observacionCoop;
    @ReportField(description = "Copropietario")
    
    @Expose
    private Boolean copropietario = false;
    
    @Expose
    private CatPredioropietariosExtras extras;
    
    @Expose
    private String observaciones;
    @ReportField(description = "Numero de Documento")
    
    @Expose
    private String ciuCedRuc;

    //    
    @Expose
    
    private List<CatEscrituraPropietario> catEscrituraPropietarioList;

    
    private Boolean estaVendiendo = Boolean.FALSE;

    
    private BigDecimal porcentajeAvalDivision;

    
    private BigDecimal totalPorcentajeAvalDivision;
    
    private BigDecimal porcentajeTemp = BigDecimal.ZERO;
    
    private CatPredioPropietario propeitarioAcciones;

    /**
     * @return
     */
    public BigDecimal getPorcentajePosecion() {
        return porcentajePosecion;
    }

    /**
     * @param porcentajePosecion
     */
    public void setPorcentajePosecion(BigDecimal porcentajePosecion) {
        this.porcentajePosecion = porcentajePosecion;
    }

    /**
     * @return
     */
    public Boolean getCopropietario() {
        return copropietario;
    }

    /**
     * @param copropietario
     */
    public void setCopropietario(Boolean copropietario) {
        this.copropietario = copropietario;
    }

    /**
     *
     */
    public CatPredioPropietario() {
    }

    /**
     * @param id
     */
    public CatPredioPropietario(Long id) {
        this.id = id;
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
    public Boolean getEsResidente() {
        return esResidente;
    }

    /**
     * @param esResidente
     */
    public void setEsResidente(Boolean esResidente) {
        this.esResidente = esResidente;
    }

    /**
     * @return
     */
    public String getModificado() {
        return modificado;
    }

    /**
     * @param modificado
     */
    public void setModificado(String modificado) {
        this.modificado = modificado;
    }

    /**
     * @return
     */
    public String getEstado() {
        return estado;
    }

    /**
     * @param estado
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }

    /**
     * @return
     */
    public String getUsuario() {
        return usuario;
    }

    /**
     * @param usuario
     */
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    /**
     * @return
     */
    public Date getFecha() {
        return fecha;
    }

    /**
     * @param fecha
     */
    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    /**
     * @return
     */
    public CtlgItem getTipo() {
        return tipo;
    }

    /**
     * @param tipo
     */
    public void setTipo(CtlgItem tipo) {
        this.tipo = tipo;
    }

    /**
     * @return
     */
    public CatPredio getPredio() {
        return predio;
    }

    /**
     * @param predio
     */
    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

    /**
     * @return
     */
    public CatEnte getEnte() {
        return ente;
    }

    /**
     * @param ente
     */
    public void setEnte(CatEnte ente) {
        this.ente = ente;
    }

//    /**
//     *
//     * @return
//     */
//    public List<CatEscritura> getPropietarioCollection() {
//        return propietarioCollection;
//    }
//
//    /**
//     *
//     * @param propietarioCollection
//     */
//    public void setPropietarioCollection(List<CatEscritura> propietarioCollection) {
//        this.propietarioCollection = propietarioCollection;
//    }

    /**
     * @return
     */
    public String getObservacionCoop() {
        return observacionCoop;
    }

    /**
     * @param observacionCoop
     */
    public void setObservacionCoop(String observacionCoop) {
        this.observacionCoop = observacionCoop;
    }

    /**
     * @return
     */
    public String getObservaciones() {
        return observaciones;
    }

    /**
     * @param observaciones
     */
    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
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
    public List<CatEscrituraPropietario> getCatEscrituraPropietarioList() {
        return catEscrituraPropietarioList;
    }

    public void setCatEscrituraPropietarioList(List<CatEscrituraPropietario> catEscrituraPropietarioList) {
        this.catEscrituraPropietarioList = catEscrituraPropietarioList;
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
        if (!(object instanceof CatPredioPropietario)) {
            return false;
        }
        CatPredioPropietario other = (CatPredioPropietario) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    /**
     * @return
     */
    public CatPredioropietariosExtras getExtras() {
        if (extras == null) {
            extras = new CatPredioropietariosExtras();
        }
        return extras;
    }

    /**
     * @param extras
     */
    public void setExtras(CatPredioropietariosExtras extras) {
        this.extras = extras;
    }

    /**
     * @return
     */
    public BigDecimal getPorcentajeAvalDivision() {
        return porcentajeAvalDivision;
    }

    /**
     * @param porcentajeAvalDivision
     */
    public void setPorcentajeAvalDivision(BigDecimal porcentajeAvalDivision) {
        this.porcentajeAvalDivision = porcentajeAvalDivision;
    }

    /**
     * @return
     */
    public BigDecimal getTotalPorcentajeAvalDivision() {
        return totalPorcentajeAvalDivision;
    }

    /**
     * @param totalPorcentajeAvalDivision
     */
    public void setTotalPorcentajeAvalDivision(BigDecimal totalPorcentajeAvalDivision) {
        this.totalPorcentajeAvalDivision = totalPorcentajeAvalDivision;
    }

    public Boolean getEstaVendiendo() {
        return estaVendiendo;
    }

    public void setEstaVendiendo(Boolean estaVendiendo) {
        this.estaVendiendo = estaVendiendo;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public BigDecimal getPorcentajeTemp() {
        return porcentajeTemp;
    }

    public void setPorcentajeTemp(BigDecimal porcentajeTemp) {
        this.porcentajeTemp = porcentajeTemp;
    }

    public CatPredioPropietario getPropeitarioAcciones() {
        return propeitarioAcciones;
    }

    public void setPropeitarioAcciones(CatPredioPropietario propeitarioAcciones) {
        this.propeitarioAcciones = propeitarioAcciones;
    }

    @Override
    public String toString() {
        return "CatPredioPropietario{" +
                "id=" + id +
                ", esResidente=" + esResidente +
                ", correo='" + correo + '\'' +
                ", celular='" + celular + '\'' +
                ", modificado='" + modificado + '\'' +
                ", estado='" + estado + '\'' +
                ", usuario='" + usuario + '\'' +
                ", fecha=" + fecha +
                ", tipo=" + tipo +
                ", porcentajePosecion=" + porcentajePosecion +
                ", observacionCoop='" + observacionCoop + '\'' +
                ", copropietario=" + copropietario +
                ", observaciones='" + observaciones + '\'' +
                ", ciuCedRuc='" + ciuCedRuc + '\'' +
                ", estaVendiendo=" + estaVendiendo +
                ", porcentajeAvalDivision=" + porcentajeAvalDivision +
                ", totalPorcentajeAvalDivision=" + totalPorcentajeAvalDivision +
                '}';
    }
}
