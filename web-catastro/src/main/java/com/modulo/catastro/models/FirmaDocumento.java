/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.modulo.catastro.models;

import com.modulo.catastro.models.configuracion.CatalogoItem;
import com.modulo.catastro.models.session.UsuarioDocs;

import java.util.Date;
import java.util.Objects;

/**
 * @author ORIGAMI
 */
public class FirmaDocumento {

    private Long id;
    private CatalogoItem tipo;
    private CatalogoItem estado;
    private Long servidor;
    private String tramite;
    private Long referencia;
    private Integer movimientoX;
    private Integer movimientoY;
    private Integer posicionX;
    private Integer posicionY;
    private String usuario;
    private String motivo;
    private String palabraDesde;
    private String palabraHasta;
    private String documento;
    private String detalle;
    private String modulo;
    private Date fecha;
    private Date fechaFirma;
    private Integer numeroPagina;
    private Boolean manual;
    private UsuarioDocs usuarioDocs;
    private String documentoFirmado;

    public FirmaDocumento() {
        modulo = "RECAUDACION";
    }

    public FirmaDocumento(CatalogoItem tipo, Long referencia) {
        this.tipo = tipo;
        this.referencia = referencia;
    }

    public FirmaDocumento(CatalogoItem tipo, Long referencia, CatalogoItem estado, Long servidor) {
        this.tipo = tipo;
        this.referencia = referencia;
        this.servidor = servidor;
        this.estado = estado;
    }

    public FirmaDocumento(CatalogoItem tipo, CatalogoItem estado, Long referencia) {
        this.tipo = tipo;
        this.estado = estado;
        this.referencia = referencia;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTramite() {
        return tramite;
    }

    public void setTramite(String tramite) {
        this.tramite = tramite;
    }

    public Long getReferencia() {
        return referencia;
    }

    public void setReferencia(Long referencia) {
        this.referencia = referencia;
    }

    public Integer getMovimientoX() {
        return movimientoX;
    }

    public void setMovimientoX(Integer movimientoX) {
        this.movimientoX = movimientoX;
    }

    public Integer getMovimientoY() {
        return movimientoY;
    }

    public void setMovimientoY(Integer movimientoY) {
        this.movimientoY = movimientoY;
    }

    public Integer getPosicionX() {
        return posicionX;
    }

    public void setPosicionX(Integer posicionX) {
        this.posicionX = posicionX;
    }

    public Integer getPosicionY() {
        return posicionY;
    }

    public void setPosicionY(Integer posicionY) {
        this.posicionY = posicionY;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getPalabraDesde() {
        return palabraDesde;
    }

    public void setPalabraDesde(String palabraDesde) {
        this.palabraDesde = palabraDesde;
    }

    public String getPalabraHasta() {
        return palabraHasta;
    }

    public void setPalabraHasta(String palabraHasta) {
        this.palabraHasta = palabraHasta;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Date getFechaFirma() {
        return fechaFirma;
    }

    public void setFechaFirma(Date fechaFirma) {
        this.fechaFirma = fechaFirma;
    }

    public UsuarioDocs getUsuarioDocs() {
        return usuarioDocs;
    }

    public void setUsuarioDocs(UsuarioDocs usuarioDocs) {
        this.usuarioDocs = usuarioDocs;
    }

    public Long getServidor() {
        return servidor;
    }

    public void setServidor(Long servidor) {
        this.servidor = servidor;
    }

    public CatalogoItem getTipo() {
        return tipo;
    }

    public void setTipo(CatalogoItem tipo) {
        this.tipo = tipo;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    public CatalogoItem getEstado() {
        return estado;
    }

    public void setEstado(CatalogoItem estado) {
        this.estado = estado;
    }

    public String getModulo() {
        return modulo;
    }

    public void setModulo(String modulo) {
        this.modulo = modulo;
    }

    public Integer getNumeroPagina() {
        return numeroPagina;
    }

    public void setNumeroPagina(Integer numeroPagina) {
        this.numeroPagina = numeroPagina;
    }

    public Boolean getManual() {
        return manual;
    }

    public void setManual(Boolean manual) {
        this.manual = manual;
    }

    public String getDocumentoFirmado() {
        return documentoFirmado;
    }

    public void setDocumentoFirmado(String documentoFirmado) {
        this.documentoFirmado = documentoFirmado;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 37 * hash + Objects.hashCode(this.id);
        hash = 37 * hash + Objects.hashCode(this.documento);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final FirmaDocumento other = (FirmaDocumento) obj;
        if (!Objects.equals(this.documento, other.documento)) {
            return false;
        }
        return Objects.equals(this.id, other.id);
    }

    @Override
    public String toString() {
        return "FirmaDocumento{" + "id=" + id + ", tipo=" + tipo + ", estado=" + estado + ", servidor=" + servidor + ", tramite=" + tramite + ", referencia=" + referencia + ", movimientoX=" + movimientoX + ", movimientoY=" + movimientoY + ", usuario=" + usuario + ", motivo=" + motivo + ", palabraDesde=" + palabraDesde + ", palabraHasta=" + palabraHasta + ", documento=" + documento + ", detalle=" + detalle + ", fecha=" + fecha + ", fechaFirma=" + fechaFirma + ", usuarioDocs=" + usuarioDocs + '}';
    }

}
