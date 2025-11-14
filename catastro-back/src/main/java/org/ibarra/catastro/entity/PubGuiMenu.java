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
@Table(name = "pub_gui_menu", schema = EsquemaConfig.FLOW)

public class PubGuiMenu implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Integer id;
    @Column(name = "nombre", nullable = false, length = 255)
    private String nombre;
    @Column(name = "num_posicion", nullable = false)
    private int numPosicion;
    @Column(name = "href_url", length = 4000)
    private String hrefUrl;
    @JoinColumn(name = "menubar", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private PubGuiMenubar menubar;
    @JoinColumn(name = "tipo_acceso", referencedColumnName = "id", nullable = false)
    @ManyToOne
    private PubGuiMenuTipoAcceso tipoAcceso;
    @OneToMany(mappedBy = "menuPadre", fetch = FetchType.LAZY)
    private Collection<PubGuiMenu> pubGuiMenuCollection;
    @JoinColumn(name = "menu_padre", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private PubGuiMenu menuPadre;
    @OneToMany(cascade = {CascadeType.MERGE}, mappedBy = "menu", fetch = FetchType.LAZY)
    private Collection<PubGuiMenuRol> pubGuiMenuRolCollection;

    @Column(name = "icono")
    private String icono;
    @Transient
    private String prettyId;
    @Transient
    private List<PubGuiMenu> menusHijos_byNumPosicion;


    /**
     *
     */
    public PubGuiMenu() {
    }

    /**
     * @param id
     */
    public PubGuiMenu(Integer id) {
        this.id = id;
    }

    /**
     * @param id
     * @param nombre
     * @param numPosicion
     */
    public PubGuiMenu(Integer id, String nombre, int numPosicion) {
        this.id = id;
        this.nombre = nombre;
        this.numPosicion = numPosicion;
    }

    /**
     * @return
     */
    public String getPrettyPattern() {
        if (hrefUrl != null) {
            if (hrefUrl.contains("http://")) {
                return hrefUrl;
            }
            if (!hrefUrl.startsWith("/")) {
                hrefUrl = "/" + hrefUrl;
            }
            return hrefUrl.substring(0, hrefUrl.lastIndexOf("."));
        }
        return hrefUrl;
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
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * @return
     */
    public int getNumPosicion() {
        return numPosicion;
    }

    /**
     * @param numPosicion
     */
    public void setNumPosicion(int numPosicion) {
        this.numPosicion = numPosicion;
    }

    /**
     * @return
     */
    public int getOrden() {
        return numPosicion;
    }

    /**
     * @param numPosicion
     */
    public void setOrden(int numPosicion) {
        this.numPosicion = numPosicion;
    }

    /**
     * @return
     */
    public String getHrefUrl() {
        if (hrefUrl != null) {
            if (!hrefUrl.contains("http:/")) {
                if (!hrefUrl.startsWith("/")) {
                    hrefUrl = "/" + hrefUrl;
                }
            }
        }
        return hrefUrl;
    }

    /**
     * @param hrefUrl
     */
    public void setHrefUrl(String hrefUrl) {
        this.hrefUrl = hrefUrl;
    }

    /**
     * @return
     */
    public PubGuiMenubar getMenubar() {
        return menubar;
    }

    /**
     * @param menubar
     */
    public void setMenubar(PubGuiMenubar menubar) {
        this.menubar = menubar;
    }

    /**
     * @return
     */
    public PubGuiMenuTipoAcceso getTipoAcceso() {
        return tipoAcceso;
    }

    /**
     * @param tipoAcceso
     */
    public void setTipoAcceso(PubGuiMenuTipoAcceso tipoAcceso) {
        this.tipoAcceso = tipoAcceso;
    }

    /**
     * @return
     */
    public List<PubGuiMenu> getMenusHijos_byNumPosicion() {
        return menusHijos_byNumPosicion;
    }

    /**
     * @param menusHijos_byNumPosicion
     */
    public void setMenusHijos_byNumPosicion(List<PubGuiMenu> menusHijos_byNumPosicion) {
        this.menusHijos_byNumPosicion = menusHijos_byNumPosicion;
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

    /**
     * @return
     */
    public PubGuiMenu getMenuPadre() {
        return menuPadre;
    }

    /**
     * @param menuPadre
     */
    public void setMenuPadre(PubGuiMenu menuPadre) {
        this.menuPadre = menuPadre;
    }

    /**
     * @return
     */
    public Collection<PubGuiMenuRol> getPubGuiMenuRolCollection() {
        return pubGuiMenuRolCollection;
    }

    /**
     * @param pubGuiMenuRolCollection
     */
    public void setPubGuiMenuRolCollection(Collection<PubGuiMenuRol> pubGuiMenuRolCollection) {
        this.pubGuiMenuRolCollection = pubGuiMenuRolCollection;
    }

    /**
     * @return
     */
    public List<PubGuiMenu> getItemsMenu() {
        return (List<PubGuiMenu>) pubGuiMenuCollection;
    }

    /**
     * @param hijos
     */
    public void setItemsMenu(List<PubGuiMenu> hijos) {
        this.pubGuiMenuCollection = hijos;
    }

    /**
     * @return
     */
    public String getDescripcion() {
        return this.nombre;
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
        if (!(object instanceof PubGuiMenu)) {
            return false;
        }
        PubGuiMenu other = (PubGuiMenu) object;
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public String toString() {
        return "PubGuiMenu[ id=" + id + " ]";
    }

    /**
     * @return
     */
    public boolean isEsPublico() {
        if (this.tipoAcceso != null) {
            return this.tipoAcceso.getIdentificador().equalsIgnoreCase("publico");
        } else {
            return false;
        }
    }

    /**
     * @param rolesMenu
     */
    public void setMenuRolList(List<PubGuiMenuRol> rolesMenu) {
        this.pubGuiMenuRolCollection = rolesMenu;
    }

    /**
     * @return
     */
    public List<PubGuiMenuRol> getMenuRolList() {
        return (List<PubGuiMenuRol>) this.pubGuiMenuRolCollection;
    }

    /**
     * @param menubar
     */
    public void setModulo(PubGuiMenubar menubar) {
        this.menubar = menubar;
    }

    /**
     * @return
     */
    public PubGuiMenubar getModulo() {
        return this.menubar;
    }

    /**
     * @return
     */
    public String getPrettyId() {
        if (prettyId == null) {
            prettyId = "#";
        }
        if (prettyId.trim().length() == 0) {
            prettyId = "#";
        }
        return prettyId;
    }

    /**
     * @param prettyId
     */
    public void setPrettyId(String prettyId) {
        this.prettyId = prettyId;
    }

    /**
     * @param prettyPattern
     */
    public void setPrettyPattern(String prettyPattern) {

    }

    /**
     * @return
     */
    public String getIcono() {
        return icono;
    }

    /**
     * @param icono
     */
    public void setIcono(String icono) {
        this.icono = icono;
    }


}
