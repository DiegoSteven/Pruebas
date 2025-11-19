package com.origami.sgm.entities;

import com.origami.catastro.extras.geotx.model.CtSectoresValor;
import com.origami.catastro.extras.geotx.model.ResultadoProceso;
import com.origami.sgm.geo.CtEjesValor;
import com.origami.sgm.models.OperacionesMatematicas;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * @author origamiec
 */


public class ExpropiacionesDetalle implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    private Long id;
    
    
    private CtlgItem tipoDetalle;
    
    private String nombreDetalle;
    
    
    private CtlgItem catalogoAdicional;
    
    private BigDecimal valorCaract;
    
    private BigDecimal valorCoeficienteAfec;
    
    private BigDecimal valorDepreciacion;
    
    private BigDecimal valorAfectado;
    
    
    private Expropiaciones codigoExporpiacion;
    
    private Integer rubro;
    
    private String tipoReporte;
    
    private BigDecimal area;
    
    private OperacionesMatematicas opm;
    
    private ResultadoProceso rubroModel;
    
    private CtlgItem catCul;
    
    private CtSectoresValor sectorValor;
    
    private CtEjesValor ejeValor;
    
    private Integer rubroRelacionado;

    public ExpropiacionesDetalle() {
    }

    public ExpropiacionesDetalle(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public CtlgItem getTipoDetalle() {
        return tipoDetalle;
    }

    public void setTipoDetalle(CtlgItem tipoDetalle) {
        this.tipoDetalle = tipoDetalle;
    }

    public CtlgItem getCatalogoAdicional() {
        return catalogoAdicional;
    }

    public void setCatalogoAdicional(CtlgItem catalogoAdicional) {
        this.catalogoAdicional = catalogoAdicional;
    }

    public BigDecimal getValorCaract() {
        return valorCaract;
    }

    public void setValorCaract(BigDecimal valorCaract) {
        this.valorCaract = valorCaract;
    }

    public BigDecimal getValorCoeficienteAfec() {
        return valorCoeficienteAfec;
    }

    public void setValorCoeficienteAfec(BigDecimal valorCoeficienteAfec) {
        this.valorCoeficienteAfec = valorCoeficienteAfec;
    }

    public BigDecimal getValorAfectado() {
        if (opm != null) {
            this.valorAfectado = opm.getValor().setScale(2, RoundingMode.HALF_UP);
        }
        return valorAfectado;
    }

    public void setValorAfectado(BigDecimal valorAfectado) {
        this.valorAfectado = valorAfectado;
    }

    public BigDecimal getValorDepreciacion() {
        return valorDepreciacion;
    }

    public void setValorDepreciacion(BigDecimal valorDepreciacion) {
        this.valorDepreciacion = valorDepreciacion;
    }

    public Expropiaciones getCodigoExporpiacion() {
        return codigoExporpiacion;
    }

    public void setCodigoExporpiacion(Expropiaciones codigoExporpiacion) {
        this.codigoExporpiacion = codigoExporpiacion;
    }

    public String getNombreDetalle() {
        return nombreDetalle;
    }

    public void setNombreDetalle(String nombreDetalle) {
        this.nombreDetalle = nombreDetalle;
    }

    public OperacionesMatematicas getOpm() {
        return opm;
    }

    public void setOpm(OperacionesMatematicas opm) {
        this.opm = opm;
    }

    public Integer getRubro() {
        return rubro;
    }

    public void setRubro(Integer rubro) {
        this.rubro = rubro;
    }

    public ResultadoProceso getRubroModel() {
        return rubroModel;
    }

    public void setRubroModel(ResultadoProceso rubroModel) {
        this.rubroModel = rubroModel;
    }

    public String getTipoReporte() {
        return tipoReporte;
    }

    public void setTipoReporte(String tipoReporte) {
        this.tipoReporte = tipoReporte;
    }

    public BigDecimal getArea() {
        return area;
    }

    public void setArea(BigDecimal area) {
        this.area = area;
    }

    public CtlgItem getCatCul() {
        return catCul;
    }

    public void setCatCul(CtlgItem catCul) {
        this.catCul = catCul;
    }

    public CtSectoresValor getSectorValor() {
        return sectorValor;
    }

    public void setSectorValor(CtSectoresValor sectorValor) {
        this.sectorValor = sectorValor;
    }

    public CtEjesValor getEjeValor() {
        return ejeValor;
    }

    public void setEjeValor(CtEjesValor ejeValor) {
        this.ejeValor = ejeValor;
    }

    public Integer getRubroRelacionado() {
        return rubroRelacionado;
    }

    public void setRubroRelacionado(Integer rubroRelacionado) {
        this.rubroRelacionado = rubroRelacionado;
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
        if (!(object instanceof ExpropiacionesDetalle)) {
            return false;
        }
        ExpropiacionesDetalle other = (ExpropiacionesDetalle) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "ExpropiacionesDetalle{" + "id=" + id + ", tipoDetalle=" + tipoDetalle + ", catalogoAdicional=" + catalogoAdicional
                + ", valorCaract=" + valorCaract + ", valorCoeficienteAfec=" + valorCoeficienteAfec + ", valorAfectado=" + valorAfectado
                + ", codigoExporpiacion=" + codigoExporpiacion + '}';
    }

}
