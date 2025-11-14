/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity.models;

import java.io.Serializable;

/**
 *
 * @author Luis Pozo Gonzabay
 */
public class Imagenes implements Serializable {

    private String descripcion;
    private String url;
    private String fileName;

    public Imagenes() {
    }

    public Imagenes(String descripcion, String url) {
        this.descripcion = descripcion;
        this.url = url;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }
}
