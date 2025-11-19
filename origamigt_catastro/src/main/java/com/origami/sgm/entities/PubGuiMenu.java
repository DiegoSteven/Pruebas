/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import jakarta.persistence.NamedQueries;
import org.primefaces.model.menu.DefaultMenuItem;
import org.primefaces.model.menu.DefaultMenuModel;
import org.primefaces.model.menu.DefaultSubMenu;
import org.primefaces.model.menu.MenuModel;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

/**
 *
 * @author Anyelo
 */



public class PubGuiMenu implements Serializable {

    private static final long serialVersionUID = 1L;


    


    private Integer id;

    
    

    private String nombre;

    

    private int numPosicion;
    

    private String hrefUrl;
    
    
    private PubGuiMenubar menubar;
    
    
    private PubGuiMenuTipoAcceso tipoAcceso;
    
    private Collection<PubGuiMenu> pubGuiMenuCollection;
    
    
    private PubGuiMenu menuPadre;
    
    private Collection<PubGuiMenuRol> pubGuiMenuRolCollection;


    private String icono;
    
    private String prettyId;
    
    private List<PubGuiMenu> menusHijos_byNumPosicion;
    @jakarta.persistence.Transient
    private MenuModel model;

    /**
     *
     */
    public PubGuiMenu() {
    }

    /**
     *
     * @param id
     */
    public PubGuiMenu(Integer id) {
        this.id = id;
    }

    /**
     *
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
     *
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
     *
     * @return
     */
    public Integer getId() {
        return id;
    }

    /**
     *
     * @param id
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     *
     * @return
     */
    public String getNombre() {
        return nombre;
    }

    /**
     *
     * @param nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     *
     * @return
     */
    public int getNumPosicion() {
        return numPosicion;
    }

    /**
     *
     * @param numPosicion
     */
    public void setNumPosicion(int numPosicion) {
        this.numPosicion = numPosicion;
    }

    /**
     *
     * @return
     */
    public int getOrden() {
        return numPosicion;
    }

    /**
     *
     * @param numPosicion
     */
    public void setOrden(int numPosicion) {
        this.numPosicion = numPosicion;
    }

    /**
     *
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
     *
     * @param hrefUrl
     */
    public void setHrefUrl(String hrefUrl) {
        this.hrefUrl = hrefUrl;
    }

    /**
     *
     * @return
     */
    public PubGuiMenubar getMenubar() {
        return menubar;
    }

    /**
     *
     * @param menubar
     */
    public void setMenubar(PubGuiMenubar menubar) {
        this.menubar = menubar;
    }

    /**
     *
     * @return
     */
    public PubGuiMenuTipoAcceso getTipoAcceso() {
        return tipoAcceso;
    }

    /**
     *
     * @param tipoAcceso
     */
    public void setTipoAcceso(PubGuiMenuTipoAcceso tipoAcceso) {
        this.tipoAcceso = tipoAcceso;
    }

    /**
     *
     * @return
     */
    public List<PubGuiMenu> getMenusHijos_byNumPosicion() {
        return menusHijos_byNumPosicion;
    }

    /**
     *
     * @param menusHijos_byNumPosicion
     */
    public void setMenusHijos_byNumPosicion(List<PubGuiMenu> menusHijos_byNumPosicion) {
        this.menusHijos_byNumPosicion = menusHijos_byNumPosicion;
    }

    /**
     *
     * @return
     */
    public Collection<PubGuiMenu> getPubGuiMenuCollection() {
        return pubGuiMenuCollection;
    }

    /**
     *
     * @param pubGuiMenuCollection
     */
    public void setPubGuiMenuCollection(Collection<PubGuiMenu> pubGuiMenuCollection) {
        this.pubGuiMenuCollection = pubGuiMenuCollection;
    }

    /**
     *
     * @return
     */
    public PubGuiMenu getMenuPadre() {
        return menuPadre;
    }

    /**
     *
     * @param menuPadre
     */
    public void setMenuPadre(PubGuiMenu menuPadre) {
        this.menuPadre = menuPadre;
    }

    /**
     *
     * @return
     */
    public Collection<PubGuiMenuRol> getPubGuiMenuRolCollection() {
        return pubGuiMenuRolCollection;
    }

    /**
     *
     * @param pubGuiMenuRolCollection
     */
    public void setPubGuiMenuRolCollection(Collection<PubGuiMenuRol> pubGuiMenuRolCollection) {
        this.pubGuiMenuRolCollection = pubGuiMenuRolCollection;
    }

