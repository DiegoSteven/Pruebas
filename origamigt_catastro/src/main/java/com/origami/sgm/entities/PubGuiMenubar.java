/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import com.origami.common.util.Utils;
import com.origami.sgm.database.SchemasConfig;
import jakarta.persistence.Table;
import org.primefaces.model.DefaultTreeNode;
import org.primefaces.model.TreeNode;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

/**
 *
 * @author Anyelo
 */



public class PubGuiMenubar implements Serializable {

    private static final long serialVersionUID = 1L;

    
    


    private Integer id;

    
    

    private String identificador;
    
    private Collection<PubGuiMenu> pubGuiMenuCollection;

    private String icono;

    
    private List<PubGuiMenu> menuListSoyMenubar_byOrden;
    
    private TreeNode nodeMenus;
    
    private Boolean visualizar = true;

    /**
     *
     */
    public PubGuiMenubar() {
    }

    /**
     *
     * @param id
     */
    public PubGuiMenubar(Integer id) {
        this.id = id;
    }

    /**
     *
     * @param id
     * @param identificador
     */
    public PubGuiMenubar(Integer id, String identificador) {
        this.id = id;
        this.identificador = identificador;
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
    public String getIdentificador() {
        return identificador;
    }

    /**
     *
     * @param identificador
     */
    public void setIdentificador(String identificador) {
        this.identificador = identificador;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    /**
     *
     * @return
     */
    public List<PubGuiMenu> getMenuListSoyMenubar_byOrden() {
        return menuListSoyMenubar_byOrden;
    }

    /**
     *
     * @param menuListSoyMenubar_byOrden
     */
    public void setMenuListSoyMenubar_byOrden(List<PubGuiMenu> menuListSoyMenubar_byOrden) {
        this.menuListSoyMenubar_byOrden = menuListSoyMenubar_byOrden;
    }

    /**
     *
     * @return
     */
    public TreeNode getNodeMenus() {
        if (nodeMenus == null) {
            createNode();
        }
        return nodeMenus;
    }

    /**
     *
     * @param nodeMenus
     */
    public void setNodeMenus(TreeNode nodeMenus) {
        this.nodeMenus = nodeMenus;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PubGuiMenubar)) {
            return false;
        }
        PubGuiMenubar other = (PubGuiMenubar) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "PubGuiMenubar[ id=" + id + " ]";
    }

    /**
     *
     */
    public void createNode() {
        PubGuiMenu root = new PubGuiMenu();
        root.setId(this.getId());
        root.setNombre(getIdentificador());
//        root.setPrettyId("-");
        root.setHrefUrl("#");
        nodeMenus = new DefaultTreeNode("Modulo " + getIdentificador(), root, null);
        if (Utils.isNotEmpty(this.getPubGuiMenuCollection())) {
//            TreeNode node = new DefaultTreeNode(root, nodeMenus);
            for (PubGuiMenu menu : this.getPubGuiMenuCollection()) {
                createItemsMenu(nodeMenus, menu);
            }
        }
    }

    private TreeNode createItemsMenu(TreeNode node, PubGuiMenu menu) {
        if (menu != null) {
            TreeNode menus = new DefaultTreeNode(menu, node);
            menus.setRowKey("id");
            menus.setSelectable(true);
            if (Utils.isNotEmpty(menu.getPubGuiMenuCollection())) {
                for (PubGuiMenu item : menu.getPubGuiMenuCollection()) {
                    createItemsMenu(menus, item);
                }
            }
            return menus;
        }
        return null;
    }

    /**
     *
     * @return
     */
    public String getNombre() {
        return this.identificador;
    }

    /**
     *
     * @return
     */
    public Boolean getVisualizar() {
        return visualizar;
    }

    /**
     *
     * @param visualizar
     */
    public void setVisualizar(Boolean visualizar) {
        this.visualizar = visualizar;
    }

    /**
     *
     * @return
     */
    public List<PubGuiMenu> getMenuList() {
        return (List<PubGuiMenu>) this.pubGuiMenuCollection;
    }

    /**
     *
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
