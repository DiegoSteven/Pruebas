/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.util.Date;

/**
 * @author Origami Integrales
 */
@Entity
@Table(name = "parametros_disparador", schema = EsquemaConfig.APP1)

public class ParametrosDisparador implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "interfaz", nullable = false, length = 200)
    private String interfaz;
    @Column(name = "var_interfaz", nullable = false, length = 50)
    private String varInterfaz;
    @Column(name = "var_resp", nullable = false, length = 50)
    private String varResp;
    @Column(name = "estado")
    private Boolean estado;
    @Column(name = "fec_cre")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecCre;

    @JoinColumn(name = "tipo_tramite", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private GeTipoTramite tipoTramite;

    @JoinColumn(name = "responsable", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private AclUser responsable;
    @Column(name = "incial")
    private Boolean incial;

    /**
     *
     */
    public ParametrosDisparador() {
    }

    /**
     * @param id
     */
    public ParametrosDisparador(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param interfaz
     * @param varInterfaz
     * @param varResp
     */
    public ParametrosDisparador(Long id, String interfaz, String varInterfaz, String varResp) {
        this.id = id;
        this.interfaz = interfaz;
        this.varInterfaz = varInterfaz;
        this.varResp = varResp;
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
    public String getInterfaz() {
        return interfaz;
    }

    /**
     * @param interfaz
     */
    public void setInterfaz(String interfaz) {
        this.interfaz = interfaz;
    }

    /**
     * @return
     */
    public String getVarInterfaz() {
        return varInterfaz;
    }

    /**
     * @param varInterfaz
     */
    public void setVarInterfaz(String varInterfaz) {
        this.varInterfaz = varInterfaz;
    }

    /**
     * @return
     */
    public String getVarResp() {
        return varResp;
    }

    /**
     * @param varResp
     */
    public void setVarResp(String varResp) {
        this.varResp = varResp;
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
    public GeTipoTramite getTipoTramite() {
        return tipoTramite;
    }

    /**
     * @param tipoTramite
     */
    public void setTipoTramite(GeTipoTramite tipoTramite) {
        this.tipoTramite = tipoTramite;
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
    public Boolean getIncial() {
        return incial;
    }

    /**
     * @param incial
     */
    public void setIncial(Boolean incial) {
        this.incial = incial;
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
        if (!(object instanceof ParametrosDisparador)) {
            return false;
        }
        ParametrosDisparador other = (ParametrosDisparador) object;
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public String toString() {
        return "ParametrosDisparador[ id=" + id + " ]";
    }

}
