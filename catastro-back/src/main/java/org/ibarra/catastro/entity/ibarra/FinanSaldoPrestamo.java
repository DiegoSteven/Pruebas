/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity.ibarra;

import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @author TIC
 */
@Entity
@Table(name = "finan_saldo_prestamo", schema = EsquemaConfig.CATASTRO)
public class FinanSaldoPrestamo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo_saldo")
    private Integer codigoSaldo;
    @Column(name = "anio")
    private String anio;
    @Column(name = "saldo")
    private BigDecimal saldo;
    @JoinColumn(name = "codigo_prestamo", referencedColumnName = "codigo_prestamo")
    @ManyToOne(fetch = FetchType.LAZY)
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
        if (!(object instanceof FinanSaldoPrestamo other)) {
            return false;
        }
        return (this.codigoSaldo != null || other.codigoSaldo == null) && (this.codigoSaldo == null || this.codigoSaldo.equals(other.codigoSaldo));
    }

    @Override
    public String toString() {
        return "FinanSaldoPrestamo[ codigoSaldo=" + codigoSaldo + " ]";
    }

}
