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
@Table(name = "formato_reporte", schema = EsquemaConfig.APP1, uniqueConstraints = {
        @UniqueConstraint(columnNames = {"codigo"})})
public class FormatoReporte implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "codigo")
    private String codigo;
    @Column(name = "formato")
    private String formato;
    @Column(name = "fec_cre")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecCre;
    @Column(name = "fec_act")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecAct;
    @Column(name = "estado")
    private Boolean estado;
    @Column(name = "reporte")
    private String reporte;
    @Column(name = "ventanilla")
    private Boolean ventanilla = Boolean.FALSE;
    @Column(name = "genera_cobro")
    private Boolean generaCobro = Boolean.FALSE;

    /**
     *
     */
    public FormatoReporte() {
    }

    /**
     * @param id
     */
    public FormatoReporte(Long id) {
        this.id = id;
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
    public String getCodigo() {
        return codigo;
    }

    /**
     * @param codigo
     */
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    /**
     * @return
     */
    public String getFormato() {
        return formato;
    }

    /**
     * @param formato
     */
    public void setFormato(String formato) {
        this.formato = formato;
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
    public Date getFecAct() {
        return fecAct;
    }

    /**
     * @param fecAct
     */
    public void setFecAct(Date fecAct) {
        this.fecAct = fecAct;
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
    public String getReporte() {
        return reporte;
    }

    /**
     * @param reporte
     */
    public void setReporte(String reporte) {
        this.reporte = reporte;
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
        if (!(object instanceof FormatoReporte)) {
            return false;
        }
        FormatoReporte other = (FormatoReporte) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "FormatoReporte[ id=" + id + " ]";
    }

    /**
     * @return
     */
    public Boolean getVentanilla() {
        return ventanilla;
    }

    /**
     * @param ventanilla
     */
    public void setVentanilla(Boolean ventanilla) {
        this.ventanilla = ventanilla;
    }

    /**
     * @return
     */
    public Boolean getGeneraCobro() {
        return generaCobro;
    }

    /**
     * @param generaCobro
     */
    public void setGeneraCobro(Boolean generaCobro) {
        this.generaCobro = generaCobro;
    }

}
