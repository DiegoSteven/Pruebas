/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity.ibarra;

import com.origami.annotations.ReportField;
import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;

/**
 * @author TIC
 */
@Entity
@Table(name = "finan_prestamo", schema = EsquemaConfig.CATASTRO)
public class FinanPrestamo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Column(name = "cod_finan_prestamo")
    private Integer codFinanPrestamo;
    @Column(name = "descripcion_finan_prestamo")
    @ReportField(description = "Descripción")
    private String descripcionFinanPrestamo;
    @Column(name = "estado_finan_prestamo")
    private String estadoFinanPrestamo;

    /**
     *
     */
    public FinanPrestamo() {
    }

    /**
     * @param codFinanPrestamo
     */
    public FinanPrestamo(Integer codFinanPrestamo) {
        this.codFinanPrestamo = codFinanPrestamo;
    }

    /**
     * @return
     */
    public Integer getCodFinanPrestamo() {
        return codFinanPrestamo;
    }

    /**
     * @param codFinanPrestamo
     */
    public void setCodFinanPrestamo(Integer codFinanPrestamo) {
        this.codFinanPrestamo = codFinanPrestamo;
    }

    /**
     * @return
     */
    public String getDescripcionFinanPrestamo() {
        return descripcionFinanPrestamo;
    }

    /**
     * @param descripcionFinanPrestamo
     */
    public void setDescripcionFinanPrestamo(String descripcionFinanPrestamo) {
        this.descripcionFinanPrestamo = descripcionFinanPrestamo;
    }

    /**
     * @return
     */
    public String getEstadoFinanPrestamo() {
        return estadoFinanPrestamo;
    }

    /**
     * @param estadoFinanPrestamo
     */
    public void setEstadoFinanPrestamo(String estadoFinanPrestamo) {
        this.estadoFinanPrestamo = estadoFinanPrestamo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (codFinanPrestamo != null ? codFinanPrestamo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof FinanPrestamo other)) {
            return false;
        }
        return (this.codFinanPrestamo != null || other.codFinanPrestamo == null) && (this.codFinanPrestamo == null || this.codFinanPrestamo.equals(other.codFinanPrestamo));
    }

    @Override
    public String toString() {
        return "FinanPrestamo[ codFinanPrestamo=" + codFinanPrestamo + " ]";
    }

}
