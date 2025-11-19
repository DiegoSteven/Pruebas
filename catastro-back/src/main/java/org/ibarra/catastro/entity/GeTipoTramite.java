package org.ibarra.catastro.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigInteger;

@Entity
@Table(name = "ge_tipo_tramite")
public class GeTipoTramite implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "mostrar_estadistica")
    private Boolean mostrarEstadistica;

    @Column(name = "ren_tipo_liquidacion")
    private BigInteger renTipoLiquidacion;

    @Column(name = "descripcion")
    private String descripcion;

    @Column(name = "datos_predio")
    private Boolean datosPredio;

    @Column(name = "activitykey")
    private String activitykey;

    @Column(name = "carpeta")
    private String carpeta;

    @Column(name = "user_direccion")
    private String userDireccion;

    @Column(name = "forma_calculo")
    private String formaCalculo;

    @Column(name = "descripcion_tramite")
    private String descripcionTramite;

    @Column(name = "estado")
    private Boolean estado;

    @Column(name = "document_id_alfresco")
    private String documentIdAlfresco;

    @Column(name = "url_enlace_video")
    private String urlEnlaceVideo;

    @Column(name = "pagina_solicitada")
    private String paginaSolicitada;

    @Column(name = "archivo_bpmn")
    private String archivoBpmn;

    @Column(name = "documento_ficha_tecnica")
    private String documentoFichaTecnica;

    @Column(name = "abreviatura")
    private String abreviatura;

    @Column(name = "mail_from")
    private String mailFrom;

    @Column(name = "mail_footer")
    private String mailFooter;

    @Column(name = "tiene_digitalizacion")
    private Boolean tieneDigitalizacion;

    @Column(name = "asignacion_manual")
    private Boolean asignacionManual;

    @Column(name = "mail_departamento_responsable")
    private String mailDepartamentoResponsable;

    @Column(name = "facelet_inicial")
    private String faceletInicial;

    @Column(name = "flag_one")
    private Boolean flagOne;

    @Column(name = "llega_catastro")
    private Boolean llegaCatastro;

    @Column(name = "tipo_req_ws")
    private Long tipoReqWs;

    @Column(name = "id_proceso_temp")
    private String idProcesoTemp;

    @Column(name = "roles_perm")
    private String rolesPerm;

    @Column(name = "tiene_valija")
    private Boolean tieneValija;

    // Relaciones (ajusta los nombres de las columnas y entidades según tu modelo)
    @ManyToOne
    @JoinColumn(name = "disparador")
    private DisparadorTramites disparador;

    @ManyToOne
    @JoinColumn(name = "departamento")
    private GeDepartamento departamento;

    @ManyToOne
    @JoinColumn(name = "tipo_proceso")
    private GeTipoProcesos tipoProceso;

    @ManyToOne
    @JoinColumn(name = "rol")
    private AclRol rol;

    // Getters y setters

    public GeTipoTramite() {}

    public GeTipoTramite(Long id) {
        this.id = id;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Boolean getMostrarEstadistica() { return mostrarEstadistica; }
    public void setMostrarEstadistica(Boolean mostrarEstadistica) { this.mostrarEstadistica = mostrarEstadistica; }

    public BigInteger getRenTipoLiquidacion() { return renTipoLiquidacion; }
    public void setRenTipoLiquidacion(BigInteger renTipoLiquidacion) { this.renTipoLiquidacion = renTipoLiquidacion; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Boolean getDatosPredio() { return datosPredio; }
    public void setDatosPredio(Boolean datosPredio) { this.datosPredio = datosPredio; }

    public String getActivitykey() { return activitykey; }
    public void setActivitykey(String activitykey) { this.activitykey = activitykey; }

    public String getCarpeta() { return carpeta; }
    public void setCarpeta(String carpeta) { this.carpeta = carpeta; }

    public String getUserDireccion() { return userDireccion; }
    public void setUserDireccion(String userDireccion) { this.userDireccion = userDireccion; }

    public String getFormaCalculo() { return formaCalculo; }
    public void setFormaCalculo(String formaCalculo) { this.formaCalculo = formaCalculo; }

    public String getDescripcionTramite() { return descripcionTramite; }
    public void setDescripcionTramite(String descripcionTramite) { this.descripcionTramite = descripcionTramite; }

    public Boolean getEstado() { return estado; }
    public void setEstado(Boolean estado) { this.estado = estado; }

    public String getDocumentIdAlfresco() { return documentIdAlfresco; }
    public void setDocumentIdAlfresco(String documentIdAlfresco) { this.documentIdAlfresco = documentIdAlfresco; }

    public String getUrlEnlaceVideo() { return urlEnlaceVideo; }
    public void setUrlEnlaceVideo(String urlEnlaceVideo) { this.urlEnlaceVideo = urlEnlaceVideo; }

    public String getPaginaSolicitada() { return paginaSolicitada; }
    public void setPaginaSolicitada(String paginaSolicitada) { this.paginaSolicitada = paginaSolicitada; }

    public String getArchivoBpmn() { return archivoBpmn; }
    public void setArchivoBpmn(String archivoBpmn) { this.archivoBpmn = archivoBpmn; }

    public String getDocumentoFichaTecnica() { return documentoFichaTecnica; }
    public void setDocumentoFichaTecnica(String documentoFichaTecnica) { this.documentoFichaTecnica = documentoFichaTecnica; }

    public String getAbreviatura() { return abreviatura; }
    public void setAbreviatura(String abreviatura) { this.abreviatura = abreviatura; }

    public String getMailFrom() { return mailFrom; }
    public void setMailFrom(String mailFrom) { this.mailFrom = mailFrom; }

    public String getMailFooter() { return mailFooter; }
    public void setMailFooter(String mailFooter) { this.mailFooter = mailFooter; }

    public Boolean getTieneDigitalizacion() { return tieneDigitalizacion; }
    public void setTieneDigitalizacion(Boolean tieneDigitalizacion) { this.tieneDigitalizacion = tieneDigitalizacion; }

    public Boolean getAsignacionManual() { return asignacionManual; }
    public void setAsignacionManual(Boolean asignacionManual) { this.asignacionManual = asignacionManual; }

    public String getMailDepartamentoResponsable() { return mailDepartamentoResponsable; }
    public void setMailDepartamentoResponsable(String mailDepartamentoResponsable) { this.mailDepartamentoResponsable = mailDepartamentoResponsable; }

    public String getFaceletInicial() { return faceletInicial; }
    public void setFaceletInicial(String faceletInicial) { this.faceletInicial = faceletInicial; }

    public Boolean getFlagOne() { return flagOne; }
    public void setFlagOne(Boolean flagOne) { this.flagOne = flagOne; }

    public Boolean getLlegaCatastro() { return llegaCatastro; }
    public void setLlegaCatastro(Boolean llegaCatastro) { this.llegaCatastro = llegaCatastro; }

    public Long getTipoReqWs() { return tipoReqWs; }
    public void setTipoReqWs(Long tipoReqWs) { this.tipoReqWs = tipoReqWs; }

    public String getIdProcesoTemp() { return idProcesoTemp; }
    public void setIdProcesoTemp(String idProcesoTemp) { this.idProcesoTemp = idProcesoTemp; }

    public String getRolesPerm() { return rolesPerm; }
    public void setRolesPerm(String rolesPerm) { this.rolesPerm = rolesPerm; }

    public Boolean getTieneValija() { return tieneValija; }
    public void setTieneValija(Boolean tieneValija) { this.tieneValija = tieneValija; }

    public DisparadorTramites getDisparador() { return disparador; }
    public void setDisparador(DisparadorTramites disparador) { this.disparador = disparador; }

    public GeDepartamento getDepartamento() { return departamento; }
    public void setDepartamento(GeDepartamento departamento) { this.departamento = departamento; }

    public GeTipoProcesos getTipoProceso() { return tipoProceso; }
    public void setTipoProceso(GeTipoProcesos tipoProceso) { this.tipoProceso = tipoProceso; }

    public AclRol getRol() { return rol; }
    public void setRol(AclRol rol) { this.rol = rol; }

    // hashCode, equals y toString

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof GeTipoTramite)) {
            return false;
        }
        GeTipoTramite other = (GeTipoTramite) object;
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public String toString() {
        return "" + id + "";
    }

    public void setUnidadAdministrativa(GeDepartamento departamento) {
        this.departamento = departamento;
    }

    public GeDepartamento getUnidadAdministrativa() {
        return this.departamento;
    }
}