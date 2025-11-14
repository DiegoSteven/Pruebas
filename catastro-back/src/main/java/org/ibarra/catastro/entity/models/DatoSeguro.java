/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity.models;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author AngelNavarro
 */
public class DatoSeguro implements Serializable {

    private static final long serialVersionUID = 1L;
    private String identificacion;
    private String descripcion;
    private String genero;
    private String condicion;
    private Date fecNacto;
    private String fecConst;
    private Date fecVenc;
    private String nacionalidad;
    private String estadoCivil;
    private String conyuge;
    private String direccion;
    private String email;
    private String telefono;
    private String objSocial;

    /**
     *
     */
    public DatoSeguro() {
    }

    /**
     *
     * @param identificacion
     * @param descripcion
     * @param genero
     * @param condicion
     * @param fecNacto
     * @param fecConst
     * @param fecVenc
     * @param nacionalidad
     * @param estadoCivil
     * @param conyuge
     * @param direccion
     * @param email
     * @param telefono
     * @param objSocial
     */
    public DatoSeguro(String identificacion, String descripcion, String genero, String condicion, Date fecNacto, String fecConst, Date fecVenc, String nacionalidad, String estadoCivil, String conyuge, String direccion, String email, String telefono, String objSocial) {
        this.identificacion = identificacion;
        this.descripcion = descripcion;
        this.genero = genero;
        this.condicion = condicion;
        this.fecNacto = fecNacto;
        this.fecConst = fecConst;
        this.fecVenc = fecVenc;
        this.nacionalidad = nacionalidad;
        this.estadoCivil = estadoCivil;
        this.conyuge = conyuge;
        this.direccion = direccion;
        this.email = email;
        this.telefono = telefono;
        this.objSocial = objSocial;
    }

    /**
     *
     * @return
     */
    public String getIdentificacion() {
        return identificacion;
    }

    /**
     *
     * @param identificacion
     */
    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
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
    public String getGenero() {
        return genero;
    }

    /**
     *
     * @param genero
     */
    public void setGenero(String genero) {
        this.genero = genero;
    }

    /**
     *
     * @return
     */
    public String getCondicion() {
        return condicion;
    }

    /**
     *
     * @param condicion
     */
    public void setCondicion(String condicion) {
        this.condicion = condicion;
    }

    /**
     *
     * @return
     */
    public Date getFecNacto() {
        return fecNacto;
    }

    /**
     *
     * @param fecNacto
     */
    public void setFecNacto(Date fecNacto) {
        this.fecNacto = fecNacto;
    }

    /**
     *
     * @return
     */
    public String getFecConst() {
        return fecConst;
    }

    /**
     *
     * @param fecConst
     */
    public void setFecConst(String fecConst) {
        this.fecConst = fecConst;
    }

    /**
     *
     * @return
     */
    public Date getFecVenc() {
        return fecVenc;
    }

    /**
     *
     * @param fecVenc
     */
    public void setFecVenc(Date fecVenc) {
        this.fecVenc = fecVenc;
    }

    /**
     *
     * @return
     */
    public String getNacionalidad() {
        return nacionalidad;
    }

    /**
     *
     * @param nacionalidad
     */
    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    /**
     *
     * @return
     */
    public String getEstadoCivil() {
        return estadoCivil;
    }

    /**
     *
     * @param estadoCivil
     */
    public void setEstadoCivil(String estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    /**
     *
     * @return
     */
    public String getConyuge() {
        return conyuge;
    }

    /**
     *
     * @param conyuge
     */
    public void setConyuge(String conyuge) {
        this.conyuge = conyuge;
    }

    /**
     *
     * @return
     */
    public String getDireccion() {
        return direccion;
    }

    /**
     *
     * @param direccion
     */
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    /**
     *
     * @return
     */
    public String getEmail() {
        return email;
    }

    /**
     *
     * @param email
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     *
     * @return
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     *
     * @param telefono
     */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    /**
     *
     * @return
     */
    public String getObjSocial() {
        return objSocial;
    }

    /**
     *
     * @param objSocial
     */
    public void setObjSocial(String objSocial) {
        this.objSocial = objSocial;
    }

}
