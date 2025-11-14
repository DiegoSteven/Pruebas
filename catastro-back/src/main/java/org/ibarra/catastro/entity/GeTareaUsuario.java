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
 * @author supergold
 */
@Entity
@Table(name = "ge_tarea_usuario", schema = EsquemaConfig.APP1)

public class GeTareaUsuario implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id")
    private Long id;
    @Column(name = "tarea")
    private String tarea;
    @Column(name = "fec_cre")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecCre;
    @Column(name = "estado")
    private Boolean estado;
    @Column(name = "var_ref")
    private String varRef;
    @JoinColumn(name = "tramite", referencedColumnName = "id")
    @ManyToOne
    private GeTipoTramite tramite;
    @JoinColumn(name = "usuario", referencedColumnName = "id")
    @ManyToOne
    private AclUser usuario;

    /**
     *
     */
    public GeTareaUsuario() {
    }

    /**
     * @param id
     */
    public GeTareaUsuario(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param tarea
     */
    public GeTareaUsuario(Long id, String tarea) {
        this.id = id;
        this.tarea = tarea;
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
    public String getTarea() {
        return tarea;
    }

    /**
     * @param tarea
     */
    public void setTarea(String tarea) {
        this.tarea = tarea;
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
    public String getVarRef() {
        return varRef;
    }

    /**
     * @param varRef
     */
    public void setVarRef(String varRef) {
        this.varRef = varRef;
    }

    /**
     * @return
     */
    public GeTipoTramite getTramite() {
        return tramite;
    }

    /**
     * @param tramite
     */
    public void setTramite(GeTipoTramite tramite) {
        this.tramite = tramite;
    }

    /**
     * @return
     */
    public AclUser getUsuario() {
        return usuario;
    }

    /**
     * @param usuario
     */
    public void setUsuario(AclUser usuario) {
        this.usuario = usuario;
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
        if (!(object instanceof GeTareaUsuario)) {
            return false;
        }
        GeTareaUsuario other = (GeTareaUsuario) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "GeTareaUsuario[ id=" + id + " ]";
    }

}
