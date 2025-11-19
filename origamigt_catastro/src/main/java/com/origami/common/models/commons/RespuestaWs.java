package com.origami.common.models.commons;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * The type Respuesta ws.
 */
public class RespuestaWs implements Serializable {

    private Long id;
    private Long idAux;
    private Boolean estado;
    private Object data;
    private String mensaje;
    private String info;
    private String xError;
    private String codigoError;
    private String ip;
    private List result;
    private Object request;

    private BigDecimal valor;

    /**
     * Instantiates a new Respuesta ws.
     */
    public RespuestaWs() {

    }

    public RespuestaWs(Boolean estado, String mensaje) {
        this.estado = estado;
        this.mensaje = mensaje;
    }

    public RespuestaWs(Long id) {
        this.id = id;
        this.valor = BigDecimal.ZERO;
    }

    /**
     * Gets estado.
     *
     * @return the estado
     */
    public Boolean getEstado() {
        return estado;
    }

    /**
     * Sets estado.
     *
     * @param estado the estado
     */
    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    /**
     * Gets data.
     *
     * @return the data
     */
    public Object getData() {
        return data;
    }

    /**
     * Sets data.
     *
     * @param data the data
     */
    public void setData(Object data) {
        this.data = data;
    }

    public String getCodigoError() {
        return codigoError;
    }

    public void setCodigoError(String codigoError) {
        this.codigoError = codigoError;
    }

    /**
     * Gets mensaje.
     *
     * @return the mensaje
     */
    public String getMensaje() {
        return mensaje;
    }

    /**
     * Sets mensaje.
     *
     * @param mensaje the mensaje
     */
    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getxError() {
        return xError;
    }

    public void setxError(String xError) {
        this.xError = xError;
    }

    public List getResult() {
        return result;
    }

    public void setResult(List result) {
        this.result = result;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }


    public Object getRequest() {
        return request;
    }

    public void setRequest(Object request) {
        this.request = request;
    }

    public Long getIdAux() {
        return idAux;
    }

    public void setIdAux(Long idAux) {
        this.idAux = idAux;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }

    @Override
    public String toString() {
        return "RespuestaWs{" +
                "id=" + id +
                ", estado=" + estado +
                ", data='" + data + '\'' +
                ", mensaje='" + mensaje + '\'' +
                ", xError='" + xError + '\'' +
                '}';
    }
}
