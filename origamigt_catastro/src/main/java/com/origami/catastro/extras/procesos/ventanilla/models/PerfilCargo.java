/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.procesos.ventanilla.models;


import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author ORIGAMI2
 */
public class PerfilCargo implements Serializable {

    private Long id;
    private String codigo;
    private String nombre;
    private String descripcion;
    private String perfil;
    private String manual;
    private String estado;
    private Integer vacante;
    private String unidad;
    private BigDecimal rmu;
    private String grado;
    private String nivel;
    private String mision;
    private String conocimiento;
    private String experiencia;
    private CatalogoItem rolCargo;
    private CatalogoItem grupoOcupacional;
    private CatalogoItem nivelProfesion;
    private CatalogoItem instruccionFormal;
    private Date fecha;
    private Date vigencia;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getPerfil() {
        return perfil;
    }

    public void setPerfil(String perfil) {
        this.perfil = perfil;
    }

    public String getManual() {
        return manual;
    }

    public void setManual(String manual) {
        this.manual = manual;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Integer getVacante() {
        return vacante;
    }

    public void setVacante(Integer vacante) {
        this.vacante = vacante;
    }

    public String getUnidad() {
        return unidad;
    }

    public void setUnidad(String unidad) {
        this.unidad = unidad;
    }

    public BigDecimal getRmu() {
        return rmu;
    }

    public void setRmu(BigDecimal rmu) {
        this.rmu = rmu;
    }

    public String getGrado() {
        return grado;
    }

    public void setGrado(String grado) {
        this.grado = grado;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public String getMision() {
        return mision;
    }

    public void setMision(String mision) {
        this.mision = mision;
    }

    public String getConocimiento() {
        return conocimiento;
    }

    public void setConocimiento(String conocimiento) {
        this.conocimiento = conocimiento;
    }

    public String getExperiencia() {
        return experiencia;
    }

    public void setExperiencia(String experiencia) {
        this.experiencia = experiencia;
    }

    public CatalogoItem getRolCargo() {
        return rolCargo;
    }

    public void setRolCargo(CatalogoItem rolCargo) {
        this.rolCargo = rolCargo;
    }

    public CatalogoItem getGrupoOcupacional() {
        return grupoOcupacional;
    }

    public void setGrupoOcupacional(CatalogoItem grupoOcupacional) {
        this.grupoOcupacional = grupoOcupacional;
    }

    public CatalogoItem getNivelProfesion() {
        return nivelProfesion;
    }

    public void setNivelProfesion(CatalogoItem nivelProfesion) {
        this.nivelProfesion = nivelProfesion;
    }

    public CatalogoItem getInstruccionFormal() {
        return instruccionFormal;
    }

    public void setInstruccionFormal(CatalogoItem instruccionFormal) {
        this.instruccionFormal = instruccionFormal;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Date getVigencia() {
        return vigencia;
    }

    public void setVigencia(Date vigencia) {
        this.vigencia = vigencia;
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
        if (!(object instanceof PerfilCargo)) {
            return false;
        }
        PerfilCargo other = (PerfilCargo) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "PerfilCargo{" + "id=" + id + ", codigo=" + codigo + ", nombre=" + nombre + '}';
    }

}
