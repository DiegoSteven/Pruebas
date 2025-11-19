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
public class Liquidacion {

    private Long id;
    private Integer anio;
    private Long tipoLiquidacion;
    private Long comprador;
    private Long vendedor;
    private BigDecimal totalPago;
    private BigDecimal saldo;
    private String nombreComprador;
    private BigDecimal valorExoneracion;
    private Long cuenta;
    private Date fechaIngreso;
    private String usuarioIngreso;
    private Long estadoLiquidacion;

    /**
     *
     */
    public Liquidacion() {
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
    public Long getTipoLiquidacion() {
        return tipoLiquidacion;
    }

    /**
     *
     * @param tipoLiquidacion
     */
    public void setTipoLiquidacion(Long tipoLiquidacion) {
        this.tipoLiquidacion = tipoLiquidacion;
    }

    /**
     *
     * @return
     */
    public Long getComprador() {
        return comprador;
    }

    /**
     *
     * @param comprador
     */
    public void setComprador(Long comprador) {
        this.comprador = comprador;
    }

    /**
     *
     * @return
     */
    public Long getVendedor() {
        return vendedor;
    }

    /**
     *
     * @param vendedor
     */
    public void setVendedor(Long vendedor) {
        this.vendedor = vendedor;
    }

    /**
     *
     * @return
     */
    public BigDecimal getTotalPago() {
        return totalPago;
    }

    /**
     *
     * @param totalPago
     */
    public void setTotalPago(BigDecimal totalPago) {
        this.totalPago = totalPago;
    }

    /**
     *
     * @return
     */
    public BigDecimal getSaldo() {
        return saldo;
    }

    /**
     *
     * @param saldo
     */
    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }

    /**
     *
     * @return
     */
    public String getNombreComprador() {
        return nombreComprador;
    }

    /**
     *
     * @param nombreComprador
     */
    public void setNombreComprador(String nombreComprador) {
        this.nombreComprador = nombreComprador;
    }

    /**
     *
     * @return
     */
    public BigDecimal getValorExoneracion() {
        return valorExoneracion;
    }

    /**
     *
     * @param valorExoneracion
     */
    public void setValorExoneracion(BigDecimal valorExoneracion) {
        this.valorExoneracion = valorExoneracion;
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
    public Date getFechaIngreso() {
        return fechaIngreso;
    }

    /**
     *
     * @param fechaIngreso
     */
    public void setFechaIngreso(Date fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    /**
     *
     * @return
     */
    public String getUsuarioIngreso() {
        return usuarioIngreso;
    }

    /**
     *
     * @param usuarioIngreso
     */
    public void setUsuarioIngreso(String usuarioIngreso) {
        this.usuarioIngreso = usuarioIngreso;
    }

    /**
     *
     * @return
     */
    public Long getEstadoLiquidacion() {
        return estadoLiquidacion;
    }

    /**
     *
     * @param estadoLiquidacion
     */
    public void setEstadoLiquidacion(Long estadoLiquidacion) {
        this.estadoLiquidacion = estadoLiquidacion;
    }

    /**
     *
     * @return
     */
    public Integer getAnio() {
        return anio;
    }

    /**
     *
     * @param anio
     */
    public void setAnio(Integer anio) {
        this.anio = anio;
    }
    
    
}
