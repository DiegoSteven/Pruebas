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
@Table(schema = EsquemaConfig.PCIUDADANO, name = "ciu_telefono", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"te_ciudadano", "te_numero"})})
public class CiuTelefono implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Column(name = "te_secuencial", nullable = false)
    private Integer teSecuencial;
    @Column(name = "te_numero", length = 15)
    private String teNumero;
    @Column(name = "te_tipo", length = 5)
    private String teTipo;
    @Column(name = "te_estado")
    private Character teEstado;
    @Column(name = "te_operadora", length = 2)
    private String teOperadora;
    @JoinColumn(name = "te_ciudadano")
    @ManyToOne
    private CiuCiudadano teCiudadano;

    /**
     *
     */
    public CiuTelefono() {
    }

    /**
     * @param teSecuencial
     */
    public CiuTelefono(Integer teSecuencial) {
        this.teSecuencial = teSecuencial;
    }

    /**
     * @return
     */
    public Integer getTeSecuencial() {
        return teSecuencial;
    }

    /**
     * @param teSecuencial
     */
    public void setTeSecuencial(Integer teSecuencial) {
        this.teSecuencial = teSecuencial;
    }

    /**
     * @return
     */
    public String getTeNumero() {
        return teNumero;
    }

    /**
     * @param teNumero
     */
    public void setTeNumero(String teNumero) {
        this.teNumero = teNumero;
    }

    /**
     * @return
     */
    public String getTeTipo() {
        return teTipo;
    }

    /**
     * @param teTipo
     */
    public void setTeTipo(String teTipo) {
        this.teTipo = teTipo;
    }

    /**
     * @return
     */
    public Character getTeEstado() {
        return teEstado;
    }

    /**
     * @param teEstado
     */
    public void setTeEstado(Character teEstado) {
        this.teEstado = teEstado;
    }

    /**
     * @return
     */
    public String getTeOperadora() {
        return teOperadora;
    }

    /**
     * @param teOperadora
     */
    public void setTeOperadora(String teOperadora) {
        this.teOperadora = teOperadora;
    }

    /**
     * @return
     */
    public CiuCiudadano getTeCiudadano() {
        return teCiudadano;
    }

    /**
     * @param teCiudadano
     */
    public void setTeCiudadano(CiuCiudadano teCiudadano) {
        this.teCiudadano = teCiudadano;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (teSecuencial != null ? teSecuencial.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CiuTelefono other)) {
            return false;
        }
        return (this.teSecuencial != null || other.teSecuencial == null) && (this.teSecuencial == null || this.teSecuencial.equals(other.teSecuencial));
    }

    @Override
    public String toString() {
        return "CiuTelefono[ teSecuencial=" + teSecuencial + " ]";
    }

}
