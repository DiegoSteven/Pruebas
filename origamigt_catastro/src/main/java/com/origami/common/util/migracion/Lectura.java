/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package util.migracion;

import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author Dairon Freddy
 */
public class Lectura {

    private Long id;
    private Long cuenta;
    private Short estado;
    private Date fechaLectura;
    private BigDecimal valor;
    private BigDecimal consumo;
    private Long liquidacion;
    private Long liquidacionAmazon;
    private Long novedad;
    private Double coordX;
    private Double coordY;
    private Date fechaVenciemiento;
    private String geom;

    /**
     *
     */
    public Lectura() {
    }

    /**
     *
     * @return
     */
    public Long getId() {
        return id;
    }

    /**
     *
     * @param id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     *
     * @return
     */
    public Long getCuenta() {
        return cuenta;
    }

    /**
     *
     * @param cuenta
     */
    public void setCuenta(Long cuenta) {
        this.cuenta = cuenta;
    }

    /**
     *
     * @return
     */
    public Short getEstado() {
        return estado;
    }

    /**
     *
     * @param estado
     */
    public void setEstado(Short estado) {
        this.estado = estado;
    }

    /**
     *
     * @return
     */
    public Date getFechaLectura() {
        return fechaLectura;
    }

    /**
     *
     * @param fechaLectura
     */
    public void setFechaLectura(Date fechaLectura) {
        this.fechaLectura = fechaLectura;
    }

    /**
     *
     * @return
     */
    public BigDecimal getValor() {
        return valor;
    }

    /**
     *
     * @param valor
     */
    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    /**
     *
     * @return
     */
    public BigDecimal getConsumo() {
        return consumo;
    }

    /**
     *
     * @param consumo
     */
    public void setConsumo(BigDecimal consumo) {
        this.consumo = consumo;
    }

    /**
     *
     * @return
     */
    public Long getLiquidacion() {
        return liquidacion;
    }

    /**
     *
     * @param liquidacion
     */
    public void setLiquidacion(Long liquidacion) {
        this.liquidacion = liquidacion;
    }

    /**
     *
     * @return
     */
    public Long getNovedad() {
        if (novedad == 0) {
            novedad = null;
        }
        return novedad;
    }

    /**
     *
     * @param novedad
     */
    public void setNovedad(Long novedad) {
        this.novedad = novedad;
    }

    /**
     *
     * @return
     */
    public Double getCoordX() {
        return coordX;
    }

    /**
     *
     * @param coordX
     */
    public void setCoordX(Double coordX) {
        this.coordX = coordX;
    }

    /**
     *
     * @return
     */
    public Double getCoordY() {
        return coordY;
    }

    /**
     *
     * @param coordY
     */
    public void setCoordY(Double coordY) {
        this.coordY = coordY;
    }

    /**
     *
     * @return
     */
    public Date getFechaVenciemiento() {
        return fechaVenciemiento;
    }

    /**
     *
     * @param fechaVenciemiento
     */
    public void setFechaVenciemiento(Date fechaVenciemiento) {
        this.fechaVenciemiento = fechaVenciemiento;
    }

    /**
     *
     * @return
     */
    public String getGeom() {
        return geom;
    }

    /**
     *
     * @param geom
     */
    public void setGeom(String geom) {
        this.geom = geom;
    }

    /**
     *
     * @return
     */
    public Long getLiquidacionAmazon() {
        return liquidacionAmazon;
    }

    /**
     *
     * @param liquidacionAmazon
     */
    public void setLiquidacionAmazon(Long liquidacionAmazon) {
        this.liquidacionAmazon = liquidacionAmazon;
    }
    
    

    @Override
    public String toString() {
        return super.toString(); //To change body of generated methods, choose Tools | Templates.
    }

    
}
