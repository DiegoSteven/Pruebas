/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package util.migracion;

import java.math.BigInteger;

/**
 *
 * @author Dairon Freddy
 */
public class Data {

    private String cuenta;
    private BigInteger id_cuenta;
    private BigInteger id_liquidacion;
    private BigInteger estado_liquidacion;
    private BigInteger id_lectura;
    private BigInteger id_pago;

    /**
     *
     */
    public Data() {
    }

    /**
     *
     * @return
     */
    public String getCuenta() {
        return cuenta;
    }

    /**
     *
     * @param cuenta
     */
    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    /**
     *
     * @return
     */
    public BigInteger getId_cuenta() {
        return id_cuenta;
    }

    /**
     *
     * @param id_cuenta
     */
    public void setId_cuenta(BigInteger id_cuenta) {
        this.id_cuenta = id_cuenta;
    }

    /**
     *
     * @return
     */
    public BigInteger getId_liquidacion() {
        return id_liquidacion;
    }

    /**
     *
     * @param id_liquidacion
     */
    public void setId_liquidacion(BigInteger id_liquidacion) {
        this.id_liquidacion = id_liquidacion;
    }

    /**
     *
     * @return
     */
    public BigInteger getEstado_liquidacion() {
        return estado_liquidacion;
    }

    /**
     *
     * @param estado_liquidacion
     */
    public void setEstado_liquidacion(BigInteger estado_liquidacion) {
        this.estado_liquidacion = estado_liquidacion;
    }

    /**
     *
     * @return
     */
    public BigInteger getId_lectura() {
        return id_lectura;
    }

    /**
     *
     * @param id_lectura
     */
    public void setId_lectura(BigInteger id_lectura) {
        this.id_lectura = id_lectura;
    }

    /**
     *
     * @return
     */
    public BigInteger getId_pago() {
        return id_pago;
    }

    /**
     *
     * @param id_pago
     */
    public void setId_pago(BigInteger id_pago) {
        this.id_pago = id_pago;
    }

}
