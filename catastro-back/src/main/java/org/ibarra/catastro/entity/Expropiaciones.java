package org.ibarra.catastro.entity;

import jakarta.persistence.*;
import org.ibarra.catastro.entity.models.geotx.PredioAllService;
import org.ibarra.catastro.util.EsquemaConfig;
import org.ibarra.catastro.util.Utils;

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
@Table(schema = EsquemaConfig.APP1, name = "expropiaciones")
@Entity
public class Expropiaciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo", nullable = false)
    private Long id;
    @Column(name = "cod_catastral_predio")
    private String codCatastralPredio;
    @Column(name = "ced_ident_ciudadano")
    private String cedIdentCiudadano;

    @Column(name = "apellidos_ciudadano")
    private String apellidosCiudadano;

    @Column(name = "nombres_ciudadano")
    private String nombresCiudadano;

    @Column(name = "barrio_predio")
    private String barrioPredio;

    @Column(name = "calle_predio")
    private String callePredio;

    @Column(name = "numero_predio")
    private String numeroPredio;

    @Column(name = "tipo_predio")
    private String tipoPredio;
    @Column(name = "area_total_predio", precision = 15, scale = 2)
    private BigDecimal areaTotalPredio;
    @Column(name = "area_afectada_terreno", precision = 15, scale = 2)
    private BigDecimal areaAfectadaTerreno;
    @Column(name = "m2_terreno", precision = 15, scale = 2)
    private BigDecimal m2Terreno;
    @Column(name = "valor_afectado_terreno", precision = 15, scale = 2)
    private BigDecimal valorAfectadoTerreno;
    @Column(name = "area_sobrante", precision = 15, scale = 2)
    private BigDecimal areaSobrante;
    @Column(name = "porcentaje_exp", precision = 15, scale = 2)
    private BigDecimal porcentajeExp;
    @Column(name = "exp_total_old", precision = 15, scale = 2)
    private BigDecimal expTotalOld;
    @Column(name = "area_const", precision = 15, scale = 2)
    private BigDecimal areaConst;
    @Column(name = "area_afectada_const", precision = 15, scale = 2)
    private BigDecimal areaAfectadaConst;
    @Column(name = "m2_const", precision = 15, scale = 2)
    private BigDecimal m2Const;
    @Column(name = "valor_afectado_const", precision = 15, scale = 2)
    private BigDecimal valorAfectadoConst;
    @Column(name = "exp_total")
    private String expTotal;
    @Column(name = "clave_nueva")
    private String claveNueva;
    @Column(name = "estado")
    private String estado;

    @Column(name = "predialant")
    private String predialant;
    @JoinColumn(name = "predio", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CatPredio predio;
    @OneToMany(mappedBy = "codigoExporpiacion", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<ExpropiacionesDetalle> detalles;
    @Column(name = "usuario_creacion")
    private String usuarioCreacion;
    @Column(name = "fecha_creacion")
    private Date fechaCreacion;
    @Column(name = "usuario_modificacion")
    private String usuarioModificacion;
    @Column(name = "fecha_modificacion")
    private Date fechaModificacion;
    @Column(name = "nombre_usuario")
    private String nombreUsuario;
    @Column(name = "nombre_revisor")
    private String nombreRevisor;

    @Transient
    private List<ExpropiacionesDetalle> detallesTer;
    @Transient
    private List<ExpropiacionesDetalle> detallesValorIndividual;

    @Transient
    private List<ExpropiacionesDetalle> detallesObrCul;

    @Transient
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
        if (!(object instanceof Expropiaciones other)) {
            return false;
        }
        return (this.id != null || other.id == null) && (this.id == null || this.id.equals(other.id));
    }

    @Override
    public String toString() {
        return "Expropiaciones[ codigo=" + id + " ]";
    }

}
