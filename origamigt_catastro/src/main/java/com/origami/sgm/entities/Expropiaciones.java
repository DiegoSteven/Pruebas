package com.origami.sgm.entities;

import com.origami.catastro.extras.geotx.model.PredioAllService;
import com.origami.common.util.Utils;
import jakarta.persistence.NamedQueries;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author origamiec
 */



public class Expropiaciones implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    private Long id;
    
    private String codCatastralPredio;
    
    private String cedIdentCiudadano;

    
    private String apellidosCiudadano;

    
    private String nombresCiudadano;

    
    private String barrioPredio;

    
    private String callePredio;

    
    private String numeroPredio;

    
    private String tipoPredio;
    
    private BigDecimal areaTotalPredio;
    
    private BigDecimal areaAfectadaTerreno;
    
    private BigDecimal m2Terreno;
    
    private BigDecimal valorAfectadoTerreno;
    
    private BigDecimal areaSobrante;
    
    private BigDecimal porcentajeExp;
    
    private BigDecimal expTotalOld;
    
    private BigDecimal areaConst;
    
    private BigDecimal areaAfectadaConst;
    
    private BigDecimal m2Const;
    
    private BigDecimal valorAfectadoConst;
    
    private String expTotal;
    
    private String claveNueva;
    
    private String estado;

    
    private String predialant;
    
    
    private CatPredio predio;
    
    
    private List<ExpropiacionesDetalle> detalles;
    
    private String usuarioCreacion;
    
    private Date fechaCreacion;
    
    private String usuarioModificacion;
    
    private Date fechaModificacion;
    
    private String nombreUsuario;
    
    private String nombreRevisor;

    
    private List<ExpropiacionesDetalle> detallesTer;
    
    private List<ExpropiacionesDetalle> detallesValorIndividual;

    
    private List<ExpropiacionesDetalle> detallesObrCul;

    
    private PredioAllService predioGraficoServ;

    public Expropiaciones() {
    }

    public Expropiaciones(Long codigo) {
        this.id = codigo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodCatastralPredio() {
        return codCatastralPredio;
    }

    public void setCodCatastralPredio(String codCatastralPredio) {
        this.codCatastralPredio = codCatastralPredio;
    }

    public String getCedIdentCiudadano() {
        return cedIdentCiudadano;
    }

    public void setCedIdentCiudadano(String cedIdentCiudadano) {
        this.cedIdentCiudadano = cedIdentCiudadano;
    }

    public String getApellidosCiudadano() {
        return apellidosCiudadano;
    }

    public void setApellidosCiudadano(String apellidosCiudadano) {
        this.apellidosCiudadano = apellidosCiudadano;
    }

    public String getNombresCiudadano() {
        return nombresCiudadano;
    }

    public void setNombresCiudadano(String nombresCiudadano) {
        this.nombresCiudadano = nombresCiudadano;
    }

    public String getBarrioPredio() {
        return barrioPredio;
    }

    public void setBarrioPredio(String barrioPredio) {
        this.barrioPredio = barrioPredio;
    }

    public String getCallePredio() {
        return callePredio;
    }

    public void setCallePredio(String callePredio) {
        this.callePredio = callePredio;
    }

    public String getNumeroPredio() {
        return numeroPredio;
    }

    public void setNumeroPredio(String numeroPredio) {
        this.numeroPredio = numeroPredio;
    }

    public String getTipoPredio() {
        return tipoPredio;
    }

    public void setTipoPredio(String tipoPredio) {
        this.tipoPredio = tipoPredio;
    }

    public BigDecimal getAreaTotalPredio() {
        return areaTotalPredio;
    }

    public void setAreaTotalPredio(BigDecimal areaTotalPredio) {
        this.areaTotalPredio = areaTotalPredio;
    }

    public BigDecimal getAreaAfectadaTerreno() {
        return areaAfectadaTerreno;
    }

    public void setAreaAfectadaTerreno(BigDecimal areaAfectadaTerreno) {
        this.areaAfectadaTerreno = areaAfectadaTerreno;
    }

    public BigDecimal getM2Terreno() {
        return m2Terreno;
    }

    public void setM2Terreno(BigDecimal m2Terreno) {
        this.m2Terreno = m2Terreno;
    }

    public BigDecimal getValorAfectadoTerreno() {
        return valorAfectadoTerreno;
    }

    public void setValorAfectadoTerreno(BigDecimal valorAfectadoTerreno) {
        this.valorAfectadoTerreno = valorAfectadoTerreno;
    }

    public BigDecimal getAreaSobrante() {
        return areaSobrante;
    }

    public void setAreaSobrante(BigDecimal areaSobrante) {
        this.areaSobrante = areaSobrante;
    }

    public BigDecimal getPorcentajeExp() {
        return porcentajeExp;
    }

    public void setPorcentajeExp(BigDecimal porcentajeExp) {
        this.porcentajeExp = porcentajeExp;
    }

    public BigDecimal getExpTotalOld() {
        return expTotalOld;
    }

    public void setExpTotalOld(BigDecimal expTotalOld) {
        this.expTotalOld = expTotalOld;
    }

    public BigDecimal getAreaConst() {
        return areaConst;
    }

    public void setAreaConst(BigDecimal areaConst) {
        this.areaConst = areaConst;
    }

    public BigDecimal getAreaAfectadaConst() {
        return areaAfectadaConst;
    }

    public void setAreaAfectadaConst(BigDecimal areaAfectadaConst) {
        this.areaAfectadaConst = areaAfectadaConst;
    }

    public BigDecimal getM2Const() {
        return m2Const;
    }

    public void setM2Const(BigDecimal m2Const) {
        this.m2Const = m2Const;
    }

    public BigDecimal getValorAfectadoConst() {
        return valorAfectadoConst;
    }

    public void setValorAfectadoConst(BigDecimal valorAfectadoConst) {
        this.valorAfectadoConst = valorAfectadoConst;
    }

    public String getExpTotal() {
        return expTotal;
    }

    public void setExpTotal(String expTotal) {
        this.expTotal = expTotal;
    }

    public String getClaveNueva() {
        return claveNueva;
    }

    public void setClaveNueva(String claveNueva) {
        this.claveNueva = claveNueva;
    }

    public String getPredialant() {
        return predialant;
    }

    public void setPredialant(String predialant) {
        this.predialant = predialant;
    }

    public CatPredio getPredio() {
        return predio;
    }

    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

    public PredioAllService getPredioGraficoServ() {
        return predioGraficoServ;
    }

    public void setPredioGraficoServ(PredioAllService predioGraficoServ) {
        this.predioGraficoServ = predioGraficoServ;
    }

    public List<ExpropiacionesDetalle> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<ExpropiacionesDetalle> detalles) {
        this.detalles = detalles;
    }

    public List<ExpropiacionesDetalle> getDetallesTer() {
        if (Utils.isEmpty(detallesTer)) {
            if (detalles != null) {
                detallesTer = detalles.stream().filter((c) -> "TERRENO".equals(c.getTipoReporte())).collect(Collectors.toList());
            }
        }
        return detallesTer;
    }

    public void setDetallesTer(List<ExpropiacionesDetalle> detallesTer) {
        this.detallesTer = detallesTer;
    }

    public List<ExpropiacionesDetalle> getDetallesObrCul() {
        if (Utils.isEmpty(detallesObrCul)) {
            if (detalles != null) {
                detallesObrCul = detalles.stream().filter((c) -> "OBRAS Y CULTIVOS".equals(c.getTipoReporte())).collect(Collectors.toList());
            }
        }
        return detallesObrCul;
    }

    public void setDetallesObrCul(List<ExpropiacionesDetalle> detallesObrCul) {
        this.detallesObrCul = detallesObrCul;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public List<ExpropiacionesDetalle> getDetallesValorIndividual() {
        if (Utils.isEmpty(detallesValorIndividual)) {
            if (Utils.isNotEmpty(detalles)) {
//                detallesValorIndividual = detalles.stream().filter((c) -> "RESUMEN" == c.getTipoReporte()).collect(Collectors.toList());
                detallesValorIndividual = detalles.stream().filter((c) -> "RESUMEN".equalsIgnoreCase(c.getTipoReporte())).collect(Collectors.toList());
                if (Utils.isNotEmpty(detallesValorIndividual)) {
                    Collections.sort(detallesValorIndividual, (o1, o2) -> o1.getId().compareTo(o2.getId()));
                }
            }
        }
        if (detallesValorIndividual == null) {
            detallesValorIndividual = new ArrayList<ExpropiacionesDetalle>();
        }
        return detallesValorIndividual;
    }

    public void setDetallesValorIndividual(List<ExpropiacionesDetalle> detallesValorIndividual) {
        this.detallesValorIndividual = detallesValorIndividual;
    }

    public BigDecimal getResumenAreaTotal() {
        BigDecimal total = new BigDecimal("0");
        if (Utils.isNotEmpty(detallesValorIndividual)) {
            for (ExpropiacionesDetalle detalle : detallesValorIndividual) {
                if (detalle != null) {
                    total = total.add(detalle.getArea());
                }
            }
        }
        return total;
    }

    public BigDecimal getResumenAvaluoTotal() {
        BigDecimal total = new BigDecimal("0");
        if (Utils.isNotEmpty(detallesValorIndividual)) {
            for (ExpropiacionesDetalle detalle : detallesValorIndividual) {
                if (detalle != null) {
                    total = total.add(detalle.getValorAfectado());
                }
            }
        }
        return total;
    }

    public BigDecimal getResumenValorTerrenoAct() {
        try {
            BigDecimal avaluoTotal = getResumenAvaluoTotal();
            if (avaluoTotal.compareTo(new BigDecimal("0")) == 0) {
                return new BigDecimal("0");
            }
            return avaluoTotal.divide(getResumenAreaTotal(), MathContext.DECIMAL32).setScale(2, RoundingMode.HALF_UP);
        } catch (Exception e) {
            System.out.println("Error en getResumenValorTerrenoAct " + e.getMessage());
            return new BigDecimal("0");
        }
    }

    public String getUsuarioCreacion() {
        return usuarioCreacion;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getUsuarioModificacion() {
        return usuarioModificacion;
    }

    public void setUsuarioModificacion(String usuarioModificacion) {
        this.usuarioModificacion = usuarioModificacion;
    }

    public Date getFechaModificacion() {
        return fechaModificacion;
    }

    public void setFechaModificacion(Date fechaModificacion) {
        this.fechaModificacion = fechaModificacion;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getNombreRevisor() {
        return nombreRevisor;
    }

    public void setNombreRevisor(String nombreRevisor) {
        this.nombreRevisor = nombreRevisor;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Expropiaciones)) {
            return false;
        }
        Expropiaciones other = (Expropiaciones) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Expropiaciones[ codigo=" + id + " ]";
    }

}
