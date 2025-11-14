package org.ibarra.catastro.entity;


import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @author origamiec
 */
@Entity
@Table(name = "expropiaciones_detalle", schema = EsquemaConfig.APP1)
public class ExpropiacionesDetalle implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Long id;
    @JoinColumn(name = "tipo_detalle", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CtlgItem tipoDetalle;
    @Column(name = "nombre_detalle ")
    private String nombreDetalle;
    @JoinColumn(name = "catalogo_adicional", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CtlgItem catalogoAdicional;
    @Column(name = "valor_caract", precision = 15, scale = 4)
    private BigDecimal valorCaract;
    @Column(name = "valor_coeficiente_afec", precision = 15, scale = 4)
    private BigDecimal valorCoeficienteAfec;
    @Column(name = "valor_depreciacion", precision = 15, scale = 4)
    private BigDecimal valorDepreciacion;
    @Column(name = "valor_afectado", precision = 15, scale = 4)
    private BigDecimal valorAfectado;
    @JoinColumn(name = "codigo_exporpiacion", referencedColumnName = "codigo")
    @ManyToOne(fetch = FetchType.LAZY)
    private Expropiaciones codigoExporpiacion;
    @Column(name = "rubro")
    private Integer rubro;
    @Column(name = "tipo_reporte")
    private String tipoReporte;
    @Column(name = "area", precision = 15, scale = 6)
    private BigDecimal area;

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


    public Integer getRubro() {
        return rubro;
    }

    public void setRubro(Integer rubro) {
        this.rubro = rubro;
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
        if (!(object instanceof ExpropiacionesDetalle other)) {
            return false;
        }
        return (this.id != null || other.id == null) && (this.id == null || this.id.equals(other.id));
    }

    @Override
    public String toString() {
        return "ExpropiacionesDetalle{" + "id=" + id + ", tipoDetalle=" + tipoDetalle + ", catalogoAdicional=" + catalogoAdicional
                + ", valorCaract=" + valorCaract + ", valorCoeficienteAfec=" + valorCoeficienteAfec + ", valorAfectado=" + valorAfectado
                + ", codigoExporpiacion=" + codigoExporpiacion + '}';
    }

    public BigDecimal getValorAfectado() {
        return BigDecimal.ZERO;
    }
}
