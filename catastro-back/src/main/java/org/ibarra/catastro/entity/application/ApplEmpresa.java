/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity.application;

import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/**
 * @author Fernando
 */
@Entity
@Table(name = "empresa", schema = EsquemaConfig.APPLICATION)
@SequenceGenerator(name = "appl_empresa_id_seq", sequenceName = EsquemaConfig.APPLICATION + ".empresa_id_seq", allocationSize = 1)
public class ApplEmpresa implements Serializable {

    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "appl_empresa_id_seq")
    private Long id;

    @Column(name = "razon_social", length = 200)
    private String razonSocial;

    @Column(name = "nombre_comercial", length = 200)
    private String nombreComercial;

    @JoinColumn(name = "tipo_empresa", referencedColumnName = "id")
    @ManyToOne
    private ApplTipoEmpresa tipoEmpresa;

    @JoinColumn(name = "act_econ", referencedColumnName = "id")
    @ManyToOne
    private ApplActividadEconomica actEcon;

    @Column(name = "sitio_web", length = 200)
    private String sitioWeb;

    @Column(name = "fec_cre")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecCre;

    @Column(name = "estado")
    private Integer estado;

    @Column(name = "codigo_canton")
    private Long codigoCanton;

    @Column(name = "codigo_provincia")
    private Long codigoProvincia;

    @Column(name = "url_predio")
    private String urlPredio;

    /**
     * @return
     */
    public String getUrlPredio() {
        return urlPredio;
    }

    /**
     * @param urlPredio
     */
    public void setUrlPredio(String urlPredio) {
        this.urlPredio = urlPredio;
    }

    /**
     *
     */
    public ApplEmpresa() {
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
    public String getRazonSocial() {
        return razonSocial;
    }

    /**
     * @param razonSocial
     */
    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    /**
     * @return
     */
    public String getNombreComercial() {
        return nombreComercial;
    }

    /**
     * @param nombreComercial
     */
    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }

    /**
     * @return
     */
    public ApplTipoEmpresa getTipoEmpresa() {
        return tipoEmpresa;
    }

    /**
     * @param tipoEmpresa
     */
    public void setTipoEmpresa(ApplTipoEmpresa tipoEmpresa) {
        this.tipoEmpresa = tipoEmpresa;
    }

    /**
     * @return
     */
    public ApplActividadEconomica getActEcon() {
        return actEcon;
    }

    /**
     * @param actEcon
     */
    public void setActEcon(ApplActividadEconomica actEcon) {
        this.actEcon = actEcon;
    }

    /**
     * @return
     */
    public String getSitioWeb() {
        return sitioWeb;
    }

    /**
     * @param sitioWeb
     */
    public void setSitioWeb(String sitioWeb) {
        this.sitioWeb = sitioWeb;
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
    public Integer getEstado() {
        return estado;
    }

    /**
     * @param estado
     */
    public void setEstado(Integer estado) {
        this.estado = estado;
    }

    /**
     * @return
     */
    public Long getCodigoCanton() {
        return codigoCanton;
    }

    /**
     * @param codigoCanton
     */
    public void setCodigoCanton(Long codigoCanton) {
        this.codigoCanton = codigoCanton;
    }

    /**
     * @return
     */
    public Long getCodigoProvincia() {
        return codigoProvincia;
    }

    /**
     * @param codigoProvincia
     */
    public void setCodigoProvincia(Long codigoProvincia) {
        this.codigoProvincia = codigoProvincia;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 29 * hash + Objects.hashCode(this.id);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final ApplEmpresa other = (ApplEmpresa) obj;
        if (!Objects.equals(this.id, other.id)) {
            return false;
        }
        return true;
    }

}
