/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.modulo.catastro.models.menu;

import java.io.Serializable;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * @author Anyelo
 */
public class Menu implements Serializable {

    private Integer id;
    private String nombre;
    private int numPosicion;
    private String url;
    private String icono;
    private String contexto;
    private String prettyPattern;
    private Collection<MenuRol> menuRolCollection;
    private MenuTipoAcceso tipo;
    private Collection<Menu> menuCollection;
    private Menu menuPadre;
    private Long idMenuPadre;
    private String descripcion;
    private List<Menu> menusHijos_byNumPosicion;

    public Menu() {
    }

    public String getIcono() {
        return icono;
    }

    public void setIcono(String icono) {
        this.icono = icono;
    }

    public String getContexto() {
        return contexto;
    }

    public void setContexto(String contexto) {
        this.contexto = contexto;
    }

    public Menu(Integer id) {
        this.id = id;
    }

    public Menu(Integer id, String nombre, int numPosicion) {
        this.id = id;
        this.nombre = nombre;
        this.numPosicion = numPosicion;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNumPosicion() {
        return numPosicion;
    }

    public void setNumPosicion(int numPosicion) {
        this.numPosicion = numPosicion;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Collection<MenuRol> getPubGuiMenuRolCollection() {
        return menuRolCollection;
    }

    public void setPubGuiMenuRolCollection(Collection<MenuRol> menuRolCollection) {
        this.menuRolCollection = menuRolCollection;
    }

    public MenuTipoAcceso getTipo() {
        return tipo;
    }

    public void setTipo(MenuTipoAcceso tipo) {
        this.tipo = tipo;
    }

    public Collection<Menu> getPubGuiMenuCollection() {
        return menuCollection;
    }

    public void setPubGuiMenuCollection(Collection<Menu> menuCollection) {
        this.menuCollection = menuCollection;
    }

    public Menu getMenuPadre() {
        return menuPadre;
    }

    public void setMenuPadre(Menu menuPadre) {
        this.menuPadre = menuPadre;
    }

    public List<Menu> getMenusHijos_byNumPosicion() {
        return menusHijos_byNumPosicion;
    }

    public void setMenusHijos_byNumPosicion(List<Menu> menusHijos_byNumPosicion) {
        this.menusHijos_byNumPosicion = menusHijos_byNumPosicion;
    }

    public Long getIdMenuPadre() {
        return idMenuPadre;
    }

    public void setIdMenuPadre(Long idMenuPadre) {
        this.idMenuPadre = idMenuPadre;
    }

    public String getPrettyPattern() {
        return prettyPattern;
    }

    public void setPrettyPattern(String prettyPattern) {
        this.prettyPattern = prettyPattern;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion(Long nivel) {
        Map<Long, String> t = new LinkedHashMap<>(10);
        try {
            Long c = 1l;
            if (this.getMenuPadre() != null) {
                t.put(c, this.getMenuPadre().getNombre());
                c++;
                if (this.getMenuPadre().getMenuPadre() != null) {
                    t.put(c, this.getMenuPadre().getMenuPadre().getNombre());
                    c++;
                    if (this.getMenuPadre().getMenuPadre().getMenuPadre() != null) {
                        t.put(c, this.getMenuPadre().getMenuPadre().getMenuPadre().getNombre());
                        c++;
                        if (this.getMenuPadre().getMenuPadre().getMenuPadre().getMenuPadre() != null) {
                            t.put(c, this.getMenuPadre().getMenuPadre().getMenuPadre().getMenuPadre().getNombre());
                            c++;
                            if (this.getMenuPadre().getMenuPadre().getMenuPadre().getMenuPadre().getMenuPadre() != null) {
                                t.put(c, this.getMenuPadre().getMenuPadre().getMenuPadre().getMenuPadre().getMenuPadre().getNombre());
                                c++;
                            }
                            if (this.getMenuPadre().getMenuPadre().getMenuPadre().getMenuPadre().getMenuPadre().getMenuPadre() != null) {
                                t.put(c, this.getMenuPadre().getMenuPadre().getMenuPadre().getMenuPadre().getMenuPadre().getMenuPadre().getNombre());
                                c++;
                            }
                        }
                    }
                }
            }
            if (!t.isEmpty()) {
                Map<Long, String> tx = new LinkedHashMap<>(10);
                Long x = Long.valueOf(t.size() + "");
                for (Map.Entry<Long, String> object : t.entrySet()) {
                    tx.put(x, object.getValue());
                    x--;
                }
                return tx.get(nivel);
            }
        } catch (Exception e) {
            System.out.println("Error " + e.getMessage());
        }
        return null;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Menu)) {
            return false;
        }
        Menu other = (Menu) object;
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public String toString() {
        return "Menu{" + "id=" + id + ", nombre=" + nombre + ", numPosicion=" + numPosicion + ", url=" + url + ", icono=" + icono + ", contexto=" + contexto + ", prettyPattern=" + prettyPattern + ", pubGuiMenuCollection=" + menuCollection + ", idMenuPadre=" + idMenuPadre + ", descripcion=" + descripcion + ", menusHijos_byNumPosicion=" + menusHijos_byNumPosicion + '}';
    }

}
