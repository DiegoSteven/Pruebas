package com.origami.catastro.extras.procesos.ventanilla.models;


import com.origami.app.config.SisVars;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

public class ServidorCargo implements Serializable{

    private Long id;
    private Servidor servidor;
    private Cargo cargo;
    private Date fechaAsignacion;
    private Date fechaFinalizacion;
    private String estado;
    private Boolean falta;
    private ServidorCargo servidorCargoAnt;
    private String documento;
    private Integer periodo;
    private String observacion;

    public ServidorCargo() {
        this.servidor = new Servidor();
        this.estado = SisVars.estadoActivo;
    }

    public ServidorCargo(Long id) {
        this.id = id;
    }

    public ServidorCargo(Servidor servidor) {
        this.servidor = servidor;
    }

    public ServidorCargo(Servidor servidor, String estado) {
        this.servidor = servidor;
        this.estado = estado;
    }

    public ServidorCargo(Servidor servidor, Cargo cargo, String estado) {
        this.servidor = servidor;
        this.cargo = cargo;
        this.estado = estado;
    }

    public ServidorCargo(Long id, Cargo cargo) {
        this.id = id;
        this.cargo = cargo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Servidor getServidor() {
        return servidor;
    }

    public void setServidor(Servidor servidor) {
        this.servidor = servidor;
    }

    public Cargo getCargo() {
        return cargo;
    }

    public void setCargo(Cargo cargo) {
        this.cargo = cargo;
    }

    public Date getFechaAsignacion() {
        return fechaAsignacion;
    }

    public void setFechaAsignacion(Date fechaAsignacion) {
        this.fechaAsignacion = fechaAsignacion;
    }

    public Date getFechaFinalizacion() {
        return fechaFinalizacion;
    }

    public void setFechaFinalizacion(Date fechaFinalizacion) {
        this.fechaFinalizacion = fechaFinalizacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Boolean getFalta() {
        return falta;
    }

    public void setFalta(Boolean falta) {
        this.falta = falta;
    }

    public ServidorCargo getServidorCargoAnt() {
        return servidorCargoAnt;
    }

    public void setServidorCargoAnt(ServidorCargo servidorCargoAnt) {
        this.servidorCargoAnt = servidorCargoAnt;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public Integer getPeriodo() {
        return periodo;
    }

    public void setPeriodo(Integer periodo) {
        this.periodo = periodo;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ServidorCargo that = (ServidorCargo) o;
        return Objects.equals(id, that.id) && Objects.equals(servidor, that.servidor) && Objects.equals(cargo, that.cargo) && Objects.equals(fechaAsignacion, that.fechaAsignacion) && Objects.equals(fechaFinalizacion, that.fechaFinalizacion) && Objects.equals(estado, that.estado);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, servidor, cargo, fechaAsignacion, fechaFinalizacion, estado);
    }

    @Override
    public String toString() {
        return "ServidorCargo{" + "id=" + id + ", servidor=" + servidor + ", cargo=" + cargo + ", fechaAsignacion=" + fechaAsignacion + ", fechaFinalizacion=" + fechaFinalizacion + ", estado=" + estado + ", falta=" + falta + '}';
    }

}
