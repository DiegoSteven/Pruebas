/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.gson.annotations.Expose;
import jakarta.persistence.*;
import org.ibarra.catastro.config.CatPredioDeserializer;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * @author dfcalderio
 */
@Entity
@Table(name = "cat_predio_alicuota_componente", schema = EsquemaConfig.APP1)

public class CatPredioAlicuotaComponente implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    @Expose
    private Long id;

    @Column(name = "nombre", length = 150)
    @Expose
    private String nombre;

    @Column(name = "numero", length = 100)
    @Expose
    private String numero;

    @Column(name = "area_construccion", precision = 10, scale = 4)
    @Expose
    private BigDecimal areaConstruccion;

    @Column(name = "area_declarada", precision = 10, scale = 4)
    @Expose
    private BigDecimal areaDeclarada;

    @Column(name = "alicuota_util", precision = 10, scale = 4)
    @Expose
    private BigDecimal alicuotaUtil;

    @Column(name = "alicuota_comunal", precision = 10, scale = 4)
    @Expose
    private BigDecimal alicuotaComunal;

    @Column(name = "descripcion_ubicacion", length = 255)
    @Expose
    private String descripcionUbicacion;

    @JoinColumn(name = "id_predio", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @JsonSerialize(using = CatPredioDeserializer.class)
    private CatPredio predio;

    /**
     *
     */
    public CatPredioAlicuotaComponente() {
    }

    /**
     * @return
     */
    public Long getId() {
        return id;
    }

    /**
     * @param id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * @return
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * @return
     */
    public String getNumero() {
        return numero;
    }

    /**
     * @param numero
     */
    public void setNumero(String numero) {
        this.numero = numero;
    }

    /**
     * @param nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * @return
     */
    public BigDecimal getAreaConstruccion() {
        return areaConstruccion;
    }

    /**
     * @param areaConstruccion
     */
    public void setAreaConstruccion(BigDecimal areaConstruccion) {
        this.areaConstruccion = areaConstruccion;
    }

    /**
     * @return
     */
    public BigDecimal getAreaDeclarada() {
        return areaDeclarada;
    }

    /**
     * @param areaDeclarada
     */
    public void setAreaDeclarada(BigDecimal areaDeclarada) {
        this.areaDeclarada = areaDeclarada;
    }

    /**
     * @return
     */
    public BigDecimal getAlicuotaUtil() {
        return alicuotaUtil;
    }

    /**
     * @param alicuotaUtil
     */
    public void setAlicuotaUtil(BigDecimal alicuotaUtil) {
        this.alicuotaUtil = alicuotaUtil;
    }

    /**
     * @return
     */
    public BigDecimal getAlicuotaComunal() {
        return alicuotaComunal;
    }

    /**
     * @param alicuotaComunal
     */
    public void setAlicuotaComunal(BigDecimal alicuotaComunal) {
        this.alicuotaComunal = alicuotaComunal;
    }

    /**
     * @return
     */
    public String getDescripcionUbicacion() {
        return descripcionUbicacion;
    }

    /**
     * @param descripcionUbicacion
     */
    public void setDescripcionUbicacion(String descripcionUbicacion) {
        this.descripcionUbicacion = descripcionUbicacion;
    }

    /**
     * @return
     */
    public CatPredio getPredio() {
        return predio;
    }

    /**
     * @param predio
     */
    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof CatPredioAlicuotaComponente) {
            CatPredioAlicuotaComponente other = (CatPredioAlicuotaComponente) obj;
            return this.id.equals(other.getId());
        }
        return false;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 53 * hash + Objects.hashCode(this.id);
        return hash;
    }

}
