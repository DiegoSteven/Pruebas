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
import java.util.List;

/**
 * @author Anyelo
 */
@Entity
@Table(name = "pub_gui_menubar", schema = EsquemaConfig.FLOW, uniqueConstraints = {
        @UniqueConstraint(columnNames = {"identificador"})})

public class PubGuiMenubar implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Integer id;
    @Column(name = "identificador", nullable = false, length = 255)
    private String identificador;
    @OneToMany(mappedBy = "menubar", fetch = FetchType.LAZY)
    private Collection<PubGuiMenu> pubGuiMenuCollection;
    @Column(name = "icono")
    private String icono;

    @Transient
    private List<PubGuiMenu> menuListSoyMenubar_byOrden;

    private Boolean visualizar = true;

    /**
     *
     */
    public PubGuiMenubar() {
    }

    /**
     * @param id
     */
    public PubGuiMenubar(Integer id) {
        this.id = id;
    }

    /**
     * @param id
     * @param identificador
     */
    public PubGuiMenubar(Integer id, String identificador) {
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

    /**
     * @return
     */
    public List<PubGuiMenu> getMenuListSoyMenubar_byOrden() {
        return menuListSoyMenubar_byOrden;
    }

    /**
     * @param menuListSoyMenubar_byOrden
     */
    public void setMenuListSoyMenubar_byOrden(List<PubGuiMenu> menuListSoyMenubar_byOrden) {
        this.menuListSoyMenubar_byOrden = menuListSoyMenubar_byOrden;
    }


    @Override
    public String toString() {
        return "PubGuiMenubar[ id=" + id + " ]";
    }


    /**
     * @return
     */
    public String getNombre() {
        return this.identificador;
    }

    /**
     * @return
     */
    public Boolean getVisualizar() {
        return visualizar;
    }

    /**
     * @param visualizar
     */
    public void setVisualizar(Boolean visualizar) {
        this.visualizar = visualizar;
    }

    /**
     * @return
     */
    public List<PubGuiMenu> getMenuList() {
        return (List<PubGuiMenu>) this.pubGuiMenuCollection;
    }

    /**
     * @param mns
     */
    public void setMenuList(List<PubGuiMenu> mns) {
        this.pubGuiMenuCollection = mns;
    }

    public String getIcono() {
        return icono;
    }

    public void setIcono(String icono) {
        this.icono = icono;
    }
}
