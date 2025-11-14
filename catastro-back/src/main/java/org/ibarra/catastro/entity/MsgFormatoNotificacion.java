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
@Table(name = "msg_formato_notificacion", schema = EsquemaConfig.FLOW)

public class MsgFormatoNotificacion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "header", length = 2000)
    private String header;
    @Column(name = "footer", length = 2000)
    private String footer;
    @Column(name = "estado")
    private Integer estado;
    @JoinColumn(name = "tipo", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private MsgTipoFormatoNotificacion tipo;

    /**
     *
     */
    public MsgFormatoNotificacion() {
    }

    /**
     * @param id
     */
    public MsgFormatoNotificacion(Long id) {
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
     * @param header
     */
    public void setHeader(String header) {
        this.header = header;
    }


    /**
     * @param footer
     */
    public void setFooter(String footer) {
        this.footer = footer;
    }

    /**
     * @return
     */
    public Integer getEstado() {
        return estado;
    }

    /**
     * @param estado
     */
    public void setEstado(Integer estado) {
        this.estado = estado;
    }

    /**
     * @return
     */
    public MsgTipoFormatoNotificacion getTipo() {
        return tipo;
    }

    /**
     * @param tipo
     */
    public void setTipo(MsgTipoFormatoNotificacion tipo) {
        this.tipo = tipo;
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
        if (!(object instanceof MsgFormatoNotificacion)) {
            return false;
        }
        MsgFormatoNotificacion other = (MsgFormatoNotificacion) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "MsgFormatoNotificacion[ id=" + id + " ]";
    }

}
