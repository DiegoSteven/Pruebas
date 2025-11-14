package com.modulo.catastro.utils.enums;

public enum ReporteFormato {

    PDF("01", "FORMATO PDF", "application/pdf", ".pdf"),
    EXCEL("02", "FORMATO EXCEL", "application/vnd.openxmlformats-officedocument.spreadsheetml", ".xlsx"),
    WORD("03", "FORMATO WORD", "application/vnd.openxmlformats-officedocument.wordprocessingml", ".docx"),
    JPG("04", "IMAGEN JPG", "image/jpeg", ".jpg"),
    JPEG("05", "IMAGEN JPEG", "image/jpg", ".jpeg"),
    PNG("06", "IMAGEN PNG", "image/png", ".png"),
    CSV("04", "FORMATO CSV", "text/csv", ".csv");;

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

    /**
     * Parsea el codigo enviado
     *
     * @param codigo Codigo de error.
     */
    public static ReporteFormato of(String codigo) {
        for (ReporteFormato mode : ReporteFormato.values()) {
            if (mode.getCodigo().equals(codigo)) {
                return mode;
            }
        }
        return null;
    }
}
