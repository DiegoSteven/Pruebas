package com.modulo.catastro.entities.view;


import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Date;

public class ServicioInformacionDto {

    private Long id;
    private String archivoId;
    private String tipo;
    private String descripcion;
    private String nombrearchivo;
    private String formato;
    private Long servicioId;
    private String estado;
    private Boolean requerido;
    private String codigo;
    private String reporte;
    private byte[] bytes;
    private BigDecimal valor;
    private Long servicioAdjuntoId;
    private Long solicitudDetalleId;
    private String usuarioRegistro;
    private String usuarioModifica;
    private Date fechaModifica;
    private Date fechaRegistro;
    private Boolean firmaElectronica;
    private Integer peso;
    private Integer cantidadFirmas;
    private PlatformFile archivo;
    private Integer servicioPadre;
    private Boolean adjuntoOnline;


    public ServicioInformacionDto() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }

    public Long getServicioId() {
        return servicioId;
    }

    public void setServicioId(Long servicioId) {
        this.servicioId = servicioId;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Boolean getRequerido() {
        return requerido;
    }

    public void setRequerido(Boolean requerido) {
        this.requerido = requerido;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public byte[] getBytes() {
        return bytes;
    }

    public void setBytes(byte[] bytes) {
        this.bytes = bytes;
    }

    public Long getServicioAdjuntoId() {
        return servicioAdjuntoId;
    }

    public void setServicioAdjuntoId(Long servicioAdjuntoId) {
        this.servicioAdjuntoId = servicioAdjuntoId;
    }

    public String getUsuarioRegistro() {
        return usuarioRegistro;
    }

    public void setUsuarioRegistro(String usuarioRegistro) {
        this.usuarioRegistro = usuarioRegistro;
    }

    public String getUsuarioModifica() {
        return usuarioModifica;
    }

    public void setUsuarioModifica(String usuarioModifica) {
        this.usuarioModifica = usuarioModifica;
    }

    public Date getFechaModifica() {
        return fechaModifica;
    }

    public void setFechaModifica(Date fechaModifica) {
        this.fechaModifica = fechaModifica;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Long getSolicitudDetalleId() {
        return solicitudDetalleId;
    }

    public void setSolicitudDetalleId(Long solicitudDetalleId) {
        this.solicitudDetalleId = solicitudDetalleId;
    }

    public Boolean getFirmaElectronica() {
        return firmaElectronica;
    }

    public void setFirmaElectronica(Boolean firmaElectronica) {
        this.firmaElectronica = firmaElectronica;
    }

    public Integer getPeso() {
        return peso;
    }

    public void setPeso(Integer peso) {
        this.peso = peso;
    }

    public String getArchivoId() {
        return archivoId;
    }

    public void setArchivoId(String archivoId) {
        this.archivoId = archivoId;
    }

    public String getNombrearchivo() {
        return nombrearchivo;
    }

    public void setNombrearchivo(String nombrearchivo) {
        this.nombrearchivo = nombrearchivo;
    }

    public Integer getCantidadFirmas() {
        return cantidadFirmas;
    }

    public void setCantidadFirmas(Integer cantidadFirmas) {
        this.cantidadFirmas = cantidadFirmas;
    }

    public PlatformFile getArchivo() {
        return archivo;
    }

    public void setArchivo(PlatformFile archivo) {
        this.archivo = archivo;
    }

    public Integer getServicioPadre() {
        return servicioPadre;
    }

    public void setServicioPadre(Integer servicioPadre) {
        this.servicioPadre = servicioPadre;
    }

    public String getReporte() {
        return reporte;
    }

    public void setReporte(String reporte) {
        this.reporte = reporte;
    }

    public Boolean getAdjuntoOnline() {
        return adjuntoOnline;
    }

    public void setAdjuntoOnline(Boolean adjuntoOnline) {
        this.adjuntoOnline = adjuntoOnline;
    }

    @Override
    public String toString() {
        return "ServicioInformacionDto{" +
                "id=" + id +
                ", archivoId='" + archivoId + '\'' +
                ", tipo='" + tipo + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", nombrearchivo='" + nombrearchivo + '\'' +
                ", formato='" + formato + '\'' +
                ", servicioId=" + servicioId +
                ", estado='" + estado + '\'' +
                ", requerido=" + requerido +
                ", codigo='" + codigo + '\'' +
                ", reporte='" + reporte + '\'' +
                ", bytes=" + Arrays.toString(bytes) +
                ", valor=" + valor +
                ", servicioAdjuntoId=" + servicioAdjuntoId +
                ", solicitudDetalleId=" + solicitudDetalleId +
                ", usuarioRegistro='" + usuarioRegistro + '\'' +
                ", usuarioModifica='" + usuarioModifica + '\'' +
                ", fechaModifica=" + fechaModifica +
                ", fechaRegistro=" + fechaRegistro +
                ", firmaElectronica=" + firmaElectronica +
                ", peso=" + peso +
                ", cantidadFirmas=" + cantidadFirmas +
                ", archivo=" + archivo +
                ", servicioPadre=" + servicioPadre +
                ", adjuntoOnline=" + adjuntoOnline +
                '}';
    }
}
