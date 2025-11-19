package com.origami.common.models;

/**
 *
 * @author AngelNavarro
 */
public class CorreoArchivo {

    private String nombreArchivo;
    private String tipoArchivo; //pdf - jpg - png
    private String archivoBase64;

    /**
     *
     */
    public CorreoArchivo() {
    }

    /**
     *
     * @param nombreArchivo
     * @param tipoArchivo
     * @param archivoBase64
     */
    public CorreoArchivo(String nombreArchivo, String tipoArchivo, String archivoBase64) {
        this.nombreArchivo = nombreArchivo;
        this.tipoArchivo = tipoArchivo;
        this.archivoBase64 = archivoBase64;
    }

    public CorreoArchivo(String nombreArchivo, String tipoArchivo) {
        this.nombreArchivo = nombreArchivo;
        this.tipoArchivo = tipoArchivo;
    }

    /**
     *
     * @return
     */
    public String getNombreArchivo() {
        return nombreArchivo;
    }

    /**
     *
     * @param nombreArchivo
     */
    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    /**
     *
     * @return
     */
    public String getTipoArchivo() {
        return tipoArchivo;
    }

    /**
     *
     * @param tipoArchivo
     */
    public void setTipoArchivo(String tipoArchivo) {
        this.tipoArchivo = tipoArchivo;
    }

    /**
     *
     * @return
     */
    public String getArchivoBase64() {
        return archivoBase64;
    }

    /**
     *
     * @param archivoBase64
     */
    public void setArchivoBase64(String archivoBase64) {
        this.archivoBase64 = archivoBase64;
    }
}
