package com.origami.catastro.extras.procesos.ventanilla.models;

public class HtmlPdf {
    private Long id;
    private Integer margenTop;
    private Integer margenLeft;
    private Integer margenRight;
    private Integer margenBottom;
    private Double zoom;
    private String encabezado;
    private String piePagina;

    private String html;
    private String codigo;
    private String nombreArchivo;
    private String rutaHost;
    private String archivo;
    private String rutaImagenes;
    private String pdf;
    private byte[] pdfBytes;

    public HtmlPdf() {
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getHtml() {
        return html;
    }

    public void setHtml(String html) {
        this.html = html;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public String getRutaHost() {
        return rutaHost;
    }

    public void setRutaHost(String rutaHost) {
        this.rutaHost = rutaHost;
    }

    public String getRutaImagenes() {
        return rutaImagenes;
    }

    public void setRutaImagenes(String rutaImagenes) {
        this.rutaImagenes = rutaImagenes;
    }

    public String getArchivo() {
        return archivo;
    }

    public void setArchivo(String archivo) {
        this.archivo = archivo;
    }

    public Long getId() {

        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getMargenTop() {
        return margenTop;
    }

    public void setMargenTop(Integer margenTop) {
        this.margenTop = margenTop;
    }

    public Integer getMargenLeft() {
        return margenLeft;
    }

    public void setMargenLeft(Integer margenLeft) {
        this.margenLeft = margenLeft;
    }

    public Integer getMargenRight() {
        return margenRight;
    }

    public void setMargenRight(Integer margenRight) {
        this.margenRight = margenRight;
    }

    public Integer getMargenBottom() {
        return margenBottom;
    }

    public void setMargenBottom(Integer margenBottom) {
        this.margenBottom = margenBottom;
    }

    public String getEncabezado() {
        return encabezado;
    }

    public void setEncabezado(String encabezado) {
        this.encabezado = encabezado;
    }

    public String getPiePagina() {
        return piePagina;
    }

    public void setPiePagina(String piePagina) {
        this.piePagina = piePagina;
    }

    public String getPdf() {
        return pdf;
    }

    public void setPdf(String pdf) {
        this.pdf = pdf;
    }

    public byte[] getPdfBytes() {
        return pdfBytes;
    }

    public void setPdfBytes(byte[] pdfBytes) {
        this.pdfBytes = pdfBytes;
    }

    public Double getZoom() {
        return zoom;
    }

    public void setZoom(Double zoom) {
        this.zoom = zoom;
    }
}
