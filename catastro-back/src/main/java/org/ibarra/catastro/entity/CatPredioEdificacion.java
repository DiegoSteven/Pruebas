/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.gson.annotations.Expose;
import com.origami.annotations.Report;
import com.origami.annotations.ReportField;
import com.origami.enums.FieldType;
import jakarta.persistence.*;
import org.hibernate.annotations.Where;
import org.ibarra.catastro.config.CatPredioDeserializer;
import org.ibarra.catastro.entities.CatPredioEdificacionExtras;
import org.ibarra.catastro.util.EsquemaConfig;
import org.ibarra.catastro.util.Utils;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.*;

/**
 * @author AngelNavarro,
 */
@Report(description = "Bloques")
@Entity
@Table(name = "cat_predio_edificacion", schema = EsquemaConfig.APP1)


public class CatPredioEdificacion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    @Expose
    private Long id;
    @ReportField(description = "Numero de Pisos")
    @Column(name = "num_pisos")
    @Expose
    private Short numPisos;
    @ReportField(description = "Número de Bloque")
    @Column(name = "no_edificacion", nullable = false)
    @Expose
    private Short noEdificacion;
    @ReportField(description = "Estado", filter = "A")
    @Column(name = "estado", nullable = false)
    @Expose
    private String estado;
    @Column(name = "tipo_losa", length = 3)
    @Expose
    private String tipoLosa;
    @ReportField(description = "E. Conservación", type = FieldType.COLLECTION_ONE_TO_ONE)
    @JoinColumn(name = "estado_conservacion", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    private CtlgItem estadoConservacion;
    @ReportField(description = "Condición Física", type = FieldType.COLLECTION_ONE_TO_ONE)
    @JoinColumn(name = "condicion_fisica", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    private CtlgItem condicionFisica;
    @Column(name = "area_cons_censo")
    @Expose
    private BigDecimal areaConsCenso;
    @Column(name = "area_cons_permiso")
    @Expose
    private BigDecimal areaConsPermiso;
    @Column(name = "area_cons_losa")
    @Expose
    private BigDecimal areaConsLosa;
    @Column(name = "en_construccion_porc")
    @Expose
    private Short enConstruccionPorc;
    @ReportField(description = "Año Construcción")
    @Column(name = "anio_cons")
    @Expose
    private Integer anioCons;
    @ReportField(description = "Año Restauración")
    @Column(name = "anio_restaura")
    @Expose
    private Integer anioRestaura;

    @Column(name = "esta_rentado")
    @Expose
    private Boolean estaRentado;
    @Column(name = "instalaciones_electricas")
    @Expose
    private Short instalacionesElectricas;
    @Column(name = "num_pisosnew", length = 20)
    @Expose
    private String numPisosnew;
    @Column(name = "vidautil")
    @Expose
    private Integer vidautil;
    @ReportField(description = "Valor Cultural", type = FieldType.COLLECTION_ONE_TO_ONE)
    @JoinColumn(name = "valor_cultural", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    private CtlgItem valorCultural;
    @ReportField(description = "Uso Constructivo", type = FieldType.COLLECTION_ONE_TO_ONE)
    @JoinColumn(name = "uso_constructivo_piso", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    private CtlgItem usoConstructivoPiso;
    @ReportField(description = "Predio", type = FieldType.COLLECTION_ONE_TO_ONE)
    @JoinColumn(name = "predio", referencedColumnName = "id", nullable = false)
    @ManyToOne
    @JsonSerialize(using = CatPredioDeserializer.class)
    private CatPredio predio;
    @JoinColumn(name = "categoria", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    private CatCategoriasConstruccion categoria;
    @ReportField(description = "Caracteristicas del bloque", type = FieldType.COLLECTION_ONE_TO_MANY)
    @OneToMany(cascade = {CascadeType.MERGE}, mappedBy = "edificacion", fetch = FetchType.LAZY)
    @Expose
    @Where(clause = "estado = " + EsquemaConfig.FILTER_ESTADO)
    private List<CatPredioEdificacionProp> catPredioEdificacionPropCollection = new ArrayList<>();
    @ReportField(description = "Niveles y areas del bloque", type = FieldType.COLLECTION_ONE_TO_MANY)
    @OneToMany(mappedBy = "edificacion", fetch = FetchType.LAZY, cascade = {CascadeType.MERGE})
    @Expose
    @Where(clause = "estado = 'A'")
    private Collection<CatEdificacionPisosDet> catEdificacionPisosDetCollection;

    @Expose
    @Embedded
    private CatPredioEdificacionExtras extras;

    @Transient
    @Expose
    private String cabecera;
    @Column(name = "factor_depreciacion", precision = 12, scale = 4)
    @Expose
    private BigDecimal factorDepreciacion;
    @JoinColumn(name = "prototipo", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    private CtlgItem prototipo;

    @Transient
    private CtlgItem tipoPrototipo;

    @ReportField(description = "Area Bloque")
    @Column(name = "area_bloque")
    @Expose
    private BigDecimal areaBloque;
    @ReportField(description = "Observacion")
    @Column(name = "observaciones")
    @Expose
    private String observaciones;
    @ReportField(description = "Usuario Modificacion")
    @Column(name = "modificado")
    @Expose
    private String modificado;
    @ReportField(description = "Usuario Ingreso")
    @Column(name = "usuario")
    @Expose
    private String usuario;
    @ReportField(description = "Edad Construcción")
    @Column(name = "edad_construccion")
    @Expose
    private Short edadConstruccion;
    @Transient
    private int cantAlicuotas;

    @Expose
    @Transient
    private Long idDetalleTramite;
    @Expose
    @Transient
    private List<String> fotos;
    @Transient
    private Boolean edicionGrafica = Boolean.FALSE;

    /**
     *
     */
    public CatPredioEdificacion() {

    }

    /**
     * @param id
     */
    public CatPredioEdificacion(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param noEdificacion
     */
    public CatPredioEdificacion(Long id, Short noEdificacion) {
        this.id = id;
        this.noEdificacion = noEdificacion;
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
    public Short getNoEdificacion() {
        return noEdificacion;
    }

    /**
     * @param noEdificacion
     */
    public void setNoEdificacion(Short noEdificacion) {
        this.noEdificacion = noEdificacion;
    }

    /**
     * @return
     */
    public Short getNumPisos() {
        return numPisos;
    }

    /**
     * @param numPisos
     */
    public void setNumPisos(Short numPisos) {
        this.numPisos = numPisos;
    }

    /**
     * @return
     */
    public BigDecimal getAreaConsCenso() {
        return areaConsCenso;
    }

    /**
     * @param areaConsCenso
     */
    public void setAreaConsCenso(BigDecimal areaConsCenso) {
        this.areaConsCenso = areaConsCenso;
    }

    /**
     * @return
     */
    public BigDecimal getAreaConsPermiso() {
        return areaConsPermiso;
    }

    /**
     * @param areaConsPermiso
     */
    public void setAreaConsPermiso(BigDecimal areaConsPermiso) {
        this.areaConsPermiso = areaConsPermiso;
    }

    /**
     * @return
     */
    public BigDecimal getAreaConsLosa() {
        return areaConsLosa;
    }

    /**
     * @param areaConsLosa
     */
    public void setAreaConsLosa(BigDecimal areaConsLosa) {
        this.areaConsLosa = areaConsLosa;
    }

    /**
     * @return
     */
    public Short getEnConstruccionPorc() {
        return enConstruccionPorc;
    }

    /**
     * @param enConstruccionPorc
     */
    public void setEnConstruccionPorc(Short enConstruccionPorc) {
        this.enConstruccionPorc = enConstruccionPorc;
    }

    /**
     * @return
     */
    public Integer getAnioCons() {
        return anioCons;
    }

    /**
     * @param anioCons
     */
    public void setAnioCons(Integer anioCons) {
        this.anioCons = anioCons;
    }

    /**
     * @return
     */
    public Boolean getEstaRentado() {
        return estaRentado;
    }

    /**
     * @param estaRentado
     */
    public void setEstaRentado(Boolean estaRentado) {
        this.estaRentado = estaRentado;
    }

    /**
     * @return
     */
    public Short getInstalacionesElectricas() {
        return instalacionesElectricas;
    }

    /**
     * @param instalacionesElectricas
     */
    public void setInstalacionesElectricas(Short instalacionesElectricas) {
        this.instalacionesElectricas = instalacionesElectricas;
    }

    /**
     * @return
     */
    public String getNumPisosnew() {
        return numPisosnew;
    }

    /**
     * @param numPisosnew
     */
    public void setNumPisosnew(String numPisosnew) {
        this.numPisosnew = numPisosnew;
    }

    /**
     * @return
     */
    public Integer getVidautil() {
        return vidautil;
    }

    /**
     * @param vidautil
     */
    public void setVidautil(Integer vidautil) {
        this.vidautil = vidautil;
    }

    /**
     * @return
     */
    public CtlgItem getEstadoConservacion() {
        return estadoConservacion;
    }

    /**
     * @param estadoConservacion
     */
    public void setEstadoConservacion(CtlgItem estadoConservacion) {
        this.estadoConservacion = estadoConservacion;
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

    /**
     * @return
     */
    public CatCategoriasConstruccion getCategoria() {
        return categoria;
    }

    /**
     * @param categoria
     */
    public void setCategoria(CatCategoriasConstruccion categoria) {
        this.categoria = categoria;
    }

    /**
     * @return
     */
    public List<CatPredioEdificacionProp> getCatPredioEdificacionPropCollection() {
        if (catPredioEdificacionPropCollection != null) {
            Collections.sort(catPredioEdificacionPropCollection, (CatPredioEdificacionProp p1, CatPredioEdificacionProp p2) -> Integer.valueOf(p1.getProp().getCategoria().getGuiOrden()).compareTo(Integer.valueOf(p2.getProp().getCategoria().getGuiOrden())));
        }
        return catPredioEdificacionPropCollection;
    }

    /**
     * @param catPredioEdificacionPropCollection
     */
    public void setCatPredioEdificacionPropCollection(List<CatPredioEdificacionProp> catPredioEdificacionPropCollection) {
        this.catPredioEdificacionPropCollection = catPredioEdificacionPropCollection;
    }

    /**
     * @return
     */
    public String getCabecera() {
        return cabecera;
    }

    /**
     * @param cabecera
     */
    public void setCabecera(String cabecera) {
        this.cabecera = cabecera;
    }

    /**
     * @return
     */
    public BigDecimal getFactorDepreciacion() {
        return factorDepreciacion;
    }

    /**
     * @param factorDepreciacion
     */
    public void setFactorDepreciacion(BigDecimal factorDepreciacion) {
        this.factorDepreciacion = factorDepreciacion;
    }

    /**
     * @return
     */
    public CtlgItem getPrototipo() {
        return prototipo;
    }

    /**
     * @param prototipo
     */
    public void setPrototipo(CtlgItem prototipo) {
        this.prototipo = prototipo;
    }

    /**
     * @return
     */
    public CtlgItem getTipoPrototipo() {
        return tipoPrototipo;
    }

    /**
     * @param tipoPrototipo
     */
    public void setTipoPrototipo(CtlgItem tipoPrototipo) {
        this.tipoPrototipo = tipoPrototipo;
    }

    /**
     * @return
     */
    public String getModificado() {
        return modificado;
    }

    /**
     * @param modificado
     */
    public void setModificado(String modificado) {
        this.modificado = modificado;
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
        if (!(object instanceof CatPredioEdificacion other)) {
            return false;
        }
        return (this.id != null || other.id == null) && (this.id == null || this.id.equals(other.id));
    }

    @Override
    public String toString() {
        return "CatPredioEdificacion[ id=" + id + " ]";
    }

    /**
     * @return
     */
    public String getEstado() {
        return estado;
    }

    /**
     * @param estado
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }

    /**
     * @return
     */
    public String getTipoLosa() {
        return tipoLosa;
    }

    /**
     * @param tipoLosa
     */
    public void setTipoLosa(String tipoLosa) {
        this.tipoLosa = tipoLosa;
    }

    /**
     * @return
     */
    public CtlgItem getValorCultural() {
        return valorCultural;
    }

    /**
     * @param valorCultural
     */
    public void setValorCultural(CtlgItem valorCultural) {
        this.valorCultural = valorCultural;
    }

    /**
     * @return
     */
    public Collection<CatEdificacionPisosDet> getCatEdificacionPisosDetCollection() {
        if (Utils.isNotEmpty(catEdificacionPisosDetCollection)) {
            Collections.sort((List) catEdificacionPisosDetCollection, (CatEdificacionPisosDet p1, CatEdificacionPisosDet p2) -> p1.getNivel().getOrden().compareTo(p2.getNivel().getOrden()));
        }
        return catEdificacionPisosDetCollection;
    }

    /**
     * @param catEdificacionPisosDetCollection
     */
    public void setCatEdificacionPisosDetCollection(Collection<CatEdificacionPisosDet> catEdificacionPisosDetCollection) {
        this.catEdificacionPisosDetCollection = catEdificacionPisosDetCollection;
    }

    /**
     * @return
     */
    public CtlgItem getUsoConstructivoPiso() {
        return usoConstructivoPiso;
    }

    /**
     * @param usoConstructivoPiso
     */
    public void setUsoConstructivoPiso(CtlgItem usoConstructivoPiso) {
        this.usoConstructivoPiso = usoConstructivoPiso;
    }

    /**
     * @return
     */
    public int getCantAlicuotas() {
        return cantAlicuotas;
    }

    /**
     * @param cantAlicuotas
     */
    public void setCantAlicuotas(int cantAlicuotas) {
        this.cantAlicuotas = cantAlicuotas;
    }

    /**
     * @return
     */
    public BigDecimal getAreaBloque() {
        if (Objects.isNull(areaBloque)) {
            return BigDecimal.ZERO;
        }

        return areaBloque;
    }

    /**
     * @param areaBloque
     */
    public void setAreaBloque(BigDecimal areaBloque) {
        this.areaBloque = areaBloque;
    }

    /**
     * @return
     */
    public String getObservaciones() {
        return observaciones;
    }

    /**
     * @param observaciones
     */
    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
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
    public Short getEdadConstruccion() {
        return edadConstruccion;
    }

    /**
     * @param edadConstruccion
     */
    public void setEdadConstruccion(Short edadConstruccion) {
        this.edadConstruccion = edadConstruccion;
    }

    /**
     * @return
     */
    public Integer getAnioRestaura() {
        return anioRestaura;
    }

    /**
     * @param anioRestaura
     */
    public void setAnioRestaura(Integer anioRestaura) {
        this.anioRestaura = anioRestaura;
    }

    /**
     * @return
     */
    public CtlgItem getCondicionFisica() {
        return condicionFisica;
    }

    /**
     * @param condicionFisica
     */
    public void setCondicionFisica(CtlgItem condicionFisica) {
        this.condicionFisica = condicionFisica;
    }

    /**
     * @return
     */
    public CatPredioEdificacionExtras getExtras() {
        if (extras != null) {
            return extras;
        } else {
            return new CatPredioEdificacionExtras();
        }
    }

    /**
     * @param extras
     */
    public void setExtras(CatPredioEdificacionExtras extras) {
        this.extras = extras;
    }

    /**
     * @return
     */
    public Long getIdDetalleTramite() {
        return idDetalleTramite;
    }

    /**
     * @param idDetalleTramite
     */
    public void setIdDetalleTramite(Long idDetalleTramite) {
        this.idDetalleTramite = idDetalleTramite;
    }

    /**
     * @return
     */
    public List<String> getFotos() {
        return fotos;
    }

    /**
     * @param fotos
     */
    public void setFotos(List<String> fotos) {
        this.fotos = fotos;
    }

    /**
     * @return
     */
    public Boolean getEdicionGrafica() {
        return edicionGrafica;
    }

    /**
     * @param edicionGrafica
     */
    public void setEdicionGrafica(Boolean edicionGrafica) {
        this.edicionGrafica = edicionGrafica;
    }

    /**
     * @param nivel
     * @return
     */
    public CatEdificacionPisosDet getNivel(Short nivel) {
        if (nivel == null) {
            return null;
        }

        if (this.catEdificacionPisosDetCollection != null && !this.catEdificacionPisosDetCollection.isEmpty()) {
            for (int i = 0; i < catEdificacionPisosDetCollection.size(); i++) {
                CatEdificacionPisosDet ep = (CatEdificacionPisosDet) ((List) catEdificacionPisosDetCollection).get(i);
                if (ep.getNivel().getOrden() == null) {
                    return null;
                }

                if (ep.getNivel().getOrden().equals(nivel.intValue())) {
                    return ep;
                }
            }
        }
        return null;
    }

    /**
     * @param catEdfCategProp
     * @return
     */
    public CatEdfCategProp getCategoriaCons(CatEdfCategProp catEdfCategProp) {
        if (Utils.isNotEmpty(catPredioEdificacionPropCollection)) {
            for (int i = 0; i < catPredioEdificacionPropCollection.size(); i++) {
                CatPredioEdificacionProp cpep = catPredioEdificacionPropCollection.get(i);
                if (cpep.getProp().getCategoria().equals(catEdfCategProp)) {
                    return cpep.getProp().getCategoria();
                }
            }
        }
        return null;
    }
}
