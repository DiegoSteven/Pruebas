package com.modulo.catastro.models.session;

import java.io.File;
import java.util.Date;
import java.util.List;

public class Correo {

    private String destinatario;
    private String asunto;
    private String mensaje;
    private String correoModulo;
    private Boolean enviado;
    private List<CorreoArchivo> archivos;
    private List<File> adjuntos;

    private String texto;
    private String vinculo;
    private String textoVinculo;
    private String footerTexto;
    private Date fechaEnvio;

    public Correo() {
        this.enviado = Boolean.TRUE;
    }

    public Correo(String destinatario, String nombresDetinatario, String asunto, String mensaje, String vinculo, String textoVinculo, String footerTexto) {
        this.destinatario = destinatario;
        this.asunto = asunto;
        this.mensaje = mensaje;
        this.vinculo = vinculo;
        this.textoVinculo = textoVinculo;
        this.footerTexto = footerTexto;
    }

    public Correo(String destinatario, String asunto, String mensaje, List<CorreoArchivo> archivos, String numeroTramite, String nombresDetinatario) {
        this.destinatario = destinatario;
        this.asunto = asunto;
        this.mensaje = mensaje;
        this.archivos = archivos;
    }

    /**
     * @return Es el texto completo del cuerpo del correo
     */
    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getCorreoModulo() {
        return correoModulo;
    }

    public void setCorreoModulo(String correoModulo) {
        this.correoModulo = correoModulo;
    }

    /**
     * @return Es el mensaje del correo (es lo que va a salir en body del
     * correo)
     */
    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    /**
     * @return La url que se envia en caso de existir un vinculo (OPCIONAL)
     */
    public String getVinculo() {
        return vinculo;
    }

    public void setVinculo(String vinculo) {
        this.vinculo = vinculo;
    }

    /**
     * @return Es el texto que aparece sobre el vinculo por ejemplo Click Aquí
     * (OPCIONAL)
     */
    public String getTextoVinculo() {
        return textoVinculo;
    }

    public void setTextoVinculo(String textoVinculo) {
        this.textoVinculo = textoVinculo;
    }

    /**
     * @return Es el mensaje del pie de pagina (OPCIONAL)
     */
    public String getFooterTexto() {
        return footerTexto;
    }

    public void setFooterTexto(String footerTexto) {
        this.footerTexto = footerTexto;
    }

    /**
     * @return Correo a quien se envia el correo xD
     */
    public String getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    public List<CorreoArchivo> getArchivos() {
        return archivos;
    }

    public void setArchivos(List<CorreoArchivo> archivos) {
        this.archivos = archivos;
    }

    public List<File> getAdjuntos() {
        return adjuntos;
    }

    public void setAdjuntos(List<File> adjuntos) {
        this.adjuntos = adjuntos;
    }

    public Boolean getEnviado() {
        return enviado;
    }

    public void setEnviado(Boolean enviado) {
        this.enviado = enviado;
    }

    public Date getFechaEnvio() {
        return fechaEnvio;
    }

    public void setFechaEnvio(Date fechaEnvio) {
        this.fechaEnvio = fechaEnvio;
    }

    @Override
    public String toString() {
        return "Correo{" + "destinatario=" + destinatario + ", asunto=" + asunto + ", mensaje=" + mensaje + ", archivos=" + archivos + ", adjuntos=" + adjuntos + ", texto=" + texto + ", vinculo=" + vinculo + ", textoVinculo=" + textoVinculo + ", footerTexto=" + footerTexto + '}';
    }

}
