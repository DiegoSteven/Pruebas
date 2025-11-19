package com.origami.sgm.restful.models;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

import java.io.Serializable;
import java.util.Date;

/**
 * Modelo de datos para WebService para la ventanilla virtual no usada la
 * version Ibarra.
 *
 * @author AngelNavarro
 */

@XmlAccessorType(XmlAccessType.FIELD)
public class DatosPersonales implements Serializable {

    private static final long serialVersionUID = 1L;
    private Long nacionalidad;
    private Long tipoIdentificacion;
    private String identificacion;
    private Long tipoPersona;
    private String descripcion;
    private String direccion;
    private String emailP;
    private String emailS;
    private String celular;
    private String convencional;
    private Boolean estado;
    private DatosPersonales representante;
    private Date fecha;

//    private List<Predio> predios;

    /**
     *
     */
    public DatosPersonales() {
    }

    /**
     *
     * @param nacionalidad
     * @param tipoIdentificacion
     * @param identificacion
     * @param tipoPersona
     * @param descripcion
     * @param direccion
     * @param emailP
     * @param emailS
     * @param celular
     * @param convencional
     * @param estado
     * @param representante
     * @param fecha
     */
    public DatosPersonales(Long nacionalidad, Long tipoIdentificacion, String identificacion, Long tipoPersona, String descripcion, String direccion, String emailP, String emailS, String celular, String convencional, Boolean estado, DatosPersonales representante, Date fecha) {
        this.nacionalidad = nacionalidad;
        this.tipoIdentificacion = tipoIdentificacion;
        this.identificacion = identificacion;
        this.tipoPersona = tipoPersona;
        this.descripcion = descripcion;
        this.direccion = direccion;
        this.emailP = emailP;
        this.emailS = emailS;
        this.celular = celular;
        this.convencional = convencional;
        this.estado = estado;
        this.representante = representante;
        this.fecha = fecha;
    }

    /**
     *
     * @return
     */
    public Long getNacionalidad() {
        return nacionalidad;
    }

    /**
     *
     * @param nacionalidad
     */
    public void setNacionalidad(Long nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    /**
     *
     * @return
     */
    public Long getTipoIdentificacion() {
        return tipoIdentificacion;
    }

    /**
     *
     * @param tipoIdentificacion
     */
    public void setTipoIdentificacion(Long tipoIdentificacion) {
        this.tipoIdentificacion = tipoIdentificacion;
    }

    /**
     *
     * @return
     */
    public String getIdentificacion() {
        return identificacion;
    }

    /**
     *
     * @param identificacion
     */
    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    /**
     *
     * @return
     */
    public Long getTipoPersona() {
        return tipoPersona;
    }

    /**
     *
     * @param tipoPersona
     */
    public void setTipoPersona(Long tipoPersona) {
        this.tipoPersona = tipoPersona;
    }

    /**
     *
     * @return
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     *
     * @param descripcion
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     *
     * @return
     */
    public String getDireccion() {
        return direccion;
    }

    /**
     *
     * @param direccion
     */
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    /**
     *
     * @return
     */
    public String getEmailP() {
        return emailP;
    }

    /**
     *
     * @param emailP
     */
    public void setEmailP(String emailP) {
        this.emailP = emailP;
    }

    /**
     *
     * @return
     */
    public String getEmailS() {
        return emailS;
    }

    /**
     *
     * @param emailS
     */
    public void setEmailS(String emailS) {
        this.emailS = emailS;
    }

    /**
     *
     * @return
     */
    public String getCelular() {
        return celular;
    }

    /**
     *
     * @param celular
     */
    public void setCelular(String celular) {
        this.celular = celular;
    }

    /**
     *
     * @return
     */
    public String getConvencional() {
        return convencional;
    }

    /**
     *
     * @param convencional
     */
    public void setConvencional(String convencional) {
        this.convencional = convencional;
    }

    /**
     *
     * @return
     */
    public Boolean getEstado() {
        return estado;
    }

    /**
     *
     * @param estado
     */
    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    /**
     *
     * @return
     */
    public DatosPersonales getRepresentante() {
        return representante;
    }

    /**
     *
     * @param representante
     */
    public void setRepresentante(DatosPersonales representante) {
        this.representante = representante;
    }

    /**
     *
     * @return
     */
    public Date getFecha() {
        return fecha;
    }

    /**
     *
     * @param fecha
     */
    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

}
