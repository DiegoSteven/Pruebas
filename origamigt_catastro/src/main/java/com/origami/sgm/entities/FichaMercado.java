/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.sgm.entities;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

/**
 *
 * @author ORIGAMI
 */


public class FichaMercado implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    private Long id;
    
    
    private Mercado mercado;
    
    
    private CatPredio predio;
    
    
    private Date fechaRegistro;
    
    private String correo;
    
    private String telefono;
    
    private String nombreCompletoConyuge;
    
    private String cedulaConyuge;
    
    private Boolean ocupPropietario;
    
    private Boolean ocupArrendado;
    
    private Boolean ocupOtro;
    
    private String ocupDescripcion;
    
    private BigInteger tipoOcupacionMeses;
    
    private BigInteger tipoOcupacionAnios;
    
    private String nroContrato;
    
    
    private Date contratoFecIni;
    
    
    private Date contratoFecFin;
    
    
    private Date contratoUltimoPago;
    
    private Boolean patenteMunicipal;
    
    private Boolean guardiaPrivada;
    
    private String tipoProducto;
    
    private BigInteger anioPatente;
    
    private Boolean mesa;
    
    private Boolean cobacha;
    
    private Boolean local;
    
    private Boolean madera;
    
    private Boolean hormigon;
    
    private Boolean metalica;
    
    private Boolean mixta;
    
    private Boolean contrato;
    
    private Boolean ultimoPago;
    
    private Boolean patente;
    
    private String observaciones;
    
    private String nombreEncuestador;
    
    private String secuenciaCenso;
    
    
    private Date fechaCreacion;
    
    
    private Date fechaModificacion;
    
    private String usuarioCreacion;
    
    private String usuarioModificacion;
    
    
    private CtlgItem estadoCivil;
    
    private BigInteger ocupante;
    
    private BigInteger arrendador;
    
    private String nroPuesto;
    
    private Boolean estado;
    
    private BigDecimal frente1;
    
    private BigDecimal frente2;
    
    private BigDecimal fondo1;
    
    private BigDecimal fondo2;
    
    private String nombreOcupante;
    
    private String nombreArrendador;
    
    private String identificacionOcupante;
    
    private String identificacionArrendador;
    
    private String regIdentificacionOcupante;
    
    private String regNacionalidadOcupante;
    
    private String regNombreOcupante;
    
    private String regEmailOcupante;
    
    private String regEstadoCivil;
    
    private String estadoLocal;

    public FichaMercado() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Mercado getMercado() {
        return mercado;
    }

    public void setMercado(Mercado mercado) {
        this.mercado = mercado;
    }

    public CatPredio getPredio() {
        return predio;
    }

    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getNombreCompletoConyuge() {
        return nombreCompletoConyuge;
    }

    public void setNombreCompletoConyuge(String nombreCompletoConyuge) {
        this.nombreCompletoConyuge = nombreCompletoConyuge;
    }

    public String getCedulaConyuge() {
        return cedulaConyuge;
    }

    public void setCedulaConyuge(String cedulaConyuge) {
        this.cedulaConyuge = cedulaConyuge;
    }

    public Boolean getOcupPropietario() {
        return ocupPropietario;
    }

    public void setOcupPropietario(Boolean ocupPropietario) {
        this.ocupPropietario = ocupPropietario;
    }

    public Boolean getOcupArrendado() {
        return ocupArrendado;
    }

    public void setOcupArrendado(Boolean ocupArrendado) {
        this.ocupArrendado = ocupArrendado;
    }

    public Boolean getOcupOtro() {
        return ocupOtro;
    }

    public void setOcupOtro(Boolean ocupOtro) {
        this.ocupOtro = ocupOtro;
    }

    public String getOcupDescripcion() {
        return ocupDescripcion;
    }

    public void setOcupDescripcion(String ocupDescripcion) {
        this.ocupDescripcion = ocupDescripcion;
    }

    public BigInteger getTipoOcupacionMeses() {
        return tipoOcupacionMeses;
    }

    public void setTipoOcupacionMeses(BigInteger tipoOcupacionMeses) {
        this.tipoOcupacionMeses = tipoOcupacionMeses;
    }

    public BigInteger getTipoOcupacionAnios() {
        return tipoOcupacionAnios;
    }

    public void setTipoOcupacionAnios(BigInteger tipoOcupacionAnios) {
        this.tipoOcupacionAnios = tipoOcupacionAnios;
    }

    public String getNroContrato() {
        return nroContrato;
    }

    public void setNroContrato(String nroContrato) {
        this.nroContrato = nroContrato;
    }

    public Date getContratoFecIni() {
        return contratoFecIni;
    }

    public void setContratoFecIni(Date contratoFecIni) {
        this.contratoFecIni = contratoFecIni;
    }

    public Date getContratoFecFin() {
        return contratoFecFin;
    }

    public void setContratoFecFin(Date contratoFecFin) {
        this.contratoFecFin = contratoFecFin;
    }

    public Date getContratoUltimoPago() {
        return contratoUltimoPago;
    }

    public void setContratoUltimoPago(Date contratoUltimoPago) {
        this.contratoUltimoPago = contratoUltimoPago;
    }

    public Boolean getPatenteMunicipal() {
        return patenteMunicipal;
    }

    public void setPatenteMunicipal(Boolean patenteMunicipal) {
        this.patenteMunicipal = patenteMunicipal;
    }

    public Boolean getGuardiaPrivada() {
        return guardiaPrivada;
    }

    public void setGuardiaPrivada(Boolean guardiaPrivada) {
        this.guardiaPrivada = guardiaPrivada;
    }

    public String getTipoProducto() {
        return tipoProducto;
    }

    public void setTipoProducto(String tipoProducto) {
        this.tipoProducto = tipoProducto;
    }

    public Boolean getMesa() {
        return mesa;
    }

    public void setMesa(Boolean mesa) {
        this.mesa = mesa;
    }

    public Boolean getCobacha() {
        return cobacha;
    }

    public void setCobacha(Boolean cobacha) {
        this.cobacha = cobacha;
    }

    public Boolean getLocal() {
        return local;
    }

    public void setLocal(Boolean local) {
        this.local = local;
    }

    public Boolean getMadera() {
        return madera;
    }

    public void setMadera(Boolean madera) {
        this.madera = madera;
    }

    public Boolean getHormigon() {
        return hormigon;
    }

    public void setHormigon(Boolean hormigon) {
        this.hormigon = hormigon;
    }

    public Boolean getMetalica() {
        return metalica;
    }

    public void setMetalica(Boolean metalica) {
        this.metalica = metalica;
    }

    public Boolean getMixta() {
        return mixta;
    }

    public void setMixta(Boolean mixta) {
        this.mixta = mixta;
    }

    public Boolean getContrato() {
        return contrato;
    }

    public void setContrato(Boolean contrato) {
        this.contrato = contrato;
    }

    public Boolean getUltimoPago() {
        return ultimoPago;
    }

    public void setUltimoPago(Boolean ultimoPago) {
        this.ultimoPago = ultimoPago;
    }

    public Boolean getPatente() {
        return patente;
    }

    public void setPatente(Boolean patente) {
        this.patente = patente;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getNombreEncuestador() {
        return nombreEncuestador;
    }

    public void setNombreEncuestador(String nombreEncuestador) {
        this.nombreEncuestador = nombreEncuestador;
    }

    public String getSecuenciaCenso() {
        return secuenciaCenso;
    }

    public void setSecuenciaCenso(String secuenciaCenso) {
        this.secuenciaCenso = secuenciaCenso;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public Date getFechaModificacion() {
        return fechaModificacion;
    }

    public void setFechaModificacion(Date fechaModificacion) {
        this.fechaModificacion = fechaModificacion;
    }

    public String getUsuarioCreacion() {
        return usuarioCreacion;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

    public String getUsuarioModificacion() {
        return usuarioModificacion;
    }

    public void setUsuarioModificacion(String usuarioModificacion) {
        this.usuarioModificacion = usuarioModificacion;
    }

    public CtlgItem getEstadoCivil() {
        return estadoCivil;
    }

    public void setEstadoCivil(CtlgItem estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public BigInteger getOcupante() {
        return ocupante;
    }

    public void setOcupante(BigInteger ocupante) {
        this.ocupante = ocupante;
    }

    public BigInteger getArrendador() {
        return arrendador;
    }

    public void setArrendador(BigInteger arrendador) {
        this.arrendador = arrendador;
    }

    public String getNroPuesto() {
        return nroPuesto;
    }

    public void setNroPuesto(String nroPuesto) {
        this.nroPuesto = nroPuesto;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public String getNombreOcupante() {
        return nombreOcupante;
    }

    public void setNombreOcupante(String nombreOcupante) {
        this.nombreOcupante = nombreOcupante;
    }

    public String getNombreArrendador() {
        return nombreArrendador;
    }

    public void setNombreArrendador(String nombreArrendador) {
        this.nombreArrendador = nombreArrendador;
    }

    public String getIdentificacionOcupante() {
        return identificacionOcupante;
    }

    public void setIdentificacionOcupante(String identificacionOcupante) {
        this.identificacionOcupante = identificacionOcupante;
    }

    public String getIdentificacionArrendador() {
        return identificacionArrendador;
    }

    public void setIdentificacionArrendador(String identificacionArrendador) {
        this.identificacionArrendador = identificacionArrendador;
    }

    public BigInteger getAnioPatente() {
        return anioPatente;
    }

    public void setAnioPatente(BigInteger anioPatente) {
        this.anioPatente = anioPatente;
    }

    public BigDecimal getFrente1() {
        return frente1;
    }

    public void setFrente1(BigDecimal frente1) {
        this.frente1 = frente1;
    }

    public BigDecimal getFrente2() {
        return frente2;
    }

    public void setFrente2(BigDecimal frente2) {
        this.frente2 = frente2;
    }

    public BigDecimal getFondo1() {
        return fondo1;
    }

    public void setFondo1(BigDecimal fondo1) {
        this.fondo1 = fondo1;
    }

    public BigDecimal getFondo2() {
        return fondo2;
    }

    public void setFondo2(BigDecimal fondo2) {
        this.fondo2 = fondo2;
    }

    public String getRegIdentificacionOcupante() {
        return regIdentificacionOcupante;
    }

    public void setRegIdentificacionOcupante(String regIdentificacionOcupante) {
        this.regIdentificacionOcupante = regIdentificacionOcupante;
    }

    public String getRegNacionalidadOcupante() {
        return regNacionalidadOcupante;
    }

    public void setRegNacionalidadOcupante(String regNacionalidadOcupante) {
        this.regNacionalidadOcupante = regNacionalidadOcupante;
    }

    public String getRegNombreOcupante() {
        return regNombreOcupante;
    }

    public void setRegNombreOcupante(String regNombreOcupante) {
        this.regNombreOcupante = regNombreOcupante;
    }

    public String getRegEmailOcupante() {
        return regEmailOcupante;
    }

    public void setRegEmailOcupante(String regEmailOcupante) {
        this.regEmailOcupante = regEmailOcupante;
    }


    public String getRegEstadoCivil() {
        return regEstadoCivil;
    }

    public void setRegEstadoCivil(String regEstadoCivil) {
        this.regEstadoCivil = regEstadoCivil;
    }

    public String getEstadoLocal() {
        return estadoLocal;
    }

    public void setEstadoLocal(String estadoLocal) {
        this.estadoLocal = estadoLocal;
    }

    @Override
    public String toString() {
        return "FichaMercado{" + "id=" + id + ", mercado=" + mercado + ", predio=" + predio + ", fechaRegistro=" + fechaRegistro + ", correo=" + correo + ", telefono=" + telefono + ", nombreCompletoConyuge=" + nombreCompletoConyuge + ", cedulaConyuge=" + cedulaConyuge + ", ocupPropietario=" + ocupPropietario + ", ocupArrendado=" + ocupArrendado + ", ocupOtro=" + ocupOtro + ", ocupDescripcion=" + ocupDescripcion + ", tipoOcupacionMeses=" + tipoOcupacionMeses + ", tipoOcupacionAnios=" + tipoOcupacionAnios + ", nroContrato=" + nroContrato + ", contratoFecIni=" + contratoFecIni + ", contratoFecFin=" + contratoFecFin + ", contratoUltimoPago=" + contratoUltimoPago + ", patenteMunicipal=" + patenteMunicipal + ", guardiaPrivada=" + guardiaPrivada + ", tipoProducto=" + tipoProducto + ", anioPatente=" + anioPatente + ", mesa=" + mesa + ", cobacha=" + cobacha + ", local=" + local + ", madera=" + madera + ", hormigon=" + hormigon + ", metalica=" + metalica + ", mixta=" + mixta + ", contrato=" + contrato + ", ultimoPago=" + ultimoPago + ", patente=" + patente + ", observaciones=" + observaciones + ", nombreEncuestador=" + nombreEncuestador + ", secuenciaCenso=" + secuenciaCenso + ", fechaCreacion=" + fechaCreacion + ", fechaModificacion=" + fechaModificacion + ", usuarioCreacion=" + usuarioCreacion + ", usuarioModificacion=" + usuarioModificacion + ", estadoCivil=" + estadoCivil + ", ocupante=" + ocupante + ", arrendador=" + arrendador + ", nroPuesto=" + nroPuesto + ", estado=" + estado + ", frente1=" + frente1 + ", frente2=" + frente2 + ", fondo1=" + fondo1 + ", fondo2=" + fondo2 + ", nombreOcupante=" + nombreOcupante + ", nombreArrendador=" + nombreArrendador + ", identificacionOcupante=" + identificacionOcupante + ", identificacionArrendador=" + identificacionArrendador + '}';
    }

}
