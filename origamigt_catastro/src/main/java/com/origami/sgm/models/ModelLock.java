/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.sgm.models;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/**
 *
 * @author ORIGAMI
 */
public class ModelLock implements Serializable {

    private Long id;
    private String usuario;
    private Date fechaBloqueo;

    public ModelLock() {
    }

    public ModelLock(Long id, String usuario, Date fechaBloqueo) {
        this.id = id;
        this.usuario = usuario;
        this.fechaBloqueo = fechaBloqueo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public Date getFechaBloqueo() {
        return fechaBloqueo;
    }

    public void setFechaBloqueo(Date fechaBloqueo) {
        this.fechaBloqueo = fechaBloqueo;
    }

    /**
     *
     * @return
     */
    public Long getEditTime() {
        return new Date().getTime() - fechaBloqueo.getTime();
    }

    /**
     *
     * @return
     */
    public Integer getExecuteMinute() {
        return (int) ((this.getEditTime() / (1000 * 60)) % 60);
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 31 * hash + Objects.hashCode(this.id);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final ModelLock other = (ModelLock) obj;
        if (!Objects.equals(this.id, other.id)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "ModelLock{" + "id=" + id + ", fechaBloqueo=" + fechaBloqueo + '}';
    }
}
