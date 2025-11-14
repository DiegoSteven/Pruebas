/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.util.List;

/**
 * @author Anyelo
 */
@Entity
@Table(name = "pub_gui_menu_rol", schema = EsquemaConfig.FLOW, uniqueConstraints = {
        @UniqueConstraint(columnNames = {"menu", "rol"})})

public class PubGuiMenuRol implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "rol", nullable = false)
    private Long rol;
    @Column(name = "es_director")
    private Boolean esDirector;
    @JoinColumn(name = "menu", referencedColumnName = "id", nullable = false)
    @ManyToOne
    private PubGuiMenu menu;
    @jakarta.persistence.Transient
    private List<String> permisosSeleccionados;
    @jakarta.persistence.Transient
    private String opciones;

    /**
     *
     */
    public PubGuiMenuRol() {
    }

    /**
     * @param id
     */
    public PubGuiMenuRol(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param rol
     */
    public PubGuiMenuRol(Long id, Long rol) {
        this.id = id;
        this.rol = rol;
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
    public Long getRol() {
        return rol;
    }

    /**
     * @param rol
     */
    public void setRol(Long rol) {
        this.rol = rol;
    }

    /**
     * @return
     */
    public Boolean getEsDirector() {
        return esDirector;
    }

    /**
     * @param esDirector
     */
    public void setEsDirector(Boolean esDirector) {
        this.esDirector = esDirector;
    }

    /**
     * @return
     */
    public PubGuiMenu getMenu() {
        return menu;
    }

    /**
     * @param menu
     */
    public void setMenu(PubGuiMenu menu) {
        this.menu = menu;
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
        if (!(object instanceof PubGuiMenuRol)) {
            return false;
        }
        PubGuiMenuRol other = (PubGuiMenuRol) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "PubGuiMenuRol[ id=" + id + " ]";
    }

    /**
     * @return
     */
    public List<String> getPermisosSeleccionados() {
        return permisosSeleccionados;
    }

    /**
     * @param permisosSeleccionados
     */
    public void setPermisosSeleccionados(List<String> permisosSeleccionados) {
        this.permisosSeleccionados = permisosSeleccionados;
    }

    /**
     * @return
     */
    public String getOpciones() {
        return opciones;
    }

    /**
     * @param opciones
     */
    public void setOpciones(String opciones) {
        this.opciones = opciones;
    }

    /**
     * @param rol
     */
    public void setRol(AclRol rol) {
        this.rol = rol.getId();
    }

}
