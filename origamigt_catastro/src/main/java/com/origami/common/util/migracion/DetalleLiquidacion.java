/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package util.migracion;

import java.math.BigDecimal;

/**
 *
 * @author Dairon Freddy
 */
public class DetalleLiquidacion {
    
    private Long id;
    private Long liquidacion;
    private Long rubro;
    private BigDecimal valor;
    private BigDecimal valorRecaudado;

    /**
     *
     */
    public DetalleLiquidacion() {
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
    public Long getRubro() {
        return rubro;
    }

    /**
     *
     * @param rubro
     */
    public void setRubro(Long rubro) {
        this.rubro = rubro;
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
    public BigDecimal getValorRecaudado() {
        return valorRecaudado;
    }

    /**
     *
     * @param valorRecaudado
     */
    public void setValorRecaudado(BigDecimal valorRecaudado) {
        this.valorRecaudado = valorRecaudado;
    }
    
    
}
