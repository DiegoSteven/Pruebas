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

/**
 * @author Anyelo
 */
@Entity
@Table(name = "msg_tipo_formato_notificacion", schema = EsquemaConfig.FLOW)

public class MsgTipoFormatoNotificacion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "descripcion", length = 1000)
    private String descripcion;
    @OneToMany(mappedBy = "tipo", fetch = FetchType.LAZY)
    private Collection<MsgFormatoNotificacion> msgFormatoNotificacionCollection;

    /**
     *
     */
    public MsgTipoFormatoNotificacion() {
    }

    /**
     * @param id
     */
    public MsgTipoFormatoNotificacion(Long id) {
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


    public Collection<MsgFormatoNotificacion> getMsgFormatoNotificacionCollection() {
        return msgFormatoNotificacionCollection;
    }

    /**
     * @param msgFormatoNotificacionCollection
     */
    public void setMsgFormatoNotificacionCollection(Collection<MsgFormatoNotificacion> msgFormatoNotificacionCollection) {
        this.msgFormatoNotificacionCollection = msgFormatoNotificacionCollection;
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
        if (!(object instanceof MsgTipoFormatoNotificacion)) {
            return false;
        }
        MsgTipoFormatoNotificacion other = (MsgTipoFormatoNotificacion) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "MsgTipoFormatoNotificacion[ id=" + id + " ]";
    }

}
