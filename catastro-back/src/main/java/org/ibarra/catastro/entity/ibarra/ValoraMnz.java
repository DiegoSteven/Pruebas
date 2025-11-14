package org.ibarra.catastro.entity.ibarra;

import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @author Angel Navarro
 * @date Jan 18, 2018
 */
@Entity
@Table(name = "valora_mnz", schema = EsquemaConfig.VALORACION)
public class ValoraMnz implements Serializable {

    private static final long serialVersionUID = 1L;
    @Column(name = "clave_total", length = 12)
    private String claveTotal;
    @Column(length = 4)
    private String parroquia;
    @Column(length = 4)
    private String zona;
    @Column(length = 4)
    private String sector;
    @Column(length = 4)
    private String manzana;
    private BigDecimal total;
    @Column(name = "n_zona")
    private Integer nZona;
    @Column(name = "costo_zona")
    private BigDecimal costoZona;
    private BigDecimal costo;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Integer id;
    @Column(name = "observaciones")
    private String observaciones;

    /**
     *
     */
    public ValoraMnz() {
    }

    /**
     * @param claveTotal
     * @param parroquia
     * @param zona
     * @param sector
     * @param manzana
     * @param total
     * @param nZona
     * @param costoZona
     * @param costo
     */
    public ValoraMnz(String claveTotal, String parroquia, String zona, String sector, String manzana, BigDecimal total, Integer nZona, BigDecimal costoZona, BigDecimal costo) {
        this.claveTotal = claveTotal;
        this.parroquia = parroquia;
        this.zona = zona;
        this.sector = sector;
        this.manzana = manzana;
        this.total = total;
        this.nZona = nZona;
        this.costoZona = costoZona;
        this.costo = costo;
    }

    /**
     * @param id
     */
    public ValoraMnz(Integer id) {
        this.id = id;
    }

    /**
     * @return
     */
    public String getClaveTotal() {
        return claveTotal;
    }

    /**
     * @param claveTotal
     */
    public void setClaveTotal(String claveTotal) {
        this.claveTotal = claveTotal;
    }

    /**
     * @return
     */
    public String getParroquia() {
        return parroquia;
    }

    /**
     * @param parroquia
     */
    public void setParroquia(String parroquia) {
        this.parroquia = parroquia;
    }

    /**
     * @return
     */
    public String getZona() {
        return zona;
    }

    /**
     * @param zona
     */
    public void setZona(String zona) {
        this.zona = zona;
    }

    /**
     * @return
     */
    public String getSector() {
        return sector;
    }

    /**
     * @param sector
     */
    public void setSector(String sector) {
        this.sector = sector;
    }

    /**
     * @return
     */
    public String getManzana() {
        return manzana;
    }

    /**
     * @param manzana
     */
    public void setManzana(String manzana) {
        this.manzana = manzana;
    }

    /**
     * @return
     */
    public BigDecimal getTotal() {
        return total;
    }

    /**
     * @param total
     */
    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    /**
     * @return
     */
    public Integer getNZona() {
        return nZona;
    }

    /**
     * @param nZona
     */
    public void setNZona(Integer nZona) {
        this.nZona = nZona;
    }

    /**
     * @return
     */
    public BigDecimal getCostoZona() {
        return costoZona;
    }

    /**
     * @param costoZona
     */
    public void setCostoZona(BigDecimal costoZona) {
        this.costoZona = costoZona;
    }

    /**
     * @return
     */
    public BigDecimal getCosto() {
        return costo;
    }

    /**
     * @param costo
     */
    public void setCosto(BigDecimal costo) {
        this.costo = costo;
    }

    /**
     * @return
     */
    public Integer getId() {
        return id;
    }

    /**
     * @param id
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * @return
     */
    public String getObservaciones() {
        return observaciones;
    }

    /**
     * @param observaciones
     */
    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ValoraMnz other)) {
            return false;
        }
        return (this.id != null || other.id == null) && (this.id == null || this.id.equals(other.id));
    }

    @Override
    public String toString() {
        return "ValoraMnz[ id=" + id + " ]";
    }

}
