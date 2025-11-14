/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.modulo.catastro.models.bpm;

/**
 * @author ORIGAMI
 */
public class TipoTramite {

    private Long id;
    private String descripcion;
    private String activitykey;
    private Boolean estado;
    private String archivoBpmn;
    private String abreviatura;

    public TipoTramite() {
        id = null;
        descripcion = null;
        activitykey = null;
        estado = Boolean.TRUE;
        archivoBpmn = null;
        abreviatura = null;
    }

    public TipoTramite(String abreviatura) {
        this.abreviatura = abreviatura;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getActivitykey() {
        return activitykey;
    }

    public void setActivitykey(String activitykey) {
        this.activitykey = activitykey;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public String getArchivoBpmn() {
        return archivoBpmn;
    }

    public void setArchivoBpmn(String archivoBpmn) {
        this.archivoBpmn = archivoBpmn;
    }

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }

    @Override
    public String toString() {
        return "TipoTramite{" + "id=" + id + ", descripcion=" + descripcion + ", activitykey=" + activitykey + ", estado=" + estado + ", archivoBpmn=" + archivoBpmn + ", abreviatura=" + abreviatura + '}';
    }

}
