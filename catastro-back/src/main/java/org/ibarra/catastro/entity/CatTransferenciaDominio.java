/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;

/**
 * @author Anyelo
 */
@Entity
@Table(name = "cat_transferencia_dominio")
public class CatTransferenciaDominio implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id")
    private Long id;
    @JoinColumn(name = "predio", referencedColumnName = "id", nullable = false)
    @ManyToOne
    private CatPredio predio;
    @Column(name = "fecha")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;
    @OneToMany(cascade = {CascadeType.MERGE}, mappedBy = "transferencia", fetch = FetchType.LAZY)
    private Collection<CatTransferenciaDetalle> catTransferenciaDetalleCollection;

    @Column(name = "usuario")
    private String usuario;
    @Column(name = "task_id")
    private String taskId;
    @Column(name = "num_tramite")
    private Long numTramite;

    /**
     *
     */
    public CatTransferenciaDominio() {
    }

    /**
     * @param id
     */
    public CatTransferenciaDominio(Long id) {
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
    public Date getFecha() {
        return fecha;
    }

    /**
     * @param fecha
     */
    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    /**
     * @return
     */
    public CatPredio getPredio() {
        return predio;
    }

    /**
     * @param predio
     */
    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

    /**
     * @return
     */
    public String getUsuario() {
        return usuario;
    }

    /**
     * @param usuario
     */
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    /**
     * @return
     */
    public String getTaskId() {
        return taskId;
    }

    /**
     * @param taskId
     */
    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    /**
     * @return
     */
    public Long getNumTramite() {
        return numTramite;
    }

    /**
     * @param numTramite
     */
    public void setNumTramite(Long numTramite) {
        this.numTramite = numTramite;
    }

    /**
     * @return
     */
    public Collection<CatTransferenciaDetalle> getCatTransferenciaDetalleCollection() {
        return catTransferenciaDetalleCollection;
    }

    /**
     * @param catTransferenciaDetalleCollection
     */
    public void setCatTransferenciaDetalleCollection(Collection<CatTransferenciaDetalle> catTransferenciaDetalleCollection) {
        this.catTransferenciaDetalleCollection = catTransferenciaDetalleCollection;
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
        if (!(object instanceof CatTransferenciaDominio)) {
            return false;
        }
        CatTransferenciaDominio other = (CatTransferenciaDominio) object;
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public String toString() {
        return "CatTransferenciaDominio[ id=" + id + " ]";
    }

}
