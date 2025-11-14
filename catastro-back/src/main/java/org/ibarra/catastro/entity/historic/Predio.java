/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity.historic;

import com.origami.annotations.Report;
import com.origami.annotations.ReportField;
import jakarta.persistence.*;
import org.ibarra.catastro.entity.CatPredio;
import org.ibarra.catastro.entity.GeDocumentos;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.util.Date;

/**
 * @author AngelNavarro
 */
@Report(description = "Historico Predio")
@Entity
@Table(name = "predio", schema = EsquemaConfig.HISTORICO)
public class Predio implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "predio", nullable = false)
    private long predio;
    @Column(name = "ficha_ant", columnDefinition = EsquemaConfig.LONG_TEXT_TYPE)
    private String fichaAnt;
    @Column(name = "ficha_act", columnDefinition = EsquemaConfig.LONG_TEXT_TYPE)
    private String fichaAct;
    @ReportField(description = "Fecha Modificacion")
    @Column(name = "fec_cre")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecCre;
    @Column(name = "fec_act")
    @Temporal(TemporalType.TIMESTAMP)
    @ReportField(description = "Usuario Modificacion")
    private Date fecAct;
    @Column(name = "usuario", length = 100)
    private String usuario;
    @Column(name = "observacion", length = 2147483647)
    private String observacion;
    @Column(name = "ficha_edificacion_ant", length = 2147483647, columnDefinition = EsquemaConfig.LONG_TEXT_TYPE)
    private String fichaEdificacionAnt;
    @Column(name = "ficha_edificacion_act", length = 2147483647, columnDefinition = EsquemaConfig.LONG_TEXT_TYPE)
    private String fichaEdificacionAct;
    @Column(name = "ficha_model_ant", length = 2147483647, columnDefinition = EsquemaConfig.LONG_TEXT_TYPE)
    private String fichaModelAnt;
    @Column(name = "ficha_model_act", length = 2147483647, columnDefinition = EsquemaConfig.LONG_TEXT_TYPE)
    private String fichaModelAct;
    @Column(name = "migrado")
    private Boolean migrado;
    @JoinColumn(name = "ge_documento", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private GeDocumentos geDocumento;

    @ReportField(description = "Cambios Realizados")
    @Column(name = "cambios", length = 2147483647, columnDefinition = EsquemaConfig.LONG_TEXT_TYPE)
    private String cambios;
    @Transient
    private CatPredio catPredio;
    @Transient
    private CatPredio catPredioAnt;

    /**
     *
     */
    public Predio() {
    }

    /**
     * @param id
     */
    public Predio(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param predio
     */
    public Predio(Long id, long predio) {
        this.id = id;
        this.predio = predio;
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
    public long getPredio() {
        return predio;
    }

    /**
     * @param predio
     */
    public void setPredio(long predio) {
        this.predio = predio;
    }

    /**
     * @return
     */
    public String getFichaAnt() {
        return fichaAnt;
    }

    /**
     * @param fichaAnt
     */
    public void setFichaAnt(String fichaAnt) {
        this.fichaAnt = fichaAnt;
    }

    /**
     * @return
     */
    public String getFichaAct() {
        return fichaAct;
    }

    /**
     * @param fichaAct
     */
    public void setFichaAct(String fichaAct) {
        this.fichaAct = fichaAct;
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
    public String getUsuario() {
        return usuario;
    }

    /**
     * @param usuario
     */
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    /**
     * @return
     */
    public String getObservacion() {
        return observacion;
    }

    /**
     * @param observacion
     */
    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    /**
     * @return
     */
    public String getFichaEdificacionAnt() {
        return fichaEdificacionAnt;
    }

    /**
     * @param fichaEdificacionAnt
     */
    public void setFichaEdificacionAnt(String fichaEdificacionAnt) {
        this.fichaEdificacionAnt = fichaEdificacionAnt;
    }

    /**
     * @return
     */
    public String getFichaEdificacionAct() {
        return fichaEdificacionAct;
    }

    /**
     * @param fichaEdificacionAct
     */
    public void setFichaEdificacionAct(String fichaEdificacionAct) {
        this.fichaEdificacionAct = fichaEdificacionAct;
    }

    /**
     * @return
     */
    public Boolean getMigrado() {
        return migrado;
    }

    /**
     * @param migrado
     */
    public void setMigrado(Boolean migrado) {
        this.migrado = migrado;
    }

    /**
     * @return
     */
    public String getFichaModelAnt() {
        return fichaModelAnt;
    }

    /**
     * @param fichaModelAnt
     */
    public void setFichaModelAnt(String fichaModelAnt) {
        this.fichaModelAnt = fichaModelAnt;
    }

    /**
     * @return
     */
    public String getFichaModelAct() {
        return fichaModelAct;
    }

    /**
     * @param fichaModelAct
     */
    public void setFichaModelAct(String fichaModelAct) {
        this.fichaModelAct = fichaModelAct;
    }

    /**
     * @return
     */
    public GeDocumentos getGeDocumento() {
        return geDocumento;
    }

    /**
     * @param geDocumento
     */
    public void setGeDocumento(GeDocumentos geDocumento) {
        this.geDocumento = geDocumento;
    }

    /**
     * @return
     */
    public String getCambios() {
        return cambios;
    }

    /**
     * @param cambios
     */
    public void setCambios(String cambios) {
        this.cambios = cambios;
    }
    

    public void setCatPredioAnt(CatPredio catPredioAnt) {
        this.catPredioAnt = catPredioAnt;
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
        if (!(object instanceof Predio other)) {
            return false;
        }
        return (this.id != null || other.id == null) && (this.id == null || this.id.equals(other.id));
    }

    @Override
    public String toString() {
        return "historic.Predio[ id=" + id + " ]";
    }

}
