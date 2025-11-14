/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity.ibarra;


import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;

/**
 * @author Origami13
 */
@Entity
@Table(schema = EsquemaConfig.PCIUDADANO, name = "ciu_direccion")
public class CiuDireccion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Column(name = "di_secuencia", nullable = false)
    private Integer diSecuencia;
    //    @Column(name = "di_ciudad", length = 5)
    private String diCiudad;
    @Column(name = "di_calle_principal", length = 100)
    private String diCallePrincipal;
    @Column(name = "di_numero", length = 10)
    private String diNumero;
    @Column(name = "di_calle_secundaria", length = 100)
    private String diCalleSecundaria;
    @Column(name = "di_tipo", length = 2)
    private String diTipo;
    @Column(name = "di_referencia", length = 250)
    private String diReferencia;
    @Column(name = "di_provincia")
    private Integer diProvincia;
    @Column(name = "di_parroquia")
    private Integer diParroquia;
    @Column(name = "di_descripcion", length = 150)
    private String diDescripcion;
    @JoinColumn(name = "di_ciudadano")
    @ManyToOne
    private CiuCiudadano diCiudadano;

    // Nueva propiedad en minúsculas solicitada: pciudadano (transitoria, delega en diCiudadano)
    @Transient
    private CiuCiudadano pciudadano;

    /**
     *
     */
    public CiuDireccion() {
    }

    /**
     * @param diSecuencia
     */
    public CiuDireccion(Integer diSecuencia) {
        this.diSecuencia = diSecuencia;
    }

    /**
     * @return
     */
    public Integer getDiSecuencia() {
        return diSecuencia;
    }

    /**
     * @param diSecuencia
     */
    public void setDiSecuencia(Integer diSecuencia) {
        this.diSecuencia = diSecuencia;
    }

    /**
     * @return
     */
    public String getDiCiudad() {
        return diCiudad;
    }

    /**
     * @param diCiudad
     */
    public void setDiCiudad(String diCiudad) {
        this.diCiudad = diCiudad;
    }

    /**
     * @return
     */
    public String getDiCallePrincipal() {
        return diCallePrincipal;
    }

    /**
     * @param diCallePrincipal
     */
    public void setDiCallePrincipal(String diCallePrincipal) {
        this.diCallePrincipal = diCallePrincipal;
    }

    /**
     * @return
     */
    public String getDiNumero() {
        return diNumero;
    }

    /**
     * @param diNumero
     */
    public void setDiNumero(String diNumero) {
        this.diNumero = diNumero;
    }

    /**
     * @return
     */
    public String getDiCalleSecundaria() {
        return diCalleSecundaria;
    }

    /**
     * @param diCalleSecundaria
     */
    public void setDiCalleSecundaria(String diCalleSecundaria) {
        this.diCalleSecundaria = diCalleSecundaria;
    }

    /**
     * @return
     */
    public String getDiTipo() {
        return diTipo;
    }

    /**
     * @param diTipo
     */
    public void setDiTipo(String diTipo) {
        this.diTipo = diTipo;
    }

    /**
     * @return
     */
    public String getDiReferencia() {
        return diReferencia;
    }

    /**
     * @param diReferencia
     */
    public void setDiReferencia(String diReferencia) {
        this.diReferencia = diReferencia;
    }

    /**
     * @return
     */
    public Integer getDiProvincia() {
        return diProvincia;
    }

    /**
     * @param diProvincia
     */
    public void setDiProvincia(Integer diProvincia) {
        this.diProvincia = diProvincia;
    }

    /**
     * @return
     */
    public Integer getDiParroquia() {
        return diParroquia;
    }

    /**
     * @param diParroquia
     */
    public void setDiParroquia(Integer diParroquia) {
        this.diParroquia = diParroquia;
    }

    /**
     * @return
     */
    public String getDiDescripcion() {
        return diDescripcion;
    }

    /**
     * @param diDescripcion
     */
    public void setDiDescripcion(String diDescripcion) {
        this.diDescripcion = diDescripcion;
    }

    /**
     * @return
     */
    public CiuCiudadano getDiCiudadano() {
        return diCiudadano;
    }

    /**
     * @param diCiudadano
     */
    public void setDiCiudadano(CiuCiudadano diCiudadano) {
        this.diCiudadano = diCiudadano;
    }

    /**
     * Getter para pciudadano (minúsculas). Devuelve la misma instancia mapeada por diCiudadano.
     *
     * @return
     */
    public CiuCiudadano getPciudadano() {
        return this.diCiudadano;
    }


    @Override
    public int hashCode() {
        int hash = 0;
        hash += (diSecuencia != null ? diSecuencia.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof CiuDireccion other)) {
            return false;
        }
        return (this.diSecuencia != null || other.diSecuencia == null) && (this.diSecuencia == null || this.diSecuencia.equals(other.diSecuencia));
    }

    @Override
    public String toString() {
        return "CiuDireccion[ diSecuencia=" + diSecuencia + " ]";
    }

}
