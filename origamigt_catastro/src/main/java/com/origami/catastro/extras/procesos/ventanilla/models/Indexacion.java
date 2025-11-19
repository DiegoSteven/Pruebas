/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.catastro.extras.procesos.ventanilla.models;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ORIGAMI
 */
public class Indexacion {

    public String _id;
    private String descripcion;
    private String codigo;
    private String fecha;
    private Boolean estado;
    private UsuarioDocs usuario;
    private UsuarioDocs usuarioEdita;
    private String descripcionArchivo;//CAMPO PARA AGREGAR AL ARCHIVO como criterio de busqueda
    private String textoDocumento;
    private UnidadAdministrativa departamento;
    private MapaProcesoDetalle subproceso;
    private MapaProceso proceso;
    private ListadoMaestroDetalle listadoMaestro;
    private List<IndexacionCampo> campos;

    public Indexacion() {
    }

    public Indexacion(String _id, String descripcion) {
        this._id = _id;
        this.descripcion = descripcion;
    }

    public Indexacion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String get_id() {
        return _id;
    }

    public void set_id(String _id) {
        this._id = _id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public UsuarioDocs getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioDocs usuario) {
        this.usuario = usuario;
    }

    public List<IndexacionCampo> getCampos() {
        if (campos == null) {
            campos = new ArrayList<>();
        }
        return campos;
    }

    public void setCampos(List<IndexacionCampo> campos) {
        this.campos = campos;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public String getDescripcionArchivo() {
        return descripcionArchivo;
    }

    public void setDescripcionArchivo(String descripcionArchivo) {
        this.descripcionArchivo = descripcionArchivo;
    }

    public UsuarioDocs getUsuarioEdita() {
        return usuarioEdita;
    }

    public void setUsuarioEdita(UsuarioDocs usuarioEdita) {
        this.usuarioEdita = usuarioEdita;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public UnidadAdministrativa getDepartamento() {
        return departamento;
    }

    public void setDepartamento(UnidadAdministrativa departamento) {
        this.departamento = departamento;
    }

    public MapaProcesoDetalle getSubproceso() {
        return subproceso;
    }

    public void setSubproceso(MapaProcesoDetalle subproceso) {
        this.subproceso = subproceso;
    }

    public MapaProceso getProceso() {
        return proceso;
    }

    public void setProceso(MapaProceso proceso) {
        this.proceso = proceso;
    }

    public ListadoMaestroDetalle getListadoMaestro() {
        return listadoMaestro;
    }

    public void setListadoMaestro(ListadoMaestroDetalle listadoMaestro) {
        this.listadoMaestro = listadoMaestro;
    }

    public String getTextoDocumento() {
        return textoDocumento;
    }

    public void setTextoDocumento(String textoDocumento) {
        this.textoDocumento = textoDocumento;
    }


}
