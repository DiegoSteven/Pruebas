/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigInteger;

/**
 * @author AngelNavarro
 */
@Entity
@Table(name = "ge_tipo_tramite", schema = EsquemaConfig.APP1)

public class GeTipoTramite implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "mostrar_estadistica")
    private Boolean mostrarEstadistica;
    @Column(name = "ren_tipo_liquidacion")
    private BigInteger renTipoLiquidacion;
    @Column(name = "descripcion", length = 100)
    private String descripcion;
    @Column(name = "datos_predio")
    private Boolean datosPredio;
    @Column(name = "activitykey", length = 255)
    private String activitykey;
    @Column(name = "carpeta", length = 100)
    private String carpeta;
    @Column(name = "user_direccion", length = 50)
    private String userDireccion;
    @Column(name = "forma_calculo", length = 4000)
    private String formaCalculo;
    @Column(name = "descripcion_tramite", length = 4000)
    private String descripcionTramite;
    @Column(name = "estado")
    private Boolean estado;
    @Column(name = "document_id_alfresco", length = 255)
    private String documentIdAlfresco;
    @Column(name = "url_enlace_video", length = 255)
    private String urlEnlaceVideo;
    @Column(name = "pagina_solicitada", length = 250)
    private String paginaSolicitada;
    @Column(name = "archivo_bpmn", length = 100)
    private String archivoBpmn;
    @Column(name = "documento_ficha_tecnica", length = 255)
    private String documentoFichaTecnica;
    @Column(name = "abreviatura", length = 50)
    private String abreviatura;
    @Column(name = "mail_from", length = 40)
    private String mailFrom;
    @Column(name = "mail_footer", length = 2147483647, columnDefinition = EsquemaConfig.LONG_TEXT_TYPE)
    private String mailFooter;
    @Column(name = "tiene_digitalizacion")
    private Boolean tieneDigitalizacion;
    @Column(name = "asignacion_manual")
    private Boolean asignacionManual;
    @Column(name = "mail_departamento_responsable", length = 60)
    private String mailDepartamentoResponsable;
    @Column(name = "facelet_inicial", length = 200)
    private String faceletInicial;
    @Column(name = "flag_one")
    private Boolean flagOne; // SE LO USA PARA CUANDO ESTE LISTO RECAUDACIONES EN LA BASE SE CAMBIA A TRUE
    @Column(name = "llega_catastro")
    private Boolean llegaCatastro;
    @Column(name = "tipo_req_ws")
    private Long tipoReqWs;
    @Column(name = "id_proceso_temp", length = 100)
    private String idProcesoTemp;
    @Column(name = "roles_perm", length = 200)
    private String rolesPerm;
    @Column(name = "tiene_valija")
    private Boolean tieneValija;
    @JoinColumn(name = "disparador", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private DisparadorTramites disparador;
    @JoinColumn(name = "departamento", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private GeDepartamento departamento;
    @JoinColumn(name = "tipo_proceso", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private GeTipoProcesos tipoProceso;


    /**
     *
     */
    public GeTipoTramite() {
    }

    /**
     * @param id
     */
    public GeTipoTramite(Long id) {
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
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * @param descripcion
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * @return
     */
    public Boolean getDatosPredio() {
        return datosPredio;
    }

    /**
     * @param datosPredio
     */
    public void setDatosPredio(Boolean datosPredio) {
        this.datosPredio = datosPredio;
    }

    /**
     * @return
     */
    public String getActivitykey() {
        return activitykey;
    }

    /**
     * @param activitykey
     */
    public void setActivitykey(String activitykey) {
        this.activitykey = activitykey;
    }

    /**
     * @return
     */
    public String getCarpeta() {
        return carpeta;
    }

    /**
     * @param carpeta
     */
    public void setCarpeta(String carpeta) {
        this.carpeta = carpeta;
    }

    /**
     * @return
     */
    public String getUserDireccion() {
        return userDireccion;
    }

    /**
     * @param userDireccion
     */
    public void setUserDireccion(String userDireccion) {
        this.userDireccion = userDireccion;
    }

    /**
     * @return
     */
    public String getFormaCalculo() {
        return formaCalculo;
    }

    /**
     * @param formaCalculo
     */
    public void setFormaCalculo(String formaCalculo) {
        this.formaCalculo = formaCalculo;
    }

    /**
     * @return
     */
    public String getDescripcionTramite() {
        return descripcionTramite;
    }

    /**
     * @param descripcionTramite
     */
    public void setDescripcionTramite(String descripcionTramite) {
        this.descripcionTramite = descripcionTramite;
    }

    /**
     * @return
     */
    public Boolean getEstado() {
        return estado;
    }

    /**
     * @param estado
     */
    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    /**
     * @return
     */
    public String getDocumentIdAlfresco() {
        return documentIdAlfresco;
    }

    /**
     * @param documentIdAlfresco
     */
    public void setDocumentIdAlfresco(String documentIdAlfresco) {
        this.documentIdAlfresco = documentIdAlfresco;
    }

    /**
     * @return
     */
    public String getUrlEnlaceVideo() {
        return urlEnlaceVideo;
    }

    /**
     * @param urlEnlaceVideo
     */
    public void setUrlEnlaceVideo(String urlEnlaceVideo) {
        this.urlEnlaceVideo = urlEnlaceVideo;
    }

    /**
     * @return
     */
    public String getPaginaSolicitada() {
        return paginaSolicitada;
    }

    /**
     * @param paginaSolicitada
     */
    public void setPaginaSolicitada(String paginaSolicitada) {
        this.paginaSolicitada = paginaSolicitada;
    }

    /**
     * @return
     */
    public String getArchivoBpmn() {
        return archivoBpmn;
    }

    /**
     * @param archivoBpmn
     */
    public void setArchivoBpmn(String archivoBpmn) {
        this.archivoBpmn = archivoBpmn;
    }

    /**
     * @return
     */
    public String getDocumentoFichaTecnica() {
        return documentoFichaTecnica;
    }

    /**
     * @param documentoFichaTecnica
     */
    public void setDocumentoFichaTecnica(String documentoFichaTecnica) {
        this.documentoFichaTecnica = documentoFichaTecnica;
    }

    /**
     * @return
     */
    public String getAbreviatura() {
        return abreviatura;
    }

    /**
     * @param abreviatura
     */
    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }

    /**
     * @return
     */
    public String getMailFrom() {
        return mailFrom;
    }

    /**
     * @param mailFrom
     */
    public void setMailFrom(String mailFrom) {
        this.mailFrom = mailFrom;
    }

    /**
     * @return
     */
    public String getMailFooter() {
        return mailFooter;
    }

    /**
     * @param mailFooter
     */
    public void setMailFooter(String mailFooter) {
        this.mailFooter = mailFooter;
    }

    /**
     * @return
     */
    public Boolean getTieneDigitalizacion() {
        return tieneDigitalizacion;
    }

    /**
     * @param tieneDigitalizacion
     */
    public void setTieneDigitalizacion(Boolean tieneDigitalizacion) {
        this.tieneDigitalizacion = tieneDigitalizacion;
    }

    /**
     * @return
     */
    public String getMailDepartamentoResponsable() {
        return mailDepartamentoResponsable;
    }

    /**
     * @param mailDepartamentoResponsable
     */
    public void setMailDepartamentoResponsable(String mailDepartamentoResponsable) {
        this.mailDepartamentoResponsable = mailDepartamentoResponsable;
    }

    /**
     * @return
     */
    public String getFaceletInicial() {
        return faceletInicial;
    }

    /**
     * @param faceletInicial
     */
    public void setFaceletInicial(String faceletInicial) {
        this.faceletInicial = faceletInicial;
    }

    /**
     * @return
     */
    public Boolean getFlagOne() {
        return flagOne;
    }

    /**
     * @param flagOne
     */
    public void setFlagOne(Boolean flagOne) {
        this.flagOne = flagOne;
    }

    /**
     * @return
     */
    public Boolean getLlegaCatastro() {
        return llegaCatastro;
    }

    /**
     * @param llegaCatastro
     */
    public void setLlegaCatastro(Boolean llegaCatastro) {
        this.llegaCatastro = llegaCatastro;
    }

    /**
     * @return
     */
    public Boolean getAsignacionManual() {
        return asignacionManual;
    }

    /**
     * @param asignacionManual
     */
    public void setAsignacionManual(Boolean asignacionManual) {
        this.asignacionManual = asignacionManual;
    }

    /**
     * @return
     */
    public GeTipoProcesos getTipoProceso() {
        return tipoProceso;
    }

    /**
     * @param tipoProceso
     */
    public void setTipoProceso(GeTipoProcesos tipoProceso) {
        this.tipoProceso = tipoProceso;
    }

    /**
     * @return
     */
    public DisparadorTramites getDisparador() {
        return disparador;
    }

    /**
     * @param disparador
     */
    public void setDisparador(DisparadorTramites disparador) {
        this.disparador = disparador;
    }

    /**
     * @return
     */
    public String getIdProcesoTemp() {
        return idProcesoTemp;
    }

    /**
     * @param idProcesoTemp
     */
    public void setIdProcesoTemp(String idProcesoTemp) {
        this.idProcesoTemp = idProcesoTemp;
    }

    /**
     * @return
     */
    public GeDepartamento getDepartamento() {
        return departamento;
    }

    /**
     * @param departamento
     */
    public void setDepartamento(GeDepartamento departamento) {
        this.departamento = departamento;
    }

    /**
     * @return
     */
    public Boolean getMostrarEstadistica() {
        return mostrarEstadistica;
    }

    /**
     * @param mostrarEstadistica
     */
    public void setMostrarEstadistica(Boolean mostrarEstadistica) {
        this.mostrarEstadistica = mostrarEstadistica;
    }

    /**
     * @return
     */
    public BigInteger getRenTipoLiquidacion() {
        return renTipoLiquidacion;
    }

    /**
     * @param renTipoLiquidacion
     */
    public void setRenTipoLiquidacion(BigInteger renTipoLiquidacion) {
        this.renTipoLiquidacion = renTipoLiquidacion;
    }

    /**
     * @return
     */
    public String getRolesPerm() {
        return rolesPerm;
    }

    /**
     * @param rolesPerm
     */
    public void setRolesPerm(String rolesPerm) {
        this.rolesPerm = rolesPerm;
    }

    /**
     * @return
     */
    public Boolean getTieneValija() {
        return tieneValija;
    }

    /**
     * @param tieneValija
     */
    public void setTieneValija(Boolean tieneValija) {
        this.tieneValija = tieneValija;
    }

    /**
     * @return
     */
    public Long getTipoReqWs() {
        return tipoReqWs;
    }

    /**
     * @param tipoReqWs
     */
    public void setTipoReqWs(Long tipoReqWs) {
        this.tipoReqWs = tipoReqWs;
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

    /**
     * @param departamento
     */
    public void setUnidadAdministrativa(GeDepartamento departamento) {
        this.departamento = departamento;
    }

    public GeDepartamento getUnidadAdministrativa() {
        return this.departamento;
    }
}
