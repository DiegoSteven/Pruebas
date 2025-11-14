package com.modulo.catastro.entities.view;


import java.util.Date;
import java.util.List;

public class TrlTramiteContribuyenteDto {
    private Integer id;
    private Integer idTipoTramite;
    private String contribuyente;
    private String estado;
    private Date fechaRegistro;
    private Date fechaFin;
    private Integer bandejaAsignacion;
    private String usuarioAsignacion;
    private String numQuipux;
    private String comentario;
    private String documentoGenerado;
    private String path;
    private String profesion;
    private String tipoTramiteNombre;
    private String tipoTramiteDescripcion;
    private List<ServicioInformacionDto> adjuntos;

    public TrlTramiteContribuyenteDto() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getIdTipoTramite() {
        return idTipoTramite;
    }

    public void setIdTipoTramite(Integer idTipoTramite) {
        this.idTipoTramite = idTipoTramite;
    }

    public String getContribuyente() {
        return contribuyente;
    }

    public void setContribuyente(String contribuyente) {
        this.contribuyente = contribuyente;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public Integer getBandejaAsignacion() {
        return bandejaAsignacion;
    }

    public void setBandejaAsignacion(Integer bandejaAsignacion) {
        this.bandejaAsignacion = bandejaAsignacion;
    }

    public String getUsuarioAsignacion() {
        return usuarioAsignacion;
    }

    public void setUsuarioAsignacion(String usuarioAsignacion) {
        this.usuarioAsignacion = usuarioAsignacion;
    }

    public String getNumQuipux() {
        return numQuipux;
    }

    public void setNumQuipux(String numQuipux) {
        this.numQuipux = numQuipux;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public String getDocumentoGenerado() {
        return documentoGenerado;
    }

    public void setDocumentoGenerado(String documentoGenerado) {
        this.documentoGenerado = documentoGenerado;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getProfesion() {
        return profesion;
    }

    public void setProfesion(String profesion) {
        this.profesion = profesion;
    }


    public String getTipoTramiteNombre() {
        return tipoTramiteNombre;
    }

    public void setTipoTramiteNombre(String tipoTramiteNombre) {
        this.tipoTramiteNombre = tipoTramiteNombre;
    }

    public String getTipoTramiteDescripcion() {
        return tipoTramiteDescripcion;
    }

    public void setTipoTramiteDescripcion(String tipoTramiteDescripcion) {
        this.tipoTramiteDescripcion = tipoTramiteDescripcion;
    }

    public List<ServicioInformacionDto> getAdjuntos() {
        return adjuntos;
    }

    public void setAdjuntos(List<ServicioInformacionDto> adjuntos) {
        this.adjuntos = adjuntos;
    }
}
