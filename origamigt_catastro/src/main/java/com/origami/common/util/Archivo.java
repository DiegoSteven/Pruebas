/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.common.util;

import java.io.Serializable;

/**
 *
 * @author User
 */
public class Archivo implements Serializable {

    /**
     *
     */
    public static final long serialVersionUID = -1891512391744456924L;
        
    private String nombre;
    private String ruta;
    private String tipo;
    private String url;
    private String descripcion;
    private Long idValidadorDocumento;
    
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
    public String getTipo() {
        return tipo;
    }

    /**
     *
     * @param tipo
     */
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    /**
     *
     * @return
     */
    public String getRuta() {
        return ruta;
    }

    /**
     *
     * @param ruta
     */
    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    /**
     *
     * @return
     */
    public String getUrl() {
        return url;
    }

    /**
     *
     * @param url
     */
    public void setUrl(String url) {
        this.url = url;
    }

    /**
     *
     * @return
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     *
     * @param descripcion
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     *
     * @return
     */
    public Long getIdValidadorDocumento() {
        return idValidadorDocumento;
    }

    /**
     *
     * @param idValidadorDocumento
     */
    public void setIdValidadorDocumento(Long idValidadorDocumento) {
        this.idValidadorDocumento = idValidadorDocumento;
    }
    
}
