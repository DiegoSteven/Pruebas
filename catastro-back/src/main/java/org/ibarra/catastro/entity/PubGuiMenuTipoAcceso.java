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
@Table(name = "pub_gui_menu_tipo_acceso", schema = EsquemaConfig.FLOW)

public class PubGuiMenuTipoAcceso implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Integer id;
    @Column(name = "identificador", nullable = false, length = 60)
    private String identificador;
    @OneToMany(cascade = {CascadeType.MERGE}, mappedBy = "tipoAcceso", fetch = FetchType.LAZY)
    private Collection<PubGuiMenu> pubGuiMenuCollection;

    /**
     *
     */
    public PubGuiMenuTipoAcceso() {
    }

    /**
     * @param id
     */
    public PubGuiMenuTipoAcceso(Integer id) {
        this.id = id;
    }

    /**
     * @param id
     * @param identificador
     */
    public PubGuiMenuTipoAcceso(Integer id, String identificador) {
        this.id = id;
        this.identificador = identificador;
    }

    /**
     * @return
     */
    public Integer getId() {
        return id;
    }

    /**
     * @param id
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * @return
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * @param identificador
     */
    public void setIdentificador(String identificador) {
        this.identificador = identificador;
    }

    /**
     * @return
     */
    public Collection<PubGuiMenu> getPubGuiMenuCollection() {
        return pubGuiMenuCollection;
    }

    /**
     * @param pubGuiMenuCollection
     */
    public void setPubGuiMenuCollection(Collection<PubGuiMenu> pubGuiMenuCollection) {
        this.pubGuiMenuCollection = pubGuiMenuCollection;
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
        if (!(object instanceof PubGuiMenuTipoAcceso)) {
            return false;
        }
        PubGuiMenuTipoAcceso other = (PubGuiMenuTipoAcceso) object;
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public String toString() {
        return "PubGuiMenuTipoAcceso[ id=" + id + " ]";
    }

}
