/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.entities.ibarra;

import com.origami.sgm.entities.FinanPrestamoPredio;
import jakarta.persistence.NamedQueries;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author TIC
 */



public class FinanSaldoPrestamo implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    

    private Integer codigoSaldo;
    

    private String anio;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation

    private BigDecimal saldo;
    
    
    private FinanPrestamoPredio codigoPrestamo;

    public FinanSaldoPrestamo() {
    }

    public FinanSaldoPrestamo(Integer codigoSaldo) {
        this.codigoSaldo = codigoSaldo;
    }

    public Integer getCodigoSaldo() {
        return codigoSaldo;
    }

    public void setCodigoSaldo(Integer codigoSaldo) {
        this.codigoSaldo = codigoSaldo;
    }

    public String getAnio() {
        return anio;
    }

    public void setAnio(String anio) {
        this.anio = anio;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }

    public FinanPrestamoPredio getCodigoPrestamo() {
        return codigoPrestamo;
    }

    public void setCodigoPrestamo(FinanPrestamoPredio codigoPrestamo) {
        this.codigoPrestamo = codigoPrestamo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (codigoSaldo != null ? codigoSaldo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof FinanSaldoPrestamo)) {
            return false;
        }
        FinanSaldoPrestamo other = (FinanSaldoPrestamo) object;
        if ((this.codigoSaldo == null && other.codigoSaldo != null) || (this.codigoSaldo != null && !this.codigoSaldo.equals(other.codigoSaldo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "FinanSaldoPrestamo[ codigoSaldo=" + codigoSaldo + " ]";
    }

}
