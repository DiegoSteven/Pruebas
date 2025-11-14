/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity.historic;

import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

/**
 * @author AngelNavarro
 */
@Entity
@Table(name = "valoracion_predial", schema = EsquemaConfig.HISTORICO)

public class ValoracionPredial implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "num_version", nullable = false)
    private long numVersion;
    @Column(name = "periodo", nullable = false)
    private int periodo;
    @Column(name = "num_predio", nullable = false)
    private long numPredio;
    @Column(name = "id_predio")
    private Long idPredio;
    @Column(name = "clave_mz", length = 50)
    private String claveMz;
    @Column(name = "codigo_catastral", length = 50)
    private String codigoCatastral;
    @Column(name = "matriz")
    private Boolean matriz;
    @Column(name = "numero_matriz")
    private BigInteger numeroMatriz;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "area_solar", precision = 14, scale = 4)
    private BigDecimal areaSolar;
    @Column(name = "area_construccion", precision = 14, scale = 4)
    private BigDecimal areaConstruccion;
    @Column(name = "area_solar_tipo", precision = 14, scale = 4)
    private BigDecimal areaSolarTipo;
    @Column(name = "frente_solar", precision = 14, scale = 4)
    private BigDecimal frenteSolar;
    @Column(name = "frente_solar_tipo", precision = 14, scale = 4)
    private BigDecimal frenteSolarTipo;
    @Column(name = "cant_servicios")
    private Integer cantServicios;
    @Column(name = "subsector")
    private Integer subsector;
    @Column(name = "valor_m2_subsector", precision = 14, scale = 4)
    private BigDecimal valorM2Subsector;
    @Column(name = "alfa", precision = 14, scale = 4)
    private BigDecimal alfa;
    @Column(name = "beta", precision = 14, scale = 4)
    private BigDecimal beta;
    @Column(name = "y", precision = 14, scale = 4)
    private BigDecimal y;
    @Column(name = "fact_ext", precision = 14, scale = 4)
    private BigDecimal factExt;
    @Column(name = "fact_frente", precision = 14, scale = 4)
    private BigDecimal factFrente;
    @Column(name = "fact_geometrico", precision = 14, scale = 4)
    private BigDecimal factGeometrico;
    @Column(name = "fact_servicio", precision = 14, scale = 4)
    private BigDecimal factServicio;
    @Column(name = "fact_correlacion", precision = 14, scale = 4)
    private BigDecimal factCorrelacion;
    @Column(name = "banda_impositiva", precision = 14, scale = 4)
    private BigDecimal bandaImpositiva;
    @Column(name = "ip_ant", precision = 14, scale = 4)
    private BigDecimal ipAnt;
    @Column(name = "ip_act", precision = 14, scale = 4)
    private BigDecimal ipAct;
    @Column(name = "rmj_ant", precision = 14, scale = 4)
    private BigDecimal rmjAnt;
    @Column(name = "rmj_act", precision = 14, scale = 4)
    private BigDecimal rmjAct;
    @Column(name = "sne_ant", precision = 14, scale = 4)
    private BigDecimal sneAnt;
    @Column(name = "sne_act", precision = 14, scale = 4)
    private BigDecimal sneAct;
    @Column(name = "rb_ant", precision = 14, scale = 4)
    private BigDecimal rbAnt;
    @Column(name = "rb_act", precision = 14, scale = 4)
    private BigDecimal rbAct;
    @Column(name = "emision_ant", precision = 14, scale = 4)
    private BigDecimal emisionAnt;
    @Column(name = "emision_act", precision = 14, scale = 4)
    private BigDecimal emisionAct;
    @Column(name = "avsol_ant", precision = 14, scale = 4)
    private BigDecimal avsolAnt;
    @Column(name = "avedif_ant", precision = 14, scale = 4)
    private BigDecimal avedifAnt;
    @Column(name = "avmun_ant", precision = 14, scale = 4)
    private BigDecimal avmunAnt;
    @Column(name = "tasa_mant", precision = 14, scale = 4)
    private BigDecimal tasaMant;
    @Column(name = "alicuota", precision = 14, scale = 4)
    private BigDecimal alicuota;
    @Column(name = "avaluo_solar", precision = 14, scale = 4)
    private BigDecimal avaluoSolar;
    @Column(name = "avaluo_edificacion", precision = 14, scale = 4)
    private BigDecimal avaluoEdificacion;
    @Column(name = "avaluo_municipal", precision = 14, scale = 4)
    private BigDecimal avaluoMunicipal;
    @Column(name = "avaluo_municipal_matriz", precision = 14, scale = 4)
    private BigDecimal avaluoMunicipalMatriz;
    @Column(name = "fec_cre")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecCre;
    @Column(name = "usr_cre", length = 50)
    private String usrCre;
    @Column(name = "contribuyente", length = 500)
    private String contribuyente;
    @Column(name = "liquidacion", nullable = false)
    private Long liquidacion;

    /**
     *
     */
    public ValoracionPredial() {
    }

    /**
     * @param id
     */
    public ValoracionPredial(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param numVersion
     * @param periodo
     * @param numPredio
     */
    public ValoracionPredial(Long id, long numVersion, int periodo, long numPredio) {
        this.id = id;
        this.numVersion = numVersion;
        this.periodo = periodo;
        this.numPredio = numPredio;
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
    public long getNumVersion() {
        return numVersion;
    }

    /**
     * @param numVersion
     */
    public void setNumVersion(long numVersion) {
        this.numVersion = numVersion;
    }

    /**
     * @return
     */
    public int getPeriodo() {
        return periodo;
    }

    /**
     * @param periodo
     */
    public void setPeriodo(int periodo) {
        this.periodo = periodo;
    }

    /**
     * @return
     */
    public long getNumPredio() {
        return numPredio;
    }

    /**
     * @param numPredio
     */
    public void setNumPredio(long numPredio) {
        this.numPredio = numPredio;
    }

    /**
     * @return
     */
    public String getClaveMz() {
        return claveMz;
    }

    /**
     * @param claveMz
     */
    public void setClaveMz(String claveMz) {
        this.claveMz = claveMz;
    }

    /**
     * @return
     */
    public String getCodigoCatastral() {
        return codigoCatastral;
    }

    /**
     * @param codigoCatastral
     */
    public void setCodigoCatastral(String codigoCatastral) {
        this.codigoCatastral = codigoCatastral;
    }

    /**
     * @return
     */
    public Boolean getMatriz() {
        return matriz;
    }

    /**
     * @param matriz
     */
    public void setMatriz(Boolean matriz) {
        this.matriz = matriz;
    }

    /**
     * @return
     */
    public BigInteger getNumeroMatriz() {
        return numeroMatriz;
    }

    /**
     * @param numeroMatriz
     */
    public void setNumeroMatriz(BigInteger numeroMatriz) {
        this.numeroMatriz = numeroMatriz;
    }

    /**
     * @return
     */
    public BigDecimal getAreaSolar() {
        return areaSolar;
    }

    /**
     * @param areaSolar
     */
    public void setAreaSolar(BigDecimal areaSolar) {
        this.areaSolar = areaSolar;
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
    public BigDecimal getAreaSolarTipo() {
        return areaSolarTipo;
    }

    /**
     * @param areaSolarTipo
     */
    public void setAreaSolarTipo(BigDecimal areaSolarTipo) {
        this.areaSolarTipo = areaSolarTipo;
    }

    /**
     * @return
     */
    public BigDecimal getFrenteSolar() {
        return frenteSolar;
    }

    /**
     * @param frenteSolar
     */
    public void setFrenteSolar(BigDecimal frenteSolar) {
        this.frenteSolar = frenteSolar;
    }

    /**
     * @return
     */
    public BigDecimal getFrenteSolarTipo() {
        return frenteSolarTipo;
    }

    /**
     * @param frenteSolarTipo
     */
    public void setFrenteSolarTipo(BigDecimal frenteSolarTipo) {
        this.frenteSolarTipo = frenteSolarTipo;
    }

    /**
     * @return
     */
    public Integer getCantServicios() {
        return cantServicios;
    }

    /**
     * @param cantServicios
     */
    public void setCantServicios(Integer cantServicios) {
        this.cantServicios = cantServicios;
    }

    /**
     * @return
     */
    public Integer getSubsector() {
        return subsector;
    }

    /**
     * @param subsector
     */
    public void setSubsector(Integer subsector) {
        this.subsector = subsector;
    }

    /**
     * @return
     */
    public BigDecimal getValorM2Subsector() {
        return valorM2Subsector;
    }

    /**
     * @param valorM2Subsector
     */
    public void setValorM2Subsector(BigDecimal valorM2Subsector) {
        this.valorM2Subsector = valorM2Subsector;
    }

    /**
     * @return
     */
    public BigDecimal getAlfa() {
        return alfa;
    }

    /**
     * @param alfa
     */
    public void setAlfa(BigDecimal alfa) {
        this.alfa = alfa;
    }

    /**
     * @return
     */
    public BigDecimal getBeta() {
        return beta;
    }

    /**
     * @param beta
     */
    public void setBeta(BigDecimal beta) {
        this.beta = beta;
    }

    /**
     * @return
     */
    public BigDecimal getY() {
        return y;
    }

    /**
     * @param y
     */
    public void setY(BigDecimal y) {
        this.y = y;
    }

    /**
     * @return
     */
    public BigDecimal getFactExt() {
        return factExt;
    }

    /**
     * @param factExt
     */
    public void setFactExt(BigDecimal factExt) {
        this.factExt = factExt;
    }

    /**
     * @return
     */
    public BigDecimal getFactFrente() {
        return factFrente;
    }

    /**
     * @param factFrente
     */
    public void setFactFrente(BigDecimal factFrente) {
        this.factFrente = factFrente;
    }

    /**
     * @return
     */
    public BigDecimal getFactGeometrico() {
        return factGeometrico;
    }

    /**
     * @param factGeometrico
     */
    public void setFactGeometrico(BigDecimal factGeometrico) {
        this.factGeometrico = factGeometrico;
    }

    /**
     * @return
     */
    public BigDecimal getFactServicio() {
        return factServicio;
    }

    /**
     * @param factServicio
     */
    public void setFactServicio(BigDecimal factServicio) {
        this.factServicio = factServicio;
    }

    /**
     * @return
     */
    public BigDecimal getFactCorrelacion() {
        return factCorrelacion;
    }

    /**
     * @param factCorrelacion
     */
    public void setFactCorrelacion(BigDecimal factCorrelacion) {
        this.factCorrelacion = factCorrelacion;
    }

    /**
     * @return
     */
    public BigDecimal getBandaImpositiva() {
        return bandaImpositiva;
    }

    /**
     * @param bandaImpositiva
     */
    public void setBandaImpositiva(BigDecimal bandaImpositiva) {
        this.bandaImpositiva = bandaImpositiva;
    }

    /**
     * @return
     */
    public BigDecimal getIpAnt() {
        return ipAnt;
    }

    /**
     * @param ipAnt
     */
    public void setIpAnt(BigDecimal ipAnt) {
        this.ipAnt = ipAnt;
    }

    /**
     * @return
     */
    public BigDecimal getIpAct() {
        return ipAct;
    }

    /**
     * @param ipAct
     */
    public void setIpAct(BigDecimal ipAct) {
        this.ipAct = ipAct;
    }

    /**
     * @return
     */
    public BigDecimal getRmjAnt() {
        return rmjAnt;
    }

    /**
     * @param rmjAnt
     */
    public void setRmjAnt(BigDecimal rmjAnt) {
        this.rmjAnt = rmjAnt;
    }

    /**
     * @return
     */
    public BigDecimal getRmjAct() {
        return rmjAct;
    }

    /**
     * @param rmjAct
     */
    public void setRmjAct(BigDecimal rmjAct) {
        this.rmjAct = rmjAct;
    }

    /**
     * @return
     */
    public BigDecimal getSneAnt() {
        return sneAnt;
    }

    /**
     * @param sneAnt
     */
    public void setSneAnt(BigDecimal sneAnt) {
        this.sneAnt = sneAnt;
    }

    /**
     * @return
     */
    public BigDecimal getSneAct() {
        return sneAct;
    }

    /**
     * @param sneAct
     */
    public void setSneAct(BigDecimal sneAct) {
        this.sneAct = sneAct;
    }

    /**
     * @return
     */
    public BigDecimal getRbAnt() {
        return rbAnt;
    }

    /**
     * @param rbAnt
     */
    public void setRbAnt(BigDecimal rbAnt) {
        this.rbAnt = rbAnt;
    }

    /**
     * @return
     */
    public BigDecimal getRbAct() {
        return rbAct;
    }

    /**
     * @param rbAct
     */
    public void setRbAct(BigDecimal rbAct) {
        this.rbAct = rbAct;
    }

    /**
     * @return
     */
    public BigDecimal getEmisionAnt() {
        return emisionAnt;
    }

    /**
     * @param emisionAnt
     */
    public void setEmisionAnt(BigDecimal emisionAnt) {
        this.emisionAnt = emisionAnt;
    }

    /**
     * @return
     */
    public BigDecimal getEmisionAct() {
        return emisionAct;
    }

    /**
     * @param emisionAct
     */
    public void setEmisionAct(BigDecimal emisionAct) {
        this.emisionAct = emisionAct;
    }

    /**
     * @return
     */
    public BigDecimal getAvsolAnt() {
        return avsolAnt;
    }

    /**
     * @param avsolAnt
     */
    public void setAvsolAnt(BigDecimal avsolAnt) {
        this.avsolAnt = avsolAnt;
    }

    /**
     * @return
     */
    public BigDecimal getAvedifAnt() {
        return avedifAnt;
    }

    /**
     * @param avedifAnt
     */
    public void setAvedifAnt(BigDecimal avedifAnt) {
        this.avedifAnt = avedifAnt;
    }

    /**
     * @return
     */
    public BigDecimal getAvmunAnt() {
        return avmunAnt;
    }

    /**
     * @param avmunAnt
     */
    public void setAvmunAnt(BigDecimal avmunAnt) {
        this.avmunAnt = avmunAnt;
    }

    /**
     * @return
     */
    public BigDecimal getTasaMant() {
        return tasaMant;
    }

    /**
     * @param tasaMant
     */
    public void setTasaMant(BigDecimal tasaMant) {
        this.tasaMant = tasaMant;
    }

    /**
     * @return
     */
    public BigDecimal getAlicuota() {
        return alicuota;
    }

    /**
     * @param alicuota
     */
    public void setAlicuota(BigDecimal alicuota) {
        this.alicuota = alicuota;
    }

    /**
     * @return
     */
    public BigDecimal getAvaluoSolar() {
        return avaluoSolar;
    }

    /**
     * @param avaluoSolar
     */
    public void setAvaluoSolar(BigDecimal avaluoSolar) {
        this.avaluoSolar = avaluoSolar;
    }

    /**
     * @return
     */
    public BigDecimal getAvaluoEdificacion() {
        return avaluoEdificacion;
    }

    /**
     * @param avaluoEdificacion
     */
    public void setAvaluoEdificacion(BigDecimal avaluoEdificacion) {
        this.avaluoEdificacion = avaluoEdificacion;
    }

    /**
     * @return
     */
    public BigDecimal getAvaluoMunicipal() {
        return avaluoMunicipal;
    }

    /**
     * @param avaluoMunicipal
     */
    public void setAvaluoMunicipal(BigDecimal avaluoMunicipal) {
        this.avaluoMunicipal = avaluoMunicipal;
    }

    /**
     * @return
     */
    public BigDecimal getAvaluoMunicipalMatriz() {
        return avaluoMunicipalMatriz;
    }

    /**
     * @param avaluoMunicipalMatriz
     */
    public void setAvaluoMunicipalMatriz(BigDecimal avaluoMunicipalMatriz) {
        this.avaluoMunicipalMatriz = avaluoMunicipalMatriz;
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
    public String getUsrCre() {
        return usrCre;
    }

    /**
     * @param usrCre
     */
    public void setUsrCre(String usrCre) {
        this.usrCre = usrCre;
    }

    /**
     * @return
     */
    public Long getIdPredio() {
        return idPredio;
    }

    /**
     * @param idPredio
     */
    public void setIdPredio(Long idPredio) {
        this.idPredio = idPredio;
    }

    /**
     * @return
     */
    public String getContribuyente() {
        return contribuyente;
    }

    /**
     * @param contribuyente
     */
    public void setContribuyente(String contribuyente) {
        this.contribuyente = contribuyente;
    }

    /**
     * @return
     */
    public Long getLiquidacion() {
        return liquidacion;
    }

    /**
     * @param liquidacion
     */
    public void setLiquidacion(Long liquidacion) {
        this.liquidacion = liquidacion;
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
        if (!(object instanceof ValoracionPredial)) {
            return false;
        }
        ValoracionPredial other = (ValoracionPredial) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "" + id + "";
    }

}