    /**
     *
     * @return
     */
    public List<PubGuiMenu> getItemsMenu() {
        return (List<PubGuiMenu>) pubGuiMenuCollection;
    }

    /**
     *
     * @param hijos
     */
    public void setItemsMenu(List<PubGuiMenu> hijos) {
        this.pubGuiMenuCollection = hijos;
    }

    /**
     *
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
     *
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
     *
     * @param rolesMenu
     */
    public void setMenuRolList(List<PubGuiMenuRol> rolesMenu) {
        this.pubGuiMenuRolCollection = rolesMenu;
    }

    /**
     *
     * @return
     */
    public List<PubGuiMenuRol> getMenuRolList() {
        return (List<PubGuiMenuRol>) this.pubGuiMenuRolCollection;
    }

    /**
     *
     * @param menubar
     */
    public void setModulo(PubGuiMenubar menubar) {
        this.menubar = menubar;
    }

    /**
     *
     * @return
     */
    public PubGuiMenubar getModulo() {
        return this.menubar;
    }

    /**
     *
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
     *
     * @param prettyId
     */
    public void setPrettyId(String prettyId) {
        this.prettyId = prettyId;
    }

    /**
     *
     * @param prettyPattern
     */
    public void setPrettyPattern(String prettyPattern) {

    }

    /**
     *
     * @return
     */
    public String getIcono() {
        return icono;
    }

    /**
     *
     * @param icono
     */
    public void setIcono(String icono) {
        this.icono = icono;
    }

    public MenuModel getMenuModel() {
        if (model != null) {
            return model;
        } else {
            model = new DefaultMenuModel();
            if (Utils.isNotEmpty(this.getMenusHijos_byNumPosicion())) {
                for (PubGuiMenu menu : this.getMenusHijos_byNumPosicion()) {
                    try {
                        if (menu != null) {
                            if (Utils.isNotEmpty(menu.getItemsMenu())) {
//                                DefaultSubMenu submenu = new DefaultSubMenu(menu.getDescripcion());
                                DefaultSubMenu submenu = DefaultSubMenu.builder().build();
                                submenu.setLabel(menu.getDescripcion());
                                submenu.setIcon(menu.getIcono());
                                createItemMenu(submenu, menu);
                                model.getElements().add(submenu);
                            } else {
//                                DefaultMenuItem item = new DefaultMenuItem(menu.getDescripcion());
                                DefaultMenuItem item = DefaultMenuItem.builder().build();
                                item.setValue(menu.getDescripcion());
                                item.setIcon(menu.getIcono()); // Icono del menu
                                item.setUrl(getUrl(menu.getPrettyPattern())); // Configuracion de Pretty
                                model.getElements().add(item);
                            }
                        }
                    } catch (Exception e) {

                    }
                }
            }
            return model;
        }
    }

    private void createItemMenu(DefaultSubMenu submenu, PubGuiMenu menu) {
        if (menu == null) {
            return;
        }
        if (Utils.isNotEmpty(menu.getItemsMenu())) {
            for (PubGuiMenu item : menu.getMenusHijos_byNumPosicion()) {
                if (item != null) {
                    if (Utils.isEmpty(item.getItemsMenu())) {
                        DefaultMenuItem itemm = DefaultMenuItem.builder().build();
                        itemm.setValue(item.getDescripcion());
                        itemm.setIcon(item.getIcono());
                        itemm.setIconPos("l");
                        itemm.setUrl(getUrl(item.getPrettyPattern()));
//                        itemm.set
                        submenu.getElements().add(itemm);
                    } else {
                        DefaultSubMenu submenu1 = DefaultSubMenu.builder().build();
                        submenu1.setLabel(item.getDescripcion());
                        submenu1.setIcon(item.getIcono());
                        createItemMenu(submenu1, item);
                        submenu.getElements().add(submenu1);
                    }
                }
            }
        }
    }

    private String getUrl(String url) {
        if (url == null) {
            return "#";
        }
        if (url.contains("http:/")) {
            return url.substring(1);
        } else {
            return JsfUtil.getHostContextUrl() + (url.startsWith("/") ? url.substring(1).trim() : url.trim());
        }
    }

    public MenuModel getModel() {
        if (model == null) {
            getMenuModel();
        }
        return model;
    }

    public void setModel(MenuModel model) {
        this.model = model;
    }

}
