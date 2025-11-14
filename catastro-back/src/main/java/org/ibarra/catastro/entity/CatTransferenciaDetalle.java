/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;

/**
 * @author Anyelo
 */
@Entity
@Table(name = "cat_transferencia_detalle")
public class CatTransferenciaDetalle implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id")
    private Long id;
    @Column(name = "actual")
    private Boolean actual;
    @Column(name = "observacion")
    private String observacion;
    // AQUI SE GUARDAN LOS PROPIETARIOS QUE SE VAN A ELIMINAR POR LA TRANSFERNCIA DE DOMINIO
    // LOS PROPIETARIOS NUEVOS SON LOS ACTUALES PARA CADA PREDIO
    @JoinColumn(name = "ente", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CatEnte ente;
    @JoinColumn(name = "transferencia", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CatTransferenciaDominio transferencia;

    /**
     *
     */
    public CatTransferenciaDetalle() {
    }

    /**
     * @param id
     */
    public CatTransferenciaDetalle(Long id) {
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
    public Boolean getActual() {
        return actual;
    }

    /**
     * @param actual
     */
    public void setActual(Boolean actual) {
        this.actual = actual;
    }

    /**
     * @return
     */
    public String getObservacion() {
        return observacion;
    }

    /**
     * @param observacion
     */
    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    /**
     * @return
     */
    public CatTransferenciaDominio getTransferencia() {
        return transferencia;
    }

    /**
     * @param transferencia
     */
    public void setTransferencia(CatTransferenciaDominio transferencia) {
        this.transferencia = transferencia;
    }

    /**
     * @return
     */
    public CatEnte getEnte() {
        return ente;
    }

    /**
     * @param ente
     */
    public void setEnte(CatEnte ente) {
        this.ente = ente;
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
        if (!(object instanceof CatTransferenciaDetalle)) {
            return false;
        }
        CatTransferenciaDetalle other = (CatTransferenciaDetalle) object;
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public String toString() {
        return "CatTransferenciaDetalle[ id=" + id + " ]";
    }

}
