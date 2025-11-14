package com.modulo.catastro.entities.view;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.origami.catastro.extras.procesos.ventanilla.models.Departamento;

import java.io.Serializable;
import java.util.Date;

public class Servicio implements Serializable {

    private Long id;
    private String abreviatura;
    private String duracion;
    private String duracionText;
    private String estado;
    private Integer orden;
    private String nombre;
    private Boolean online;
    private Long padreItem;
    private String imagen;
    private String pagina;
    private Boolean aplicaPredio;
    private Boolean aplicaTasa;
    private Boolean pagoPredial;

    private Long tipoTramite;
    private String usuarioRegistro;
    private String usuarioModifica;
    private Date fechaModifica;
    private Date fechaRegistro;
    private String tipo;
    private String descripcion;
    private Boolean revisionDeudas;
    private String url;
    private String uso;
    private String lugarAtencion;
    private String horarioAtencion;
    private String procedimiento;
    private Boolean predioObligatorio;
    private ServicioAdjunto resultado;
    private Departamento departamento;
    private Long departamentoId;
    private String paginaInicioTramite;
    private String video;
    private String manual;
    private Boolean validaInstitucionPublica;
    private String tramiteInterno;
    private Boolean predioSolicitableTercero;
    private Boolean archivaTramite;


    public Servicio() {

    }

    @JsonCreator
    public Servicio(@JsonProperty("id") Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }

    public String getDuracion() {
        return duracion;
    }

    public void setDuracion(String duracion) {
        this.duracion = duracion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Integer getOrden() {
        return orden;
    }

    public void setOrden(Integer orden) {
        this.orden = orden;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Boolean getOnline() {
        return online;
    }

    public void setOnline(Boolean online) {
        this.online = online;
    }

    public Long getPadreItem() {
        return padreItem;
    }

    public void setPadreItem(Long padreItem) {
        this.padreItem = padreItem;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public String getPagina() {
        return pagina;
    }

    public void setPagina(String pagina) {
        this.pagina = pagina;
    }

    public Boolean getAplicaPredio() {
        return aplicaPredio;
    }

    public void setAplicaPredio(Boolean aplicaPredio) {
        this.aplicaPredio = aplicaPredio;
    }

    public Boolean getAplicaTasa() {
        return aplicaTasa;
    }

    public void setAplicaTasa(Boolean aplicaTasa) {
        this.aplicaTasa = aplicaTasa;
    }

    public Long getTipoTramite() {
        return tipoTramite;
    }

    public void setTipoTramite(Long tipoTramite) {
        this.tipoTramite = tipoTramite;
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

    public Boolean getRevisionDeudas() {
        return revisionDeudas;
    }

    public void setRevisionDeudas(Boolean revisionDeudas) {
        this.revisionDeudas = revisionDeudas;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getUso() {
        return uso;
    }

    public void setUso(String uso) {
        this.uso = uso;
    }

    public String getLugarAtencion() {
        return lugarAtencion;
    }

    public void setLugarAtencion(String lugarAtencion) {
        this.lugarAtencion = lugarAtencion;
    }

    public String getProcedimiento() {
        return procedimiento;
    }

    public void setProcedimiento(String procedimiento) {
        this.procedimiento = procedimiento;
    }

    public String getHorarioAtencion() {
        return horarioAtencion;
    }

    public void setHorarioAtencion(String horarioAtencion) {
        this.horarioAtencion = horarioAtencion;
    }

    public ServicioAdjunto getResultado() {
        return resultado;
    }

    public void setResultado(ServicioAdjunto resultado) {
        this.resultado = resultado;
    }

    public String getPaginaInicioTramite() {
        return paginaInicioTramite;
    }

    public void setPaginaInicioTramite(String paginaInicioTramite) {
        this.paginaInicioTramite = paginaInicioTramite;
    }

    public String getVideo() {
        return video;
    }

    public void setVideo(String video) {
        this.video = video;
    }

    public String getManual() {
        return manual;
    }

    public void setManual(String manual) {
        this.manual = manual;
    }

    public Boolean getPagoPredial() {
        return pagoPredial;
    }

    public void setPagoPredial(Boolean pagoPredial) {
        this.pagoPredial = pagoPredial;
    }

    public Boolean getPredioObligatorio() {
        return predioObligatorio;
    }

    public void setPredioObligatorio(Boolean predioObligatorio) {
        this.predioObligatorio = predioObligatorio;
    }

    public Departamento getDepartamento() {
        return departamento;
    }

    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }

    public Boolean getValidaInstitucionPublica() {
        return validaInstitucionPublica;
    }

    public void setValidaInstitucionPublica(Boolean validaInstitucionPublica) {
        this.validaInstitucionPublica = validaInstitucionPublica;
    }

    public String getTramiteInterno() {
        return tramiteInterno;
    }

    public void setTramiteInterno(String tramiteInterno) {
        this.tramiteInterno = tramiteInterno;
    }

    public String getDuracionText() {
        return duracionText;
    }

    public void setDuracionText(String duracionText) {
        this.duracionText = duracionText;
    }

    public Long getDepartamentoId() {
        return departamentoId;
    }

    public void setDepartamentoId(Long departamentoId) {
        this.departamentoId = departamentoId;
    }

    public Boolean getPredioSolicitableTercero() {
        return predioSolicitableTercero;
    }

    public void setPredioSolicitableTercero(Boolean predioSolicitableTercero) {
        this.predioSolicitableTercero = predioSolicitableTercero;
    }

    public Boolean getArchivaTramite() {
        return archivaTramite;
    }

    public void setArchivaTramite(Boolean archivaTramite) {
        this.archivaTramite = archivaTramite;
    }
}
