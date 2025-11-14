/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.util.Date;

/**
 * @author AngelNavarro
 */
@Entity
@Table(name = "mat_formula_tramite", schema = EsquemaConfig.APP1)

public class MatFormulaTramite implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "nombre", nullable = false, length = 200)
    private String nombre;
    @Column(name = "formula", nullable = false, length = 4000)
    private String formula;
    @Column(name = "n_version")
    private Integer nVersion;
    @Column(name = "fec_cre")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecCre;
    @Column(name = "estado")
    private Boolean estado = true;
    @Column(name = "prefijo", length = 10)
    private String prefijo;
    @JoinColumn(name = "tipo_tramite", referencedColumnName = "id", nullable = false)
    @ManyToOne
    private GeTipoTramite tipoTramite;

    /**
     *
     */
    public MatFormulaTramite() {
    }

    /**
     * @param id
     */
    public MatFormulaTramite(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param nombre
     * @param formula
     */
    public MatFormulaTramite(Long id, String nombre, String formula) {
        this.id = id;
        this.nombre = nombre;
        this.formula = formula;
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
    public Integer getnVersion() {
        return nVersion;
    }

    /**
     * @param nVersion
     */
    public void setnVersion(Integer nVersion) {
        this.nVersion = nVersion;
    }

    /**
     * @return
     */
    public String getNombre() {
        return nombre;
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
    public String getFormula() {
        return formula;
    }

    /**
     * @param formula
     */
    public void setFormula(String formula) {
        this.formula = formula;
    }

    /**
     * @return
     */
    public Integer getNVersion() {
        return nVersion;
    }

    /**
     * @param nVersion
     */
    public void setNVersion(Integer nVersion) {
        this.nVersion = nVersion;
    }

    /**
     * @return
     */
    public Date getFecCre() {
        return fecCre;
    }

    /**
     * @param fecCre
     */
    public void setFecCre(Date fecCre) {
        this.fecCre = fecCre;
    }

    /**
     * @return
     */
    public Boolean getEstado() {
        return estado;
    }

    /**
     * @param estado
     */
    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    /**
     * @return
     */
    public GeTipoTramite getTipoTramite() {
        return tipoTramite;
    }

    /**
     * @param tipoTramite
     */
    public void setTipoTramite(GeTipoTramite tipoTramite) {
        this.tipoTramite = tipoTramite;
    }

    /**
     * @return
     */
    public String getPrefijo() {
        return prefijo;
    }

    /**
     * @param prefijo
     */
    public void setPrefijo(String prefijo) {
        this.prefijo = prefijo;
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
        if (!(object instanceof MatFormulaTramite)) {
            return false;
        }
        MatFormulaTramite other = (MatFormulaTramite) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "MatFormulaTramite[ id=" + id + " ]";
    }

}
