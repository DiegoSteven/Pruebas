/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity.ordentrabajo;

import com.google.gson.annotations.Expose;
import jakarta.persistence.*;
import org.ibarra.catastro.entity.AclUser;
import org.ibarra.catastro.entity.CatCiudadela;
import org.ibarra.catastro.entity.CatParroquia;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;

/**
 * @author AngelNavarro
 */
@Entity
@Table(name = "orden_trabajo", schema = EsquemaConfig.FLOW, uniqueConstraints = {
        @UniqueConstraint(columnNames = {"num_orden"})})
@SequenceGenerator(name = "orden_seq", sequenceName = EsquemaConfig.FLOW + ".orden_seq", allocationSize = 1, schema = EsquemaConfig.FLOW)
public class OrdenTrabajo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "orden_seq")
    @Expose
    private Long id;
    @Column(name = "num_orden", nullable = false)
    @Expose
    private Long numOrden;
    @Column(name = "fec_ini")
    @Temporal(TemporalType.DATE)
    @Expose
    private Date fecIni;
    @Column(name = "fec_fin")
    @Temporal(TemporalType.DATE)
    @Expose
    private Date fecFin;
    @Column(name = "sector")
    @Expose
    private String sector;
    @Column(name = "zona")
    @Expose
    private String zona;
    @Column(name = "mz")
    @Expose
    private String mz;
    @Column(name = "cdla")
    private String cdla;
    @Column(name = "solar")
    @Expose
    private String solar;
    @Column(name = "mzdiv")
    private String mzdiv;
    @Column(name = "estado_ot", length = 2)
    @Expose
    private String estadoOt;
    @Column(name = "observaciones")
    @Expose
    private String observaciones;
    @Column(name = "usr_cre", length = 100)
    @Expose
    private String usrCre;
    @Column(name = "fec_cre")
    @Temporal(TemporalType.TIMESTAMP)
    @Expose
    private Date fecCre;
    @Column(name = "usr_act", length = 100)
    private String usrAct;
    @Column(name = "fec_act")
    @Temporal(TemporalType.TIMESTAMP)
    @Expose
    private Date fecAct;
    @Column(name = "estado")
    @Expose
    private Boolean estado;
    @JoinColumn(name = "responsable", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    private AclUser responsable;
    @JoinColumn(name = "responsable_aux", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    private AclUser responsableAux;
    @JoinColumn(name = "supervisor", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    private AclUser supervisor;
    @JoinColumn(name = "urbanizacion", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CatCiudadela urbanizacion;
    @JoinColumn(name = "parroquia", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    private CatParroquia parroquia;
    @OneToMany(mappedBy = "orden", fetch = FetchType.LAZY)
    @Expose
    private Collection<OrdenDet> ordenDetCollection;
    @Column(name = "num_tramite")
    @Expose
    private String numTramite;
    @Column(name = "observacion")
    @Expose
    private String observacion;
    @Column(name = "actividades")
    @Expose
    private String actividades;
    @Column(name = "hora_salida")
    @Temporal(TemporalType.TIME)
    @Expose
    private Date horaSalida;
    @Column(name = "hora_regreso")
    @Temporal(TemporalType.TIME)
    @Expose
    private Date horaRegreso;
    @Column(name = "fec_aut")
    @Temporal(TemporalType.TIMESTAMP)
    @Expose
    private Date fechaAutorizacion;

    /**
     *
     */
    public OrdenTrabajo() {
    }

    /**
     * @param id
     */
    public OrdenTrabajo(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param numOrden
     */
    public OrdenTrabajo(Long id, Long numOrden) {
        this.id = id;
        this.numOrden = numOrden;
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
    public Long getNumOrden() {
        return numOrden;
    }

    /**
     * @param numOrden
     */
    public void setNumOrden(Long numOrden) {
        this.numOrden = numOrden;
    }

    /**
     * @return
     */
    public Date getFecIni() {
        return fecIni;
    }

    /**
     * @param fecIni
     */
    public void setFecIni(Date fecIni) {
        this.fecIni = fecIni;
    }

    /**
     * @return
     */
    public Date getFecFin() {
        return fecFin;
    }

    /**
     * @param fecFin
     */
    public void setFecFin(Date fecFin) {
        this.fecFin = fecFin;
    }

    /**
     * @return
     */
    public String getSector() {
        return sector;
    }

    /**
     * @param sector
     */
    public void setSector(String sector) {
        this.sector = sector;
    }

    /**
     * @return
     */
    public String getZona() {
        return zona;
    }

    /**
     * @param zona
     */
    public void setZona(String zona) {
        this.zona = zona;
    }

    /**
     * @return
     */
    public String getMz() {
        return mz;
    }

    /**
     * @param mz
     */
    public void setMz(String mz) {
        this.mz = mz;
    }

    /**
     * @return
     */
    public String getCdla() {
        return cdla;
    }

    /**
     * @param cdla
     */
    public void setCdla(String cdla) {
        this.cdla = cdla;
    }

    /**
     * @return
     */
    public String getSolar() {
        return solar;
    }

    /**
     * @return
     */
    public String getMzdiv() {
        return mzdiv;
    }

    /**
     * @param mzdiv
     */
    public void setMzdiv(String mzdiv) {
        this.mzdiv = mzdiv;
    }

    /**
     * @return
     */
    public CatParroquia getParroquia() {
        return parroquia;
    }

    /**
     * @param parroquia
     */
    public void setParroquia(CatParroquia parroquia) {
        this.parroquia = parroquia;
    }

    /**
     * @param solar
     */
    public void setSolar(String solar) {
        this.solar = solar;
    }

    /**
     * @return
     */
    public String getEstadoOt() {
        return estadoOt;
    }

    /**
     * @param estadoOt
     */
    public void setEstadoOt(String estadoOt) {
        this.estadoOt = estadoOt;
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
    public String getUsrCre() {
        return usrCre;
    }

    /**
     * @param usrCre
     */
    public void setUsrCre(String usrCre) {
        this.usrCre = usrCre;
    }

    /**
     * @return
     */
    public Date getFecCre() {
        return fecCre;
    }

    /**
     * @param fecCre
     */
    public void setFecCre(Date fecCre) {
        this.fecCre = fecCre;
    }

    /**
     * @return
     */
    public String getUsrAct() {
        return usrAct;
    }

    /**
     * @param usrAct
     */
    public void setUsrAct(String usrAct) {
        this.usrAct = usrAct;
    }

    /**
     * @return
     */
    public Date getFecAct() {
        return fecAct;
    }

    /**
     * @param fecAct
     */
    public void setFecAct(Date fecAct) {
        this.fecAct = fecAct;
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
    public AclUser getResponsable() {
        return responsable;
    }

    /**
     * @param responsable
     */
    public void setResponsable(AclUser responsable) {
        this.responsable = responsable;
    }

    /**
     * @return
     */
    public AclUser getSupervisor() {
        return supervisor;
    }

    /**
     * @param supervisor
     */
    public void setSupervisor(AclUser supervisor) {
        this.supervisor = supervisor;
    }

    /**
     * @return
     */
    public CatCiudadela getUrbanizacion() {
        return urbanizacion;
    }

    /**
     * @param urbanizacion
     */
    public void setUrbanizacion(CatCiudadela urbanizacion) {
        this.urbanizacion = urbanizacion;
    }

    /**
     * @return
     */

    public Collection<OrdenDet> getOrdenDetCollection() {
        return ordenDetCollection;
    }

    /**
     * @param ordenDetCollection
     */
    public void setOrdenDetCollection(Collection<OrdenDet> ordenDetCollection) {
        this.ordenDetCollection = ordenDetCollection;
    }

    public AclUser getResponsableAux() {
        return responsableAux;
    }

    public void setResponsableAux(AclUser responsableAux) {
        this.responsableAux = responsableAux;
    }

    public String getNumTramite() {
        return numTramite;
    }

    public void setNumTramite(String numTramite) {
        this.numTramite = numTramite;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getActividades() {
        return actividades;
    }

    public void setActividades(String actividades) {
        this.actividades = actividades;
    }

    public Date getHoraSalida() {
        return horaSalida;
    }

    public void setHoraSalida(Date horaSalida) {
        this.horaSalida = horaSalida;
    }

    public Date getHoraRegreso() {
        return horaRegreso;
    }

    public void setHoraRegreso(Date horaRegreso) {
        this.horaRegreso = horaRegreso;
    }

    public Date getFechaAutorizacion() {
        return fechaAutorizacion;
    }

    public void setFechaAutorizacion(Date fechaAutorizacion) {
        this.fechaAutorizacion = fechaAutorizacion;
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
        if (!(object instanceof OrdenTrabajo other)) {
            return false;
        }
        return (this.id != null || other.id == null) && (this.id == null || this.id.equals(other.id));
    }

    @Override
    public String toString() {
        return "com.origami.censocat.entity.flow.OrdenTrabajo[ id=" + id + " ]";
    }

}
