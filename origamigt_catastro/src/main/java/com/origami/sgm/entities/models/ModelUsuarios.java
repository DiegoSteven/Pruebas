/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities.models;

import com.origami.sgm.entities.AclUser;
import com.origami.sgm.entities.GeDepartamento;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author Angel Navarro
 */
public class ModelUsuarios implements Serializable {

    private static final long serialVersionUID = 1L;

    private AclUser usuario;
    private GeDepartamento departamento;
    private Long usuarioL;
    private Long departamentoL;
    private String usuarioReporte;
    private BigDecimal total;
    private Integer cantidad;
    private Long id;
    private String nameUser;

    public ModelUsuarios() {
    }

    public ModelUsuarios(AclUser usuario, GeDepartamento departamento, String usuarioReporte, BigDecimal total, Integer cantidad, Long id, String nameUser) {
        this.usuario = usuario;
        this.departamento = departamento;
        this.usuarioReporte = usuarioReporte;
        this.total = total;
        this.cantidad = cantidad;
        this.id = id;
        this.nameUser = nameUser;
    }

    public ModelUsuarios(String usuarioReporte, BigDecimal total, Integer cantidad) {
        this.usuarioReporte = usuarioReporte;
        this.total = total;
        this.cantidad = cantidad;
    }

    /**
     *
     * @return
     */
    public GeDepartamento getDepartamento() {
        return departamento;
    }

    /**
     *
     * @param departamento
     */
    public void setDepartamento(GeDepartamento departamento) {
        this.departamento = departamento;
    }

    /**
     *
     * @return
     */
    public AclUser getUsuario() {
        return usuario;
    }

    /**
     *
     * @param usuario
     */
    public void setUsuario(AclUser usuario) {
        this.usuario = usuario;
    }

    /**
     *
     * @return
     */
    public BigDecimal getTotal() {
        return total;
    }

    /**
     *
     * @param total
     */
    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    /**
     *
     * @return
     */
    public Integer getCantidad() {
        return cantidad;
    }

    /**
     *
     * @param cantidad
     */
    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    /**
     *
     * @return
     */
    public String getUsuarioReporte() {
        return usuarioReporte;
    }

    /**
     *
     * @param usuarioReporte
     */
    public void setUsuarioReporte(String usuarioReporte) {
        this.usuarioReporte = usuarioReporte;
    }

    /**
     *
     * @return
     */
    public Long getId() {
        return id;
    }

    /**
     *
     * @param id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     *
     * @return
     */
    public String getNameUser() {
        return nameUser;
    }

    /**
     *
     * @param nameUser
     */
    public void setNameUser(String nameUser) {
        this.nameUser = nameUser;
    }

    public Long getUsuarioL() {
        return usuarioL;
    }

    public void setUsuarioL(Long usuarioL) {
        this.usuarioL = usuarioL;
    }

    public Long getDepartamentoL() {
        return departamentoL;
    }

    public void setDepartamentoL(Long departamentoL) {
        this.departamentoL = departamentoL;
    }

}
