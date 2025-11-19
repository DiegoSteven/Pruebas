/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.catastro.extras.procesos.ventanilla.models;

/**
 *
 * @author usuario
 */
public enum ReporteFormato {
    PDF("01", "FORMATO PDF", "application/pdf", ".pdf"),
    EXCEL("02", "FORMATO EXCEL", "application/vnd.openxmlformats-officedocument.spreadsheetml", ".xlsx"),
    WORD("03", "FORMATO WORD", "application/vnd.openxmlformats-officedocument.wordprocessingml", ".docx"),
    HTML("04", "FORMATO HTML", "text/html", ".htm"),
    PNG("05", "IMAGEN", "image/png", ".png"),
    JPG("06", "IMAGEN", "image/jpeg", ".jpg"),
    ZIP("07", "ZIP", "application/zip", ".zip"),
    RAR("08", "RAR", "application/vnd.rar", ".rar"),
    ALL("09", "ALL", "*/*", "*/*");

    private String codigo;
    private String descripcion;
    private String aplicacion;
    private String extension;

    ReporteFormato(String codigo, String descripcion, String aplicacion, String extension) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.aplicacion = aplicacion;
        this.extension = extension;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getAplicacion() {
        return aplicacion;
    }

    public void setAplicacion(String aplicacion) {
        this.aplicacion = aplicacion;
    }

    public String getExtension() {
        return extension;
    }

    public void setExtension(String extension) {
        this.extension = extension;
    }
}
