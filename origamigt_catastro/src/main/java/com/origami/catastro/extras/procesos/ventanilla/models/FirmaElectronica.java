/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.catastro.extras.procesos.ventanilla.models;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author ORIGAMI1
 */
public class FirmaElectronica implements Serializable {

    public String _id;
    private String archivo; //FIRMA ELECTRONICA .P12
    private String clave; // CLAVE DE LA FIRMA ELECTRONICA
    private Boolean estado;
    private Date fechaCreacion;
    private String tipoFirma; // information2 - QR { INFORMACION SALE SOLO INFO D LA FIRMA QR SALE LA INFO D LA FIRMA EN EL QR MAS LA URL DE CONSULTA }
    private String ubicacion; //DESDE DONDE SE FIRMA =V
    private String motivo; //NOMBRE DEL TRAMITE
    private String archivoFirmar; //ARCHIVO EN PDF
    private String archivoFirmado; //ARCHIVO EN PDF FIRMADO
    private String urlArchivoFirmado; //URL DE ARCHIVO EN PDF FIRMADO
    private String urlQr; //URL DEL ARCHIVO
    private Integer numeroPagina; //NUMERO DE LA PAGINA QUE NECESITA SER FIRMADA -- SI NO TIENE POR DEFAULT COJE LA ULTIMA
    private UsuarioDocs usuario;

    private String firmaDigital; //ARCHIVO DE RUTA DE IMAGEN DE LA FIRMA DIGITAL DE LA PERSONA
    private Integer numeroFirma; //Numero de veces que se ha firmado el documento por defecto debe ser 0
    /*
        Campos FirmaEc
     */
    private String estadoFirma; //Certificado revocado - Certificado caducado  - Certificado emitido por entidad certificadora
    private String uid;
    private String cn;
    private String emision;
    private Date fechaEmision;
    private Date fechaExpiracion;
    private String isuser;
    private Boolean esToken;
    /*
        Posicion de la firma
     */
    private String palabraDesde; //FIRMA HACIA ABAJO
    private String palabraHasta; //FIRMA HACIA ARRIBA
    private Integer movimientoX;
    private Integer movimientoY;

    private String posicionX;
    private String posicionY;

    private Boolean firmaCaducada;
    private String estadofirmaCaducada;
    private byte[] fileByte;

    public FirmaElectronica() {
    }

    public FirmaElectronica(UsuarioDocs usuario) {
        this.usuario = usuario;
    }

    public String getId() {
        return _id;
    }

    public void setId(String _id) {
        this._id = _id;
    }

    public String getArchivo() {
        return archivo;
    }

    public void setArchivo(String archivo) {
        this.archivo = archivo;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public UsuarioDocs getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioDocs usuario) {
        this.usuario = usuario;
    }

    public String getTipoFirma() {
        return tipoFirma;
    }

    public void setTipoFirma(String tipoFirma) {
        this.tipoFirma = tipoFirma;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getArchivoFirmar() {
        return archivoFirmar;
    }

    public void setArchivoFirmar(String archivoFirmar) {
        this.archivoFirmar = archivoFirmar;
    }

    public String getUrlQr() {
        return urlQr;
    }

    public void setUrlQr(String urlQr) {
        this.urlQr = urlQr;
    }

    public Integer getNumeroPagina() {
        return numeroPagina;
    }

    public void setNumeroPagina(Integer numeroPagina) {
        this.numeroPagina = numeroPagina;
    }

    public String getEstadoFirma() {
        return estadoFirma;
    }

    public void setEstadoFirma(String estadoFirma) {
        this.estadoFirma = estadoFirma;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getCn() {
        return cn;
    }

    public void setCn(String cn) {
        this.cn = cn;
    }

    public String getEmision() {
        return emision;
    }

    public void setEmision(String emision) {
        this.emision = emision;
    }

    public Date getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(Date fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public Date getFechaExpiracion() {
        return fechaExpiracion;
    }

    public void setFechaExpiracion(Date fechaExpiracion) {
        this.fechaExpiracion = fechaExpiracion;
    }

    public String getIsuser() {
        return isuser;
    }

    public void setIsuser(String isuser) {
        this.isuser = isuser;
    }

    public String getFirmaDigital() {
        return firmaDigital;
    }

    public void setFirmaDigital(String firmaDigital) {
        this.firmaDigital = firmaDigital;
    }

    public Integer getNumeroFirma() {
        return numeroFirma;
    }

    public void setNumeroFirma(Integer numeroFirma) {
        this.numeroFirma = numeroFirma;
    }

    public String getArchivoFirmado() {
        return archivoFirmado;
    }

    public void setArchivoFirmado(String archivoFirmado) {
        this.archivoFirmado = archivoFirmado;
    }

    public String getPosicionX() {
        return posicionX;
    }

    public void setPosicionX(String posicionX) {
        this.posicionX = posicionX;
    }

    public String getPosicionY() {
        return posicionY;
    }

    public void setPosicionY(String posicionY) {
        this.posicionY = posicionY;
    }

    public String getUrlArchivoFirmado() {
        return urlArchivoFirmado;
    }

    public void setUrlArchivoFirmado(String urlArchivoFirmado) {
        this.urlArchivoFirmado = urlArchivoFirmado;
    }

    public Boolean getFirmaCaducada() {
        return firmaCaducada;
    }

    public void setFirmaCaducada(Boolean firmaCaducada) {
        this.firmaCaducada = firmaCaducada;
    }

    public String getEstadofirmaCaducada() {
        return estadofirmaCaducada;
    }

    public void setEstadofirmaCaducada(String estadofirmaCaducada) {
        this.estadofirmaCaducada = estadofirmaCaducada;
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

    public Boolean getEsToken() {
        return esToken;
    }

    public void setEsToken(Boolean esToken) {
        this.esToken = esToken;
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

    public byte[] getFileByte() {
        return fileByte;
    }

    public void setFileByte(byte[] fileByte) {
        this.fileByte = fileByte;
    }

    @Override
    public String toString() {
        return "FirmaElectronica{" + "_id=" + _id + ", archivo=" + archivo + ", clave=" + clave + ", estado=" + estado + ", fechaCreacion=" + fechaCreacion + ", tipoFirma=" + tipoFirma + ", ubicacion=" + ubicacion + ", motivo=" + motivo + ", archivoFirmar=" + archivoFirmar + ", archivoFirmado=" + archivoFirmado + ", urlArchivoFirmado=" + urlArchivoFirmado + ", urlQr=" + urlQr + ", numeroPagina=" + numeroPagina + ", usuario=" + usuario + ", firmaDigital=" + firmaDigital + ", numeroFirma=" + numeroFirma + ", estadoFirma=" + estadoFirma + ", uid=" + uid + ", cn=" + cn + ", emision=" + emision + ", fechaEmision=" + fechaEmision + ", fechaExpiracion=" + fechaExpiracion + ", isuser=" + isuser + ", posicionX1=" + posicionX + ", posicionY =" + posicionY + ", firmaCaducada=" + firmaCaducada + ", estadofirmaCaducada=" + estadofirmaCaducada + '}';
    }

}
